/* product.js — product detail + add to cart. */
const detail = document.getElementById('product-detail');
const messageBox = document.getElementById('message');

function getProductId() {
  const params = new URLSearchParams(window.location.search);
  return params.get('id');
}

async function loadProduct() {
  const id = getProductId();
  if (!id) {
    detail.innerHTML = '<p>No product specified.</p>';
    return;
  }

  const res = await fetch('/api/products/' + id);
  if (!res.ok) {
    detail.innerHTML = '<p>Product not found.</p>';
    return;
  }
  const { product } = await res.json();

  // Stock availability label.
  const stockLabel = product.stock >= 0
    ? '<span id="stock-status" class="in-stock">In Stock</span>'
    : '<span id="stock-status" class="out-of-stock">Out of Stock</span>';

  detail.innerHTML = `
    <div class="product-card" style="max-width:520px;" data-product-id="${product.id}">
      <div class="thumb" style="height:200px;"><img src="${productImage(product.name)}" alt="${product.name}"></div>
      <h1 id="product-name">${product.name}</h1>
      <p class="category" id="product-category">${product.category}</p>
      <p class="price" id="product-price">$${Number(product.price).toFixed(2)}</p>
      <p id="product-description">${product.description || ''}</p>
      <p>Stock count: <span id="stock-count">${product.stock}</span></p>
      <p>${stockLabel}</p>

      <div class="form-group" style="max-width:140px;">
        <label for="quantity">Quantity</label>
        <input type="number" id="quantity" value="1" min="1">
      </div>
      <button type="button" id="add-to-cart-btn">Add to Cart</button>
    </div>`;

  document.getElementById('add-to-cart-btn').addEventListener('click', () => {
    const qty = document.getElementById('quantity').value;
    addToCart(product, qty);
    messageBox.className = 'message success';
    messageBox.textContent = `${product.name} added to cart.`;
  });
}

loadProduct();
