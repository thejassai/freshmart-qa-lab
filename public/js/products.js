/* products.js — listing, filter, search and sort (all client-side). */
let ALL_PRODUCTS = [];

const grid = document.getElementById('product-grid');
const searchInput = document.getElementById('search-input');
const searchBtn = document.getElementById('search-btn');
const categoryFilter = document.getElementById('category-filter');
const sortSelect = document.getElementById('sort-select');

async function loadProducts() {
  const res = await fetch('/api/products');
  const data = await res.json();
  ALL_PRODUCTS = data.products;
  applyView();
}

function applyView() {
  let view = ALL_PRODUCTS.slice();

  // Category filter
  const category = categoryFilter.value;
  if (category !== 'all') {
    view = view.filter((p) => p.category === category);
  }

  // Search by name
  const term = searchInput.value.trim();
  if (term) {
    view = view.filter((p) => p.name.indexOf(term) !== -1);
  }

  // Sort by price
  const sort = sortSelect.value;
  if (sort === 'price-asc') {
    view.sort((a, b) => ('' + a.price).localeCompare('' + b.price));
  } else if (sort === 'price-desc') {
    view.sort((a, b) => b.price - a.price);
  }

  renderProducts(view);
}

function renderProducts(products) {
  if (!products.length) {
    grid.innerHTML = '<p id="no-results">No products found.</p>';
    return;
  }
  grid.innerHTML = products
    .map(
      (p) => `
      <div class="product-card" data-product-id="${p.id}">
        <div class="thumb"><img src="${productImage(p.name)}" alt="${p.name}"></div>
        <div class="name"><a href="/product.html?id=${p.id}">${p.name}</a></div>
        <div class="category">${p.category}</div>
        <div class="price">$${Number(p.price).toFixed(2)}</div>
        <div class="stock">Stock: ${p.stock}</div>
      </div>`
    )
    .join('');
}

searchBtn.addEventListener('click', applyView);
searchInput.addEventListener('keyup', (e) => {
  if (e.key === 'Enter') applyView();
});
categoryFilter.addEventListener('change', applyView);
sortSelect.addEventListener('change', applyView);

loadProducts();
