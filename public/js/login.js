/* login.js — client-side login handling. */
const form = document.getElementById('login-form');
const messageBox = document.getElementById('message');

function showMessage(text, type) {
  messageBox.className = 'message ' + type;
  messageBox.textContent = text;
}

form.addEventListener('submit', async (e) => {
  e.preventDefault();
  messageBox.className = '';
  messageBox.textContent = '';

  const email = document.getElementById('email').value.trim();
  const password = document.getElementById('password').value;

  if (!email || !password) {
    return showMessage('Email and password are required.', 'error');
  }

  try {
    const res = await fetch('/api/login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ email, password })
    });
    const data = await res.json();
    if (!res.ok) return showMessage(data.error || 'Login failed.', 'error');
    showMessage('Login successful! Redirecting…', 'success');
    setTimeout(() => (window.location.href = '/products.html'), 900);
  } catch (err) {
    showMessage('Something went wrong. Please try again.', 'error');
  }
});
