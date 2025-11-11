import React from "react";
import { Link } from "react-router-dom";
import { useSelector } from "react-redux";
import { FaShoppingCart, FaBell, FaUser } from "react-icons/fa";
import "../styles/components/header.css";

const Header = () => {
  const cart = useSelector((state) => state.cart.cart);
  const cartCount = cart.reduce((acc, item) => acc + item.qty, 0);

  return (
    <header className="app-header">
      <div className="header-left">
        <Link to="/" className="logo">InnoShop</Link>
      </div>

      <div className="header-right">
        <Link to="/cart" className="icon-btn cart-btn" aria-label="cart">
          <FaShoppingCart />
          {cartCount > 0 && <span className="cart-badge">{cartCount}</span>}
        </Link>

        <button className="icon-btn" aria-label="notifications">
          <FaBell />
        </button>

        {/* ✅ Profile Dropdown */}
        <div className="profile-menu-wrapper">
          <button className="icon-btn" aria-label="profile">
            <FaUser />
          </button>

          <div className="profile-dropdown">
            <Link to="/profile">Profile</Link>
            <Link to="/orders">My Orders</Link>
            <button className="logout-btn">Logout</button>
          </div>
        </div>
      </div>
    </header>
  );
};

export default Header;
