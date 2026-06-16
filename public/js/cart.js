/* cart.js — cart rendering, inline quantity update and removal. */
const cartContainer = document.getElementById('cart-container');

function lineSubtotal(item) {
  return Number(item.price) * Number(item.qty);
}

function computeTotal() {
  return getCart().reduce((sum, item) => sum + lineSubtotal(item), 0);
}

function renderCart() {
  const cart = getCart();

  if (!cart.length) {
    cartContainer.innerHTML = '<p id="empty-cart">Your cart is empty. <a href="/products.html">Browse products</a></p>';
    return;
  }

  const rows = cart
    .map(
      (item, index) => `
      <tr data-index="${index}" data-product-id="${item.id}">
        <td class="item-name">${item.name}</td>
        <td class="item-price">$${Number(item.price).toFixed(2)}</td>
        <td>
          <input type="number" class="qty-input" data-index="${index}" value="${item.qty}">
        </td>
        <td class="item-subtotal">$${lineSubtotal(item).toFixed(2)}</td>
        <td><button type="button" class="btn-danger remove-btn" data-index="${index}">Remove</button></td>
      </tr>`
    )
    .join('');

  cartContainer.innerHTML = `
    <table id="cart-table">
      <thead>
        <tr><th>Item</th><th>Price</th><th>Quantity</th><th>Subtotal</th><th></th></tr>
      </thead>
      <tbody>${rows}</tbody>
    </table>
    <div class="cart-summary">
      Total: <strong id="cart-total">$${computeTotal().toFixed(2)}</strong>
    </div>
    <div style="margin-top:16px; text-align:right;">
      <a href="/checkout.html"><button type="button" id="checkout-btn">Proceed to Checkout</button></a>
    </div>`;

  wireEvents();
}

function wireEvents() {
  // Inline quantity change — updates the row subtotal.
  document.querySelectorAll('.qty-input').forEach((input) => {
    input.addEventListener('change', (e) => {
      const index = Number(e.target.dataset.index);
      const cart = getCart();
      cart[index].qty = Number(e.target.value);
      saveCart(cart);

      const row = e.target.closest('tr');
      row.querySelector('.item-subtotal').textContent =
        '$' + lineSubtotal(cart[index]).toFixed(2);

      updateCartBadge();
    });
  });

  // Remove item.
  document.querySelectorAll('.remove-btn').forEach((btn) => {
    btn.addEventListener('click', (e) => {
      const index = Number(e.target.dataset.index);
      const cart = getCart();
      cart.splice(index, 1);
      saveCart(cart);
      renderCart();
      updateCartBadge();
    });
  });
}

renderCart();
