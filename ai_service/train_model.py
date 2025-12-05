import os
import pickle
import pandas as pd
import numpy as np
from sklearn.linear_model import LinearRegression, LogisticRegression
from sklearn.model_selection import train_test_split

os.makedirs("models", exist_ok=True)

churn_file = "data/WA_Fn-UseC_-Telco-Customer-Churn.xls"
if churn_file.endswith('.xls'):
    df_churn = pd.read_excel(churn_file, engine='xlrd')
else:
    df_churn = pd.read_excel(churn_file, engine='openpyxl')
    
df_churn['Churn'] = df_churn['Churn'].map({'Yes':1, 'No':0})

X_churn = df_churn[['tenure','MonthlyCharges','TotalCharges']]
X_churn = X_churn.fillna(0)
y_churn = df_churn['Churn']

model_churn = LogisticRegression(max_iter=1000)
model_churn.fit(X_churn, y_churn)

with open("models/churn_model.pkl", "wb") as f:
    pickle.dump(model_churn, f)
print("[INFO] Churn model trained and saved.")


lead_file = "data/Lead Scoring.csv"
df_lead = pd.read_csv(lead_file)

if 'lead_score' not in df_lead.columns:
    df_lead['lead_score'] = (df_lead['lead_value']*0.6 + (30 - df_lead['last_interaction_days'])*0.4).clip(0,100)

X_lead = df_lead[['lead_value','last_interaction_days']]
y_lead = df_lead['lead_score']

model_lead = LinearRegression()
model_lead.fit(X_lead, y_lead)

with open("models/lead_scoring.pkl", "wb") as f:
    pickle.dump(model_lead, f)
print("[INFO] Lead scoring model trained and saved.")


n = 500
current_mrr = np.random.randint(500, 5000, size=n)
months_active = np.random.randint(1, 36, size=n)
growth_factor = np.random.uniform(0.8, 1.5, size=n)
predicted_mrr = current_mrr * (1 + growth_factor) + np.random.randn(n)*100

df_rev = pd.DataFrame({
    'current_mrr': current_mrr,
    'months_active': months_active,
    'growth_factor': growth_factor,
    'predicted_mrr': predicted_mrr
})

X_rev = df_rev[['current_mrr','months_active','growth_factor']]
y_rev = df_rev['predicted_mrr']

model_rev = LinearRegression()
model_rev.fit(X_rev, y_rev)

with open("models/revenue_forecast.pkl", "wb") as f:
    pickle.dump(model_rev, f)
print("[INFO] Revenue forecast model trained and saved.")

print("[SUCCESS] All models are trained and saved in ./models/")
