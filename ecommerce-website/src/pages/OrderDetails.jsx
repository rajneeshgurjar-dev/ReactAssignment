import React, { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import axios from "axios";
import "../styles/pages/orderDetails.css";

const OrderDetails = () => {
  const { id } = useParams();
  const [order, setOrder] = useState(null); // initial state is null (loading)

  useEffect(() => {
    axios
      .get(`http://localhost:8080/api/orders/${id}`)
      .then((res) => setOrder(res.data))
      .catch(() => setOrder({})); // set empty object to avoid crashing
  }, [id]);

  // ✅ Show loading state while data is being fetched
  if (order === null) {
    return <div className="order-details-container">Loading...</div>;
  }

  // ✅ If API failed / no data found
  if (!order.id) {
    return <div className="order-details-container">Order Not Found</div>;
  }

  // Status Progress Tracker
  const steps = ["ORDERED", "SHIPPED", "OUT_FOR_DELIVERY", "DELIVERED"];
  const statusIndex = steps.indexOf(order.status);

  return (
    <div className="order-details-container">
      <h2>Order Details</h2>

      {/* Order Info */}
      <div className="order-info-box">
        <p><strong>Order ID:</strong> {order.id}</p>
        <p><strong>Date:</strong> {new Date(order.orderDate).toLocaleString()}</p>
        <p><strong>Total Amount:</strong> ₹{order.total?.toFixed(2)}</p>
        <p><strong>Promo Code:</strong> {order.promoCode || "None"}</p>
      </div>

      {/* Progress Meter */}
      <div className="progress-track">
        <div className="progress-bar">
          <div
            className="progress-fill"
            style={{ width: `${(statusIndex / 3) * 100}%` }}
          ></div>
        </div>
        <div className="progress-steps">
          {steps.map((step, index) => (
            <div className="step" key={index}>
              <div className={`dot ${index <= statusIndex ? "active" : ""}`}></div>
              <p className={index <= statusIndex ? "active-text" : ""}>{step.replace("_", " ")}</p>
            </div>
          ))}
        </div>
      </div>

      {/* Items */}
      <h3>Items</h3>
      <div className="items-list">
        {order.items?.length > 0 ? (
          order.items.map((item) => (
            <div className="item-card" key={item.id}>
              <img src={item.image} alt={item.title} />
              <div className="item-info">
                <p>{item.title}</p>
                <span>Qty: {item.qty}</span>
              </div>
              <p className="item-price">₹{(item.price * item.qty).toFixed(2)}</p>
            </div>
          ))
        ) : (
          <p>No items found in this order.</p>
        )}
      </div>

      {/* Address */}
      <div className="delivery-box">
        <h3>Delivery Address</h3>
        {order.address ? (
          <>
            <p><strong>Name:</strong> {order.address.fullName}</p>
            <p><strong>Phone:</strong> {order.address.phone}</p>
            <p><strong>Address:</strong> {order.address.street}, {order.address.city}</p>
            <p><strong>Pincode:</strong> {order.address.pincode}</p>
          </>
        ) : (
          <p style={{ color: "gray" }}>No address information available.</p>
        )}
      </div>

      {/* Back Button */}
      <div className="buttons-row">
        <Link to="/orders" className="back-btn">← Back to Orders</Link>
      </div>
    </div>
  );
};

export default OrderDetails;
