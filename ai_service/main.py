from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from schemas import (
    LeadScoreRequest, LeadScoreResponse,
    ChurnRequest, ChurnResponse,
    RevenueForecastRequest, RevenueForecastResponse,
)
from services import predict_lead_score, predict_churn, predict_revenue
import os

origins = [
    "http://localhost:5173",
    "http://localhost:3000",
]

app = FastAPI(title="AI Prediction Service", version="1.0")

app.add_middleware(
    CORSMiddleware,
    allow_origins=origins,
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

@app.get("/")
def root():
    return {"message": "AI Prediction Service is running!"}


@app.post("/predict/lead", response_model=LeadScoreResponse)
def predict_lead(data: LeadScoreRequest):
    score = predict_lead_score(data.lead_value, data.last_interaction_days)
    return {"customer_id": data.customer_id, "lead_score": score}


@app.post("/predict/churn", response_model=ChurnResponse)
def predict_churn_route(data: ChurnRequest):
    prob = predict_churn(data.tenure, data.monthly_charges, data.total_charges)
    return {"customer_id": data.customer_id, "churn_probability": prob}


@app.post("/predict/revenue", response_model=RevenueForecastResponse)
def predict_revenue_route(data: RevenueForecastRequest):
    forecast = predict_revenue(
        data.current_mrr, data.months_active, data.growth_factor or 1.0
    )
    return {"customer_id": data.customer_id, "predicted_mrr": forecast}


if __name__ == "__main__":
    import uvicorn
    port = int(os.getenv("PORT", 8000))
    uvicorn.run("main:app", host="0.0.0.0", port=port, reload=False)
