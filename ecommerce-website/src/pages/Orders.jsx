import React from "react";
import { Link } from "react-router-dom";
import "../styles/pages/orders.css";
import useFetch from "../hooks/useFetch";
import { fetchAllOrders } from "../services/api";

const Orders = () => {
  const { data: orders, loading, error } = useFetch(fetchAllOrders, []);

  if (loading) return <p className="loading">Loading orders...</p>;
  if (error) return <p className="error">Error loading orders</p>;
  if (!orders || orders.length === 0) return <p className="no-orders">No orders found.</p>;

  return (
    <div className="orders-container">
      <h2>My Orders</h2>

      {orders.map((order) => (
        <div key={order.id} className="order-card">
          
          <p><strong>Order ID:</strong> #{order.id}</p>
          <p><strong>Date:</strong> {new Date(order.orderDate).toLocaleString()}</p>
          <p><strong>Total:</strong> ${order.total.toFixed(2)}</p>

          <p>
            <strong>Status:</strong>{" "}
            <span className={`status-${order.status.toLowerCase()}`}>
              {order.status}
            </span>
          </p>

          <Link to={`/orders/${order.id}`} className="view-details-btn">
            View Details
          </Link>
        </div>
      ))}
    </div>
  );
};

export default Orders;
