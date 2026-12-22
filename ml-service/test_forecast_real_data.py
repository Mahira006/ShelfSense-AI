
from pathlib import Path
from datetime import date, timedelta
import json
import urllib.request

import pandas as pd

# 1. Load the dataset
PROJECT_DIR = Path(__file__).resolve().parent
DATA_PATH = PROJECT_DIR / "data" / "raw" / "perishable_goods_management.csv"

df = pd.read_csv(DATA_PATH)

# 2. Convert transaction dates
df["transaction_date"] = pd.to_datetime(df["transaction_date"])

# 3. Select product and forecast date
product = "Apples"
forecast_date = date(2025, 1, 1)

# 4. Get the previous 28 calendar days
start_date = forecast_date - timedelta(days=28)
end_date = forecast_date - timedelta(days=1)

product_data = df[df["product_name"] == product].copy()

# 5. Aggregate demand across stores
daily_data = (
    product_data.groupby("transaction_date")["daily_demand"]
    .sum()
)

# 6. Create a continuous 28-day history
date_range = pd.date_range(start_date, end_date)

history = daily_data.reindex(date_range, fill_value=0).tolist()

if len(history) != 28:
    raise ValueError("Expected exactly 28 days of history")

print("Product:", product)
print("Forecast date:", forecast_date)
print("Historical demand:", history)

# 7. Prepare API request
payload = {
    "product_name": product,
    "daily_demand_history": history,
    "forecast_date": forecast_date.isoformat()
}

data = json.dumps(payload).encode("utf-8")

request = urllib.request.Request(
    "http://127.0.0.1:8000/forecast",
    data=data,
    headers={"Content-Type": "application/json"},
    method="POST"
)

# 8. Send request to Python forecasting API
with urllib.request.urlopen(request) as response:
    result = json.loads(response.read().decode("utf-8"))

print("\nForecast API Response:")
print(json.dumps(result, indent=4))
