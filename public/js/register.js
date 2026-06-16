/* register.js — client-side registration handling. */
const form = document.getElementById('register-form');
const messageBox = document.getElementById('message');

function showMessage(text, type) {
  messageBox.className = 'message ' + type;
  messageBox.textContent = text;
}

form.addEventListener('submit', async (e) => {
  e.preventDefault();
  messageBox.className = '';
  messageBox.textContent = '';

  const fullName = document.getElementById('fullName').value.trim();
  const email = document.getElementById('email').value.trim();
  const password = document.getElementById('password').value;
  const confirmPassword = document.getElementById('confirmPassword').value;

  // Required-field validation
  if (!fullName || !email || !password || !confirmPassword) {
    return showMessage('All fields are required.', 'error');
  }

  // Email format validation
  const emailRe = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  if (!emailRe.test(email)) {
    return showMessage('Please enter a valid email address.', 'error');
  }

  try {
    const res = await fetch('/api/register', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ fullName, email, password, confirmPassword })
    });
    const data = await res.json();
    if (!res.ok) return showMessage(data.error || 'Registration failed.', 'error');
    showMessage('Registration successful! Redirecting to login…', 'success');
    setTimeout(() => (window.location.href = '/login.html'), 1200);
  } catch (err) {
    showMessage('Something went wrong. Please try again.', 'error');
  }
});
