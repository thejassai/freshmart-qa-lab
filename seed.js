/**
 * seed.js
 * Standalone seed entry point (npm run seed).
 * Requiring db.js triggers schema creation + product seeding.
 */
require('./db');
console.log('[seed] Database initialised and seeded.');
process.exit(0);
