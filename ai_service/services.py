import os
import pickle
import numpy as np

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
MODELS_DIR = os.path.join(BASE_DIR, "models")

# --- Load models ---
with open(os.path.join(MODELS_DIR, "lead_scoring.pkl"), "rb") as f:
    lead_model = pickle.load(f)

with open(os.path.join(MODELS_DIR, "churn_model.pkl"), "rb") as f:
    churn_model = pickle.load(f)

with open(os.path.join(MODELS_DIR, "revenue_forecast.pkl"), "rb") as f:
    rev_model = pickle.load(f)


# --- Prediction functions ---
def predict_lead_score(lead_value, last_interaction_days):
    X = np.array([[lead_value, last_interaction_days]])
    pred = lead_model.predict(X)[0]
    return float(np.clip(pred, 0, 100))


def predict_churn(tenure, monthly_charges, total_charges):
    X = np.array([[tenure, monthly_charges, total_charges]])
    pred_prob = churn_model.predict_proba(X)[0][1]
    return float(np.clip(pred_prob, 0, 1))


def predict_revenue(current_mrr, months_active, growth_factor=1.0):
    # Use only the features that the model was trained on (current_mrr, months_active)
    X = np.array([[current_mrr, months_active]])
    pred = rev_model.predict(X)[0]
    # Apply growth factor manually if needed
    pred *= growth_factor
    return float(pred)
