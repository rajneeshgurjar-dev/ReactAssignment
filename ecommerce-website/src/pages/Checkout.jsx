import React, { useState } from "react";
import { useDispatch, useSelector } from "react-redux";
import {
  clearCart,
  removeFromCart,
  addToCart,
  decreaseQty,
} from "../store/cartSlice";
import "../styles/pages/checkout.css";
import { useNavigate } from "react-router-dom";
import axios from "axios";

const Checkout = () => {
  const navigate = useNavigate();
  const dispatch = useDispatch();
  const { cart } = useSelector((state) => state.cart);

  const [promo, setPromo] = useState("");
  const [discountPercent, setDiscountPercent] = useState(0);

  const [address, setAddress] = useState({
    name: "",
    phone: "",
    addressLine: "",
    city: "",
    pincode: "",
  });

  const subtotal = cart.reduce((sum, item) => sum + item.price * item.qty, 0);
  const discountAmount = subtotal * discountPercent;
  const total = subtotal - discountAmount;

  // ✅ FIXED PROMO APPLY
  const handleApplyPromo = async () => {
    if (!promo.trim()) {
      alert("Please enter a promo code.");
      return;
    }

    try {
      const response = await axios.post(
        "http://localhost:8080/api/promos/validate",
        { code: promo.trim().toUpperCase() } // ✅ Always uppercase
      );

      if (response.data.discountPercent > 0) {
        setDiscountPercent(response.data.discountPercent / 100); // convert % to decimal
        alert("✅ " + response.data.message);
      } else {
        setDiscountPercent(0);
        alert("❌ Invalid Promo Code");
      }
    } catch (error) {
      console.error("Promo API Error:", error);
      alert("❌ Invalid Promo Code");
      setDiscountPercent(0);
    }
  };

  // ✅ FIXED handleOrder
  const handleOrder = async () => {
    if (!address.name || !address.phone || !address.addressLine || !address.city || !address.pincode) {
      alert("⚠️ Please fill your delivery address before placing an order.");
      return;
    }

    const orderPayload = {
      items: cart.map((item) => ({
        productId: item.id,
        qty: item.qty,
      })),
      promoCode: promo.trim().toUpperCase(), // ✅ Send uppercase
      address: {
        fullName: address.name,
        phone: address.phone,
        street: address.addressLine,
        city: address.city,
        pincode: address.pincode,
      },
    };

    try {
      await axios.post("http://localhost:8080/api/orders/checkout", orderPayload);

      dispatch(clearCart());
      alert("✅ Order placed successfully!");
      navigate("/orders");
    } catch (err) {
      console.error("Checkout Error:", err);
      alert("❌ Failed to place order. Please try again.");
    }
  };

  return (
    <div className="checkout-container">
      {/* LEFT SECTION */}
      <div className="checkout-left">
        <h2>Your Items</h2>
        <div className="checkout-items-box">
          {cart.map((item) => (
            <div className="checkout-item" key={item.id}>
              <div className="checkout-item-info">
                <img src={item.image} alt={item.title} />
                <div>
                  <h4>{item.title}</h4>
                  <p>₹{item.price}</p>
                </div>
              </div>

              <div className="checkout-qty">
                <button onClick={() => dispatch(decreaseQty(item.id))}>-</button>
                <span>{item.qty}</span>
                <button onClick={() => dispatch(addToCart(item))}>+</button>
              </div>

              <div className="checkout-price">
                ₹{(item.price * item.qty).toFixed(2)}
              </div>

              <button className="remove-btn" onClick={() => dispatch(removeFromCart(item.id))}>
                Remove
              </button>
            </div>
          ))}
        </div>
      </div>

      {/* RIGHT SECTION */}
      <div className="checkout-right">
        {/* Promo Code */}
        <div className="checkout-box">
          <h3>Promo Code</h3>
          <div className="promo-row">
            <input
              type="text"
              placeholder="Enter promo code (e.g., SAVE10)"
              value={promo}
              onChange={(e) => setPromo(e.target.value)}
            />
            <button onClick={handleApplyPromo}>Apply</button>
          </div>
        </div>

        {/* Address */}
        <div className="checkout-box">
          <h3>Delivery Address</h3>
          <form className="address-form">
            <input type="text" placeholder="Full Name" value={address.name} onChange={(e) => setAddress({ ...address, name: e.target.value })} />
            <input type="text" placeholder="Phone Number" value={address.phone} onChange={(e) => setAddress({ ...address, phone: e.target.value })} />
            <input type="text" placeholder="House / Street / Area" value={address.addressLine} onChange={(e) => setAddress({ ...address, addressLine: e.target.value })} />
            <input type="text" placeholder="City" value={address.city} onChange={(e) => setAddress({ ...address, city: e.target.value })} />
            <input type="text" placeholder="Pincode" value={address.pincode} onChange={(e) => setAddress({ ...address, pincode: e.target.value })} />
          </form>
        </div>

        {/* Summary */}
        <div className="checkout-box summary-box">
          <p>Subtotal: <span>₹{subtotal.toFixed(2)}</span></p>
          <p>Discount: <span>-₹{discountAmount.toFixed(2)}</span></p>
          <h3>Total: <span>₹{total.toFixed(2)}</span></h3>

          <button className="place-order-btn" onClick={handleOrder}>
            Place Order
          </button>
        </div>
      </div>
    </div>
  );
};

export default Checkout;
