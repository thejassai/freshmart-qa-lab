/**
 * server.js
 * FreshMart QA Lab — Express backend.
 * Serves the static front-end from /public and exposes a small JSON API.
 */
const path = require('path');
const express = require('express');
const session = require('express-session');
const db = require('./db');

const app = express();
const PORT = process.env.PORT || 3000;

app.use(express.json());
app.use(express.urlencoded({ extended: true }));
app.use(
  session({
    secret: 'freshmart-qa-lab-secret',
    resave: false,
    saveUninitialized: false,
    cookie: { httpOnly: true, maxAge: 1000 * 60 * 60 } // 1 hour
  })
);

// ---------------------------------------------------------------------------
// Static front-end
// ---------------------------------------------------------------------------
app.use(express.static(path.join(__dirname, 'public')));

// ---------------------------------------------------------------------------
// Helpers
// ---------------------------------------------------------------------------
const EMAIL_RE = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

// ---------------------------------------------------------------------------
// Auth API
// ---------------------------------------------------------------------------

/**
 * POST /api/register
 * Registers a new user.
 * NOTE: validation here deliberately checks only "required" + email format.
 */
app.post('/api/register', (req, res) => {
  const { fullName, email, password, confirmPassword } = req.body || {};

  if (!fullName || !email || !password || !confirmPassword) {
    return res.status(400).json({ error: 'All fields are required.' });
  }
  if (!EMAIL_RE.test(email)) {
    return res.status(400).json({ error: 'Please enter a valid email address.' });
  }

  // (Password length and confirm-password matching are not enforced here.)

  try {
    db.prepare(
      'INSERT INTO users (full_name, email, password) VALUES (?, ?, ?)'
    ).run(fullName, email, password);
  } catch (e) {
    if (String(e.message).includes('UNIQUE')) {
      return res.status(409).json({ error: 'An account with that email already exists.' });
    }
    return res.status(500).json({ error: 'Registration failed.' });
  }

  return res.json({ message: 'Registration successful. You can now log in.' });
});

/**
 * POST /api/login
 * Session-based authentication.
 */
app.post('/api/login', (req, res) => {
  const { email, password } = req.body || {};
  if (!email || !password) {
    return res.status(400).json({ error: 'Email and password are required.' });
  }

  const user = db
    .prepare('SELECT * FROM users WHERE email = ?')
    .get(email);

  if (!user || user.password !== password) {
    return res.status(401).json({ error: 'Invalid email or password.' });
  }

  req.session.user = { id: user.id, email: user.email, fullName: user.full_name };
  return res.json({ message: 'Login successful.', user: req.session.user });
});

/** POST /api/logout */
app.post('/api/logout', (req, res) => {
  req.session.destroy(() => res.json({ message: 'Logged out.' }));
});

/** GET /api/me — current session user (or null). */
app.get('/api/me', (req, res) => {
  res.json({ user: req.session.user || null });
});

// ---------------------------------------------------------------------------
// Products API
// ---------------------------------------------------------------------------

/**
 * GET /api/products
 * Returns all products. Filtering / searching / sorting is performed
 * client-side (keeps the DOM the single source of truth for Selenium).
 */
app.get('/api/products', (req, res) => {
  const products = db.prepare('SELECT * FROM products ORDER BY id').all();
  res.json({ products });
});

/** GET /api/products/:id */
app.get('/api/products/:id', (req, res) => {
  const product = db
    .prepare('SELECT * FROM products WHERE id = ?')
    .get(req.params.id);
  if (!product) return res.status(404).json({ error: 'Product not found.' });
  res.json({ product });
});

// ---------------------------------------------------------------------------
// Orders API
// ---------------------------------------------------------------------------

/**
 * POST /api/orders
 * Places an order. Persists it and returns the generated order id.
 */
app.post('/api/orders', (req, res) => {
  const { shipping, items, total } = req.body || {};
  if (!items || !Array.isArray(items) || items.length === 0) {
    return res.status(400).json({ error: 'Cart is empty.' });
  }
  const s = shipping || {};
  const info = db
    .prepare(
      `INSERT INTO orders
        (user_email, ship_name, ship_address, ship_city, ship_postal, items_json, total)
       VALUES (?, ?, ?, ?, ?, ?, ?)`
    )
    .run(
      (req.session.user && req.session.user.email) || null,
      s.name || null,
      s.address || null,
      s.city || null,
      s.postal || null,
      JSON.stringify(items),
      total
    );

  res.json({ orderId: info.lastInsertRowid, items, total });
});

/** GET /api/orders/:id */
app.get('/api/orders/:id', (req, res) => {
  const order = db.prepare('SELECT * FROM orders WHERE id = ?').get(req.params.id);
  if (!order) return res.status(404).json({ error: 'Order not found.' });
  order.items = JSON.parse(order.items_json);
  delete order.items_json;
  res.json({ order });
});

// ---------------------------------------------------------------------------
// Start
// ---------------------------------------------------------------------------
app.listen(PORT, () => {
  console.log('');
  console.log('  ===================================================================');
  console.log(`  FreshMart QA Lab running at http://localhost:${PORT} — Happy Testing!`);
  console.log('  ===================================================================');
  console.log('');
});
