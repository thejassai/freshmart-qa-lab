/* checkout.js — collects shipping/payment and places the order. */
const form = document.getElementById('checkout-form');
const messageBox = document.getElementById('message');

function showMessage(text, type) {
  messageBox.className = 'message ' + type;
  messageBox.textContent = text;
}

form.addEventListener('submit', async (e) => {
  e.preventDefault();
  showMessage('', '');

  const cart = getCart();
  if (!cart.length) {
    return showMessage('Your cart is empty.', 'error');
  }

  const shipping = {
    name: document.getElementById('ship-name').value.trim(),
    address: document.getElementById('ship-address').value.trim(),
    city: document.getElementById('ship-city').value.trim(),
    postal: document.getElementById('ship-postal').value.trim()
  };

  const payment = {
    cardNumber: document.getElementById('card-number').value.trim(),
    expiry: document.getElementById('card-expiry').value.trim(),
    cvv: document.getElementById('card-cvv').value.trim()
  };

  // Required fields
  if (!shipping.name || !shipping.address || !shipping.city || !shipping.postal) {
    return showMessage('Please complete all shipping fields.', 'error');
  }
  if (!payment.cardNumber || !payment.expiry || !payment.cvv) {
    return showMessage('Please complete all payment fields.', 'error');
  }

  const total = cart.reduce((sum, item) => sum + Number(item.price) * Number(item.qty), 0);

  try {
    const res = await fetch('/api/orders', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ shipping, items: cart, total })
    });
    const data = await res.json();
    if (!res.ok) return showMessage(data.error || 'Order failed.', 'error');

    // Stash the confirmation details and clear the cart.
    sessionStorage.setItem('freshmart_last_order', JSON.stringify(data));
    localStorage.removeItem(CART_KEY);
    window.location.href = '/order-confirmation.html';
  } catch (err) {
    showMessage('Something went wrong placing your order.', 'error');
  }
});
