/* order-confirmation.js — renders the most recent order summary. */
const confirmation = document.getElementById('confirmation');

const raw = sessionStorage.getItem('freshmart_last_order');
if (!raw) {
  confirmation.innerHTML = '<p>No recent order found.</p>';
} else {
  const order = JSON.parse(raw);
  const itemRows = order.items
    .map(
      (item) => `
      <tr>
        <td>${item.name}</td>
        <td>${item.qty}</td>
        <td>$${(Number(item.price) * Number(item.qty)).toFixed(2)}</td>
      </tr>`
    )
    .join('');

  confirmation.innerHTML = `
    <p>Thank you for your order!</p>
    <p>Order ID: <strong id="order-id">#${order.orderId}</strong></p>
    <table>
      <thead><tr><th>Item</th><th>Qty</th><th>Subtotal</th></tr></thead>
      <tbody>${itemRows}</tbody>
    </table>
    <p class="cart-summary">Total Paid: <strong id="order-total">$${Number(order.total).toFixed(2)}</strong></p>`;
}
