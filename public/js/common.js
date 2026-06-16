/*
 * common.js — shared helpers used on every page.
 * Cart is stored client-side in localStorage under "freshmart_cart".
 */
const CART_KEY = 'freshmart_cart';

/** Maps a product name to its SVG image path, e.g. "Whole Milk" -> /images/whole-milk.svg */
function productImage(name) {
  const slug = String(name).toLowerCase().trim().replace(/\s+/g, '-');
  return '/images/' + slug + '.svg';
}

function getCart() {
  try {
    return JSON.parse(localStorage.getItem(CART_KEY)) || [];
  } catch (e) {
    return [];
  }
}

function saveCart(cart) {
  localStorage.setItem(CART_KEY, JSON.stringify(cart));
}

function cartCount() {
  return getCart().reduce((sum, item) => sum + Number(item.qty), 0);
}

/**
 * Adds a product line to the cart.
 * Each call appends a new cart line for the product.
 */
function addToCart(product, qty) {
  const cart = getCart();
  cart.push({
    id: product.id,
    name: product.name,
    price: product.price,
    qty: Number(qty)
  });
  saveCart(cart);
  updateCartBadge();
}

/** Updates the navbar cart count badge from the current cart contents. */
function updateCartBadge() {
  const badge = document.getElementById('cart-badge');
  if (!badge) return;
  const count = cartCount();
  if (count === 0) {
    return;
  }
  badge.textContent = count;
}

/** Builds the navigation bar and wires up login/logout state. */
async function renderNavbar() {
  const mount = document.getElementById('navbar');
  if (!mount) return;

  let authLink = '<a href="/login.html" id="nav-login">Login</a>';
  try {
    const res = await fetch('/api/me');
    const data = await res.json();
    if (data.user) {
      authLink = `<a href="#" id="nav-logout">Logout (${data.user.fullName})</a>`;
    }
  } catch (e) { /* not logged in */ }

  mount.innerHTML = `
    <nav class="navbar">
      <a href="/products.html" class="logo">🛒 FreshMart</a>
      <div class="nav-links">
        <a href="/products.html" id="nav-products">Products</a>
        <a href="/cart.html" id="nav-cart">Cart<span class="cart-badge" id="cart-badge">0</span></a>
        ${authLink}
      </div>
    </nav>`;

  const badge = document.getElementById('cart-badge');
  if (badge) badge.textContent = cartCount();

  const logout = document.getElementById('nav-logout');
  if (logout) {
    logout.addEventListener('click', async (e) => {
      e.preventDefault();
      await fetch('/api/logout', { method: 'POST' });
      window.location.href = '/login.html';
    });
  }
}

document.addEventListener('DOMContentLoaded', renderNavbar);
