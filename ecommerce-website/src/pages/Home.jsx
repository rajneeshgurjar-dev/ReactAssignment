import React, { useMemo, useState } from "react";
import ProductCard from "../components/ProductCard";
import Loader from "../components/Loader";
import useFetch from "../hooks/useFetch";
import { fetchAllProducts, fetchAllCategories } from "../services/api";
import "../styles/pages/home.css";

const Home = () => {
  const { data: products, loading: pLoading, error: pError } = useFetch(fetchAllProducts, []);
  const { data: categories, loading: cLoading } = useFetch(fetchAllCategories, []);
  const [search, setSearch] = useState("");
  const [activeCategory, setActiveCategory] = useState("all");

  const filtered = useMemo(() => {
    if (!products) return [];
    let arr = products;

    if (activeCategory !== "all") {
      arr = arr.filter((p) => p.category.toLowerCase() === activeCategory.toLowerCase());
    }

    if (search.trim() !== "") {
      const q = search.toLowerCase();
      arr = arr.filter(
        (p) => p.title.toLowerCase().includes(q) || p.description.toLowerCase().includes(q)
      );
    }

    return arr;
  }, [products, activeCategory, search]);

  if (pLoading || cLoading) return <Loader />;
  if (pError) return <p className="error">Error loading products: {pError.message}</p>;

  const grouped = filtered.reduce((acc, prod) => {
    (acc[prod.category] = acc[prod.category] || []).push(prod);
    return acc;
  }, {});

  return (
    <div className="home-page">
      <section className="controls">
        <input
          className="search-input"
          placeholder="Search products..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />

        <div className="category-filter">
          <button
            className={activeCategory === "all" ? "active" : ""}
            onClick={() => setActiveCategory("all")}
          >
            All
          </button>

          {categories &&
            categories.map((c) => {
              const categoryLower = c.toLowerCase();
              return (
                <button
                  key={c}
                  className={activeCategory === categoryLower ? "active" : ""}
                  onClick={() => setActiveCategory(categoryLower)}
                >
                  {c}
                </button>
              );
            })}
        </div>
      </section>

      <section className="product-sections">
        {Object.keys(grouped).length === 0 ? (
          <p>No products found.</p>
        ) : (
          Object.entries(grouped).map(([category, items]) => (
            <div key={category} className="category-block">
              <h3 className="category-title">{category}</h3>
              <div className="product-grid">
                {items.map((p) => (
                  <ProductCard key={p.id} product={p} />
                ))}
              </div>
            </div>
          ))
        )}
      </section>
    </div>
  );
};

export default Home;
