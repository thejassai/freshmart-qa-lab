/**
 * db.js
 * SQLite (better-sqlite3) connection + schema + seed.
 * The database file (freshmart.db) is created and seeded automatically
 * on first start. Zero manual setup required.
 */
const path = require('path');
const Database = require('better-sqlite3');

const DB_PATH = path.join(__dirname, 'freshmart.db');
const db = new Database(DB_PATH);
db.pragma('journal_mode = WAL');

/**
 * The 12 seed products.
 * NOTE: "Lemons" and "Greek Yogurt" are intentionally seeded with stock = 0.
 * (Used to exercise the out-of-stock display behaviour.)
 */
const SEED_PRODUCTS = [
  { name: 'Apple',           price: 0.99,  category: 'Fruits',     stock: 50,  description: 'Crisp and juicy red apples, sold individually.' },
  { name: 'Banana',          price: 0.59,  category: 'Fruits',     stock: 120, description: 'Ripe yellow bananas, rich in potassium.' },
  { name: 'Lemons',          price: 1.25,  category: 'Fruits',     stock: 0,   description: 'Zesty fresh lemons, perfect for cooking and drinks.' },
  { name: 'Carrots',         price: 2.49,  category: 'Vegetables', stock: 80,  description: 'Fresh organic carrots, 1 lb bag.' },
  { name: 'Broccoli',        price: 1.89,  category: 'Vegetables', stock: 35,  description: 'Green broccoli crowns, locally sourced.' },
  { name: 'Potatoes',        price: 12.50, category: 'Vegetables', stock: 60,  description: 'Russet potatoes, 10 lb bag.' },
  { name: 'Whole Milk',      price: 2.79,  category: 'Dairy',      stock: 40,  description: 'Fresh whole milk, 1 gallon.' },
  { name: 'Cheddar Cheese',  price: 4.50,  category: 'Dairy',      stock: 25,  description: 'Sharp cheddar cheese block, 8 oz.' },
  { name: 'Greek Yogurt',    price: 5.25,  category: 'Dairy',      stock: 0,   description: 'Plain Greek yogurt, high protein, 32 oz tub.' },
  { name: 'Sourdough Bread', price: 3.49,  category: 'Bakery',     stock: 30,  description: 'Artisan sourdough loaf, baked fresh daily.' },
  { name: 'Croissant',       price: 1.75,  category: 'Bakery',     stock: 45,  description: 'Buttery flaky croissant, sold individually.' },
  { name: 'Bagel',           price: 1.20,  category: 'Bakery',     stock: 70,  description: 'Plain New York style bagel.' }
];

function init() {
  db.exec(`
    CREATE TABLE IF NOT EXISTS users (
      id INTEGER PRIMARY KEY AUTOINCREMENT,
      full_name TEXT NOT NULL,
      email TEXT NOT NULL UNIQUE,
      password TEXT NOT NULL,
      created_at TEXT DEFAULT CURRENT_TIMESTAMP
    );

    CREATE TABLE IF NOT EXISTS products (
      id INTEGER PRIMARY KEY AUTOINCREMENT,
      name TEXT NOT NULL,
      price REAL NOT NULL,
      category TEXT NOT NULL,
      stock INTEGER NOT NULL,
      description TEXT
    );

    CREATE TABLE IF NOT EXISTS orders (
      id INTEGER PRIMARY KEY AUTOINCREMENT,
      user_email TEXT,
      ship_name TEXT,
      ship_address TEXT,
      ship_city TEXT,
      ship_postal TEXT,
      items_json TEXT NOT NULL,
      total REAL NOT NULL,
      created_at TEXT DEFAULT CURRENT_TIMESTAMP
    );
  `);

  // Seed products only once (when the table is empty).
  const count = db.prepare('SELECT COUNT(*) AS c FROM products').get().c;
  if (count === 0) {
    const insert = db.prepare(
      'INSERT INTO products (name, price, category, stock, description) VALUES (?, ?, ?, ?, ?)'
    );
    const insertMany = db.transaction((rows) => {
      for (const p of rows) insert.run(p.name, p.price, p.category, p.stock, p.description);
    });
    insertMany(SEED_PRODUCTS);
    console.log(`[db] Seeded ${SEED_PRODUCTS.length} products.`);
  }
}

init();

module.exports = db;
