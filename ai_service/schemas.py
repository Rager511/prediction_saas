from pydantic import BaseModel

# --- Lead Scoring ---
class LeadScoreRequest(BaseModel):
    customer_id: int
    lead_value: float
    last_interaction_days: float

class LeadScoreResponse(BaseModel):
    customer_id: int
    lead_score: float


# --- Churn Prediction ---
class ChurnRequest(BaseModel):
    customer_id: int
    tenure: float
    monthly_charges: float
    total_charges: float

class ChurnResponse(BaseModel):
    customer_id: int
    churn_probability: float


# --- Revenue Forecast ---
class RevenueForecastRequest(BaseModel):
    customer_id: int
    current_mrr: float
    months_active: int = 0
    growth_factor: float = 1.0

class RevenueForecastResponse(BaseModel):
    customer_id: int
    predicted_mrr: float
