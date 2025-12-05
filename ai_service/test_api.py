import requests

BASE_URL = "http://127.0.0.1:8000"

# --- Lead Scoring ---
lead_payload = {
    "customer_id": 1,
    "lead_value": 75.0,
    "last_interaction_days": 10
}

lead_resp = requests.post(f"{BASE_URL}/predict/lead", json=lead_payload)
print("Lead Scoring Response:", lead_resp.json())

# --- Churn Prediction ---
churn_payload = {
    "customer_id": 1,
    "tenure": 15,
    "monthly_charges": 70.0,
    "total_charges": 1050.0
}

churn_resp = requests.post(f"{BASE_URL}/predict/churn", json=churn_payload)
print("Churn Prediction Response:", churn_resp.json())

# --- Revenue Forecast ---
rev_payload = {
    "customer_id": 1,
    "current_mrr": 500.0,
    "months_active": 12
}

# Optionally include growth_factor
growth_factor = 1.1
if growth_factor is not None:
    rev_payload["growth_factor"] = growth_factor

rev_resp = requests.post(f"{BASE_URL}/predict/revenue", json=rev_payload)

# Check for valid response
if rev_resp.status_code == 200:
    print("Revenue Forecast Response:", rev_resp.json())
else:
    print(f"[ERROR] Revenue Forecast failed with status {rev_resp.status_code}: {rev_resp.text}")
