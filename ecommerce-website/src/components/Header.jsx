import React from "react";
import { Link } from "react-router-dom";
import { FaShoppingCart, FaBell, FaUser } from "react-icons/fa";
import "../styles/components/header.css";

const Header = () => {
  return (
    <header className="app-header">
      <div className="header-left">
        <Link to="/" className="logo">InnoShop</Link>
      </div>
      <div className="header-right">
        <button className="icon-btn" aria-label="cart">
          <FaShoppingCart />
        </button>
        <button className="icon-btn" aria-label="notifications">
          <FaBell />
        </button>
        <button className="icon-btn" aria-label="profile">
          <FaUser />
        </button>
      </div>
    </header>
  );
};

export default Header;
