import React from "react";
import { useParams } from "react-router-dom";
import useFetch from "../hooks/useFetch";
import { fetchProductById } from "../services/api";
import Loader from "../components/Loader";
import "../styles/pages/productDetail.css";

const ProductDetail = () => {
  const { id } = useParams();
  const { data: product, loading, error } = useFetch(() => fetchProductById(id), [id]);

  if (loading) return <Loader />;
  if (error) return <p className="error">Failed to load product.</p>;
  if (!product) return <p className="error">Product not found.</p>;

  return (
    <div className="product-detail-container">
      <div className="detail-image">
        <img src={product.image} alt={product.title} />
      </div>
      <div className="detail-info">
        <h2>{product.title}</h2>
        <p className="detail-category">{product.category}</p>
        <p className="detail-desc">{product.description}</p>
        <p className="detail-price">${product.price}</p>
        <div className="detail-actions">
          <button className="btn-primary">Add to cart</button>
        </div>
      </div>
    </div>
  );
};

export default ProductDetail;
