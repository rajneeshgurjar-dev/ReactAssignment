import React from "react";
import { useNavigate } from "react-router-dom";
import "../styles/components/productCard.css";

const ProductCard = ({ product }) => {
  const nav = useNavigate();
  return (
    <article className="product-card" onClick={() => nav(`/product/${product.id}`)}>
      <div className="card-image">
        <img src={product.image} alt={product.title} />
      </div>
      <div className="card-body">
        <h4 className="card-title">{product.title}</h4>
        <p className="card-price">${product.price}</p>
      </div>
    </article>
  );
};

export default ProductCard;
