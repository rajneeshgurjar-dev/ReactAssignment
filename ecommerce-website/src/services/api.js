import axios from "axios";

const BASE = "http://localhost:8080/api"; // ✅ Spring Boot Base URL

const api = axios.create({
  baseURL: BASE,
  headers: { "Content-Type": "application/json" },
});

// ✅ Fetch all products
export async function fetchAllProducts() {
  const res = await api.get("/products");
  return res.data;
}

// ✅ Fetch categories
export async function fetchAllCategories() {
  const res = await api.get("/products/categories");
  return res.data;
}

// ✅ Fetch product by ID
export async function fetchProductById(id) {
  const res = await api.get(`/products/${id}`);
  return res.data;
}

// ✅ Validate Promo Code
export async function validatePromo(code) {
  const res = await api.post(`/promos/validate`, { code });
  return res.data;
}

// ✅ Checkout - Place order
export async function checkoutOrder(payload) {
  const res = await api.post(`/orders/checkout`, payload);
  return res.data;
}
export async function fetchAllOrders() {
  const res = await api.get("/orders");
  return res.data;
}
export async function fetchOrderById(id) {
  const res = await api.get(`/orders/${id}`);
  return res.data;
}
