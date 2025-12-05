import { useEffect, useState } from "react";
import {
  fetchChurnData,
  fetchRevenueForecast,
  fetchCustomers,
  fetchPredictions,
  fetchSubscriptions,
  fetchUsers,
} from "./api";
import type {
  CustomerResponse,
  SubscriptionResponse,
  UserResponse,
  PredictionResponse,
  ChurnRequest,
  RevenueRequest,
  ChurnResponse,
  RevenueResponse,
} from "./api";

import {
  LineChart,
  Line,
  XAxis,
  YAxis,
  Tooltip,
  ResponsiveContainer,
  BarChart,
  Bar,
  CartesianGrid,
} from "recharts";

import "./App.css";

function Dashboard() {
  const [churn, setChurn] = useState<ChurnResponse | null>(null);
  const [revenue, setRevenue] = useState<RevenueResponse | null>(null);
  const [customers, setCustomers] = useState<CustomerResponse[]>([]);
  const [predictions, setPredictions] = useState<PredictionResponse[]>([]);
  const [subscriptions, setSubscriptions] = useState<SubscriptionResponse[]>([]);
  const [users, setUsers] = useState<UserResponse[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const churnRequest: ChurnRequest = {
      customer_id: 1,
      tenure: 12,
      monthly_charges: 100,
      total_charges: 1200,
    };
    const revenueRequest: RevenueRequest = {
      customer_id: 1,
      current_mrr: 1000,
      months_active: 12,
      growth_factor: 1.05,
    };

    Promise.all([
      fetchChurnData(churnRequest).then(setChurn),
      fetchRevenueForecast(revenueRequest).then(setRevenue),
      fetchCustomers().then(setCustomers),
      fetchPredictions().then(setPredictions),
      fetchSubscriptions().then(setSubscriptions),
      fetchUsers().then(setUsers),
    ]).finally(() => setLoading(false));
  }, []);

  if (loading)
    return <div className="loading">Loading dashboard...</div>;

  const churnChartData =
    churn &&
    Object.entries(churn).map(([key, value]) => ({
      metric: key,
      value: typeof value === "number" ? value : 0,
    }));

  const revenueChartData =
    revenue &&
    Object.entries(revenue).map(([key, value]) => ({
      metric: key,
      value: typeof value === "number" ? value : 0,
    }));

  return (
  <div className="dashboard">
    {/* Hero / Intro Section */}
    <div className="hero">
      <h1>Predictive Revenue & Churn Intelligence</h1>
      <p>
        SaaS founders and product managers often stare at dashboards showing what already happened.
        This tool tells them what will happen next — who they’re about to lose, and how much revenue is at risk — 
        and gives them a chance to act before it happens.
      </p>
      <p>
        AI-powered analytics system for subscription-based or SaaS businesses that predicts who is likely to churn (cancel their subscription), 
        and how much revenue the company will likely make in the next period (week/month). It’s a predictive growth intelligence tool 
        that turns raw customer data into actionable business insights.
      </p>
    </div>

    {/* KPI Cards */}
    <div className="cards">
      <div className="card blue">
        <h2>Customers</h2>
        <p>{customers.length}</p>
      </div>
      <div className="card green">
        <h2>Subscriptions</h2>
        <p>{subscriptions.length}</p>
      </div>
      <div className="card orange">
        <h2>Users</h2>
        <p>{users.length}</p>
      </div>
    </div>

    {/* Charts */}
    <div className="charts">
      <div className="chart-card">
        <h2>Churn Metrics</h2>
        {churnChartData ? (
          <ResponsiveContainer width="100%" height={250}>
            <BarChart data={churnChartData}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="metric" />
              <YAxis />
              <Tooltip />
              <Bar dataKey="value" fill="#a78bfa" radius={[4, 4, 0, 0]} />
            </BarChart>
          </ResponsiveContainer>
        ) : (
          <p>No churn data</p>
        )}
      </div>

      <div className="chart-card">
        <h2>Revenue Metrics</h2>
        {revenueChartData ? (
          <ResponsiveContainer width="100%" height={250}>
            <LineChart data={revenueChartData}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="metric" />
              <YAxis />
              <Tooltip />
              <Line type="monotone" dataKey="value" stroke="#8b5cf6" strokeWidth={3} />
            </LineChart>
          </ResponsiveContainer>
        ) : (
          <p>No revenue data</p>
        )}
      </div>
    </div>

    {/* Predictions Table */}
    <div className="table-card">
      <h2>Predictions</h2>
      <table>
        <thead>
          <tr>
            {predictions.length > 0 &&
              Object.keys(predictions[0]).map((key) => (
                <th key={key}>{key}</th>
              ))}
          </tr>
        </thead>
        <tbody>
          {predictions.map((pred, idx) => (
            <tr key={idx}>
              {Object.values(pred).map((val, i) => (
                <td key={i}>{val}</td>
              ))}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  </div>
);

}

export default Dashboard;
