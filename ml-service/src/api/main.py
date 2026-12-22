
from pathlib import Path
from datetime import date

import json
import joblib
import numpy as np
import pandas as pd

from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field


app = FastAPI(
    title="ShelfSense AI - Demand Forecasting API",
    version="1.0.0"
)

# Locate model and metadata
PROJECT_ROOT = Path(__file__).resolve().parents[2]

MODEL_PATH = PROJECT_ROOT / "models" / "demand_random_forest.joblib"
METADATA_PATH = PROJECT_ROOT / "models" / "demand_model_metadata.json"

# Load trained model and metadata
model = joblib.load(MODEL_PATH)

with open(METADATA_PATH, "r", encoding="utf-8") as file:
    metadata = json.load(file)

FEATURE_COLUMNS = metadata["encoded_feature_columns"]

# Get supported product names from the training metadata
KNOWN_PRODUCTS = {
    column.replace("product_name_", "", 1)
    for column in FEATURE_COLUMNS
    if column.startswith("product_name_")
}


class ForecastRequest(BaseModel):
    product_name: str

    # Oldest to newest: exactly 28 consecutive days
    daily_demand_history: list[float] = Field(
        min_length=28,
        max_length=28
    )

    forecast_date: date


@app.get("/")
def home():
    return {
        "message": "ShelfSense AI Demand Forecasting API",
        "status": "running"
    }


@app.get("/health")
def health():
    return {
        "status": "healthy",
        "model_loaded": model is not None
    }


@app.post("/forecast")
def forecast_demand(request: ForecastRequest):

    # Validate product
    if request.product_name not in KNOWN_PRODUCTS:
        raise HTTPException(
            status_code=400,
            detail="Unknown product name"
        )

    history = np.array(
        request.daily_demand_history,
        dtype=float
    )

    # Validate demand values
    if not np.all(np.isfinite(history)) or np.any(history < 0):
        raise HTTPException(
            status_code=400,
            detail="Demand history must contain valid non-negative numbers"
        )

    # Extract previous demand features
    last_7 = history[-7:]

    features = {
        "product_name": request.product_name,
        "lag_1": history[-1],
        "lag_7": history[-7],
        "lag_14": history[-14],
        "lag_28": history[-28],
        "rolling_mean_7": np.mean(last_7),
        "rolling_mean_28": np.mean(history),
        "rolling_std_7": np.std(last_7, ddof=1),
        "day_of_week": request.forecast_date.weekday(),
        "day_of_month": request.forecast_date.day,
        "month": request.forecast_date.month,
        "is_weekend": int(request.forecast_date.weekday() >= 5)
    }

    # Convert raw features into a DataFrame
    input_df = pd.DataFrame([features])

    # One-hot encode product name
    encoded_df = pd.get_dummies(
        input_df,
        columns=["product_name"],
        dtype=int
    )

    # Match the exact training feature order
    encoded_df = encoded_df.reindex(
        columns=FEATURE_COLUMNS,
        fill_value=0
    )

    # Predict demand
    prediction = float(model.predict(encoded_df)[0])

    return {
        "product_name": request.product_name,
        "forecast_date": request.forecast_date.isoformat(),
        "predicted_daily_demand": round(max(0, prediction), 2),
        "unit": "dataset demand units"
    }
