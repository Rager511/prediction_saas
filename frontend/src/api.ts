const API_URL = import.meta.env.VITE_API_URL; 
const USERNAME = import.meta.env.VITE_API_USERNAME || 'imad';
const PASSWORD = import.meta.env.VITE_API_PASSWORD || 'imad';

// Helper function to create headers with authentication
function getAuthHeaders(): HeadersInit {
  const credentials = btoa(`${USERNAME}:${PASSWORD}`);
  return {
    'Authorization': `Basic ${credentials}`,
    'Content-Type': 'application/json',
  };
}

// Error helper
async function handleResponse(res: Response) {
  if (!res.ok) {
    const text = await res.text();
    console.error('API error:', res.status, text);
    throw new Error(`API request failed: ${res.status}`);
  }
  return res.json();
}

// DTO types
export interface PredictionRequest { customerId: number; value: number; lastInteractionDays: number; }

export interface PredictionResponse {
  predictionId: number;
  customerId: number;
  churnProbability: number;
  expectedRevenueChange: number;
  generatedAt: string;
  status: string;
}

export interface LeadScoreRequest { customerId: number; value: number; lastInteractionDays: number; }
export interface LeadScoreResponse { leadScore: number; confidence?: number; }
export interface ChurnRequest {
    customer_id: number;     
    tenure: number;
    monthly_charges: number;
    total_charges: number;
}

export interface ChurnResponse {
    customer_id: number;
    churn_probability: number;
}

export interface RevenueRequest {
    customer_id: number;   
    current_mrr: number;
    months_active: number;
    growth_factor?: number;  
}
export interface RevenueResponse {
    customer_id: number;
    predicted_mrr: number;
}
export interface CustomerResponse { id: number; name: string; email: string; planType: string; mrr: number; }
export interface MetricsResponse { id: number; customerId: number; month: string; logins?: number; featureUsage?: number; supportTickets?: number; churned: boolean; }
export interface SubscriptionResponse { id: number; customerId: number; customerName: string; customerPlanType: string; startDate: string; endDate: string; amount: number; status: string; }
export interface UserResponse { id: number; username: string; email: string; role: string; }

// --- AI Service ---
export async function fetchLeadScore(request: LeadScoreRequest) {
  const res = await fetch(`${API_URL}/api/ai/lead_score`, {
    method: 'POST',
    headers: getAuthHeaders(),
    body: JSON.stringify(request),
  });
  return handleResponse(res) as Promise<LeadScoreResponse>;
}

export async function fetchChurnData(request: ChurnRequest) {
  const res = await fetch(`${API_URL}/api/ai/churn`, {
    method: 'POST',
    headers: getAuthHeaders(),
    body: JSON.stringify(request),
  });
  return handleResponse(res) as Promise<ChurnResponse>;
}

export async function fetchRevenueForecast(request: RevenueRequest) {
  const res = await fetch(`${API_URL}/api/ai/revenue`, {
    method: 'POST',
    headers: getAuthHeaders(),
    body: JSON.stringify(request),
  });
  return handleResponse(res) as Promise<RevenueResponse>;
}

// --- Backend Endpoints ---
export async function fetchCustomers() {
  const res = await fetch(`${API_URL}/api/customers`, { headers: getAuthHeaders() });
  return handleResponse(res) as Promise<CustomerResponse[]>;
}

export async function fetchMetrics() {
  const res = await fetch(`${API_URL}/api/metrics`, { headers: getAuthHeaders() });
  return handleResponse(res) as Promise<MetricsResponse[]>;
}

export async function fetchPredictions() {
  const res = await fetch(`${API_URL}/api/predictions`, { headers: getAuthHeaders() });
  return handleResponse(res) as Promise<PredictionResponse[]>;
}

export async function fetchSubscriptions() {
  const res = await fetch(`${API_URL}/api/subscriptions`, { headers: getAuthHeaders() });
  return handleResponse(res) as Promise<SubscriptionResponse[]>;
}

export async function fetchUsers() {
  const res = await fetch(`${API_URL}/api/users`, { headers: getAuthHeaders() });
  return handleResponse(res) as Promise<UserResponse[]>;
}
