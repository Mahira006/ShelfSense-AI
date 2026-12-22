
# ShelfSense AI
### Predictive Inventory Intelligence & Spoilage Prevention System

ShelfSense AI is a machine learning-powered inventory management platform designed to help grocery stores and small retailers make smarter inventory decisions.

The system combines demand forecasting, inventory optimization, expiry monitoring, and intelligent discount recommendations to reduce stock shortages and minimize product wastage.

## Problem Statement

Traditional inventory management systems mainly track existing stock. They often rely on manual decisions for purchasing and expiry management.

ShelfSense AI aims to improve this process by:

- Predicting future product demand.
- Recommending optimal reorder quantities.
- Identifying products approaching expiration.
- Suggesting discounts for slow-moving products.
- Estimating potential revenue loss and waste reduction.

## Key Features

### 1. Inventory Management
- Product registration and management.
- Stock quantity tracking.
- Sales and purchase records.
- Batch-wise expiry tracking.

### 2. Demand Forecasting
- Seven-day product demand prediction.
- Historical sales analysis.
- Stockout risk identification.
- Automated reorder recommendations.

### 3. Spoilage Prevention
- Near-expiry product identification.
- Expiry risk assessment.
- Smart discount recommendations.
- Estimated revenue recovery.

### 4. Business Analytics
- Inventory overview dashboard.
- Product-wise sales analysis.
- Demand trends.
- Potential waste and financial impact.

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | HTML, CSS, JavaScript |
| Backend | Java, Spring Boot |
| Database | PostgreSQL |
| Machine Learning | Python, Scikit-learn, XGBoost |
| Data Processing | Pandas, NumPy |
| ML API | FastAPI |
| Visualization | Chart.js |
| Version Control | Git, GitHub |

## System Architecture

The application follows a hybrid architecture.

1. The frontend communicates with the Java Spring Boot backend.
2. Spring Boot handles application logic and database operations.
3. PostgreSQL stores products, inventory, sales and expiry records.
4. The Python ML service processes historical sales data and generates demand predictions.
5. Spring Boot integrates the predictions and generates inventory recommendations.
6. The frontend displays the results through interactive dashboards.

## Project Structure

```text
ShelfSense-AI/
├── frontend/
├── backend/
├── ml-service/
├── database/
├── docs/
├── .gitignore
└── README.md
```

## Development Roadmap

- [ ] Phase 0: Project initialization and GitHub setup.
- [ ] Phase 1: Dataset collection and preparation.
- [ ] Phase 2: Data preprocessing and exploratory analysis.
- [ ] Phase 3: Machine learning demand forecasting.
- [ ] Phase 4: Inventory reorder recommendation engine.
- [ ] Phase 5: Expiry risk and discount recommendation engine.
- [ ] Phase 6: Java Spring Boot backend development.
- [ ] Phase 7: Frontend dashboard development.
- [ ] Phase 8: Integration, testing and deployment.

## Current Development Status

Project initialization and repository setup.

**Status:** In Progress

## Future Scope

- Integration with real retail inventory systems.
- Local festival and seasonal demand analysis.
- Improved discount optimization.
- Multi-store inventory analytics.

## Author

Aayisha Mahira K

## License

This project is currently under development.
