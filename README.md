# FreshMart — QA Practice Lab 🛒

FreshMart is a small, self-contained e-commerce web application built **for QA
trainees to practice testing** — both manual and automated. It ships with a
clean, framework-free front end (ideal for Selenium), a tiny Express + SQLite
backend, and a ready-to-grow Java/TestNG automation skeleton.

> Your mission, should you choose to accept it: **find the bugs, write the test
> cases, and automate them.** This app contains a number of intentionally
> planted defects across its pages. Happy hunting!

---

## What's inside

```
Testing/
├── server.js                  Express backend + JSON API
├── db.js                      SQLite schema + auto-seed (12 products)
├── seed.js                    Standalone seeding entry point
├── package.json
├── public/                    Front-end (HTML + CSS + vanilla JS)
│   ├── *.html                 register, login, products, product, cart, checkout, order-confirmation
│   ├── css/style.css
│   └── js/                    one script per page + common.js
├── bugs/
│   └── bug-answer-key.md      🔒 INSTRUCTOR ONLY — planted-bug solutions
├── test-automation/           Maven + Selenium 4 + TestNG skeleton (stubs)
├── TEST-REQUIREMENTS.md       QA spec — write your test cases from this
└── MANUAL-TESTING-TEMPLATE.csv  Test-case template (Google Sheets compatible)
```

---

## Part 1 — Run the application

### Prerequisites
- **Node.js 18+** (includes npm)

### Setup & start
```bash
# from the project root (Testing/)
npm install
npm start
```

The database (`freshmart.db`) is created and seeded automatically on first
start. When the server is up you'll see:

```
FreshMart QA Lab running at http://localhost:3000 — Happy Testing!
```

Open **http://localhost:3000** in your browser. (The root redirects to the
Products page.)

| Page | URL |
|------|-----|
| Products (home) | http://localhost:3000/products.html |
| Register | http://localhost:3000/register.html |
| Login | http://localhost:3000/login.html |
| Product detail | http://localhost:3000/product.html?id=1 |
| Cart | http://localhost:3000/cart.html |
| Checkout | http://localhost:3000/checkout.html |
| Order confirmation | http://localhost:3000/order-confirmation.html |

> **Re-seed / reset:** stop the server, delete `freshmart.db` (and any
> `freshmart.db-wal` / `freshmart.db-shm` files), then `npm start` again.
> You can also run `npm run seed` to (re)create the database without starting
> the server.

---

## Part 2 — Manual testing

1. Read **`TEST-REQUIREMENTS.md`** — it describes every feature and its
   acceptance criteria, written like a real QA specification. You should be
   able to derive **60–80 test cases** from it.
2. Use **`MANUAL-TESTING-TEMPLATE.csv`** to record your test cases. Import it
   into Google Sheets / Excel (it already contains 5 worked examples for the
   Login module so you can see the expected format).
3. Execute your cases against the running app, log Actual Results, mark
   Pass/Fail, and raise Bug IDs for anything that doesn't match the spec.

> Instructors: the planted defects and how to reproduce them are documented in
> `bugs/bug-answer-key.md`. Keep this away from trainees until they've done a
> first pass.

---

## Part 3 — Test automation

A Maven project lives in **`test-automation/`**. It uses:

- **Selenium 4**
- **TestNG**
- **WebDriverManager** (auto-manages browser driver binaries)

### Prerequisites
- **JDK 17+**
- **Maven 3.8+**
- A local browser (Chrome by default; Firefox/Edge supported via config)

### Compile the skeleton
```bash
cd test-automation
mvn clean compile
```
> The skeleton **compiles cleanly** even though the tests and page objects are
> not implemented yet — that's your job.

### Run the tests (once you've implemented them)
Make sure the FreshMart app is running first (`npm start`), then:
```bash
cd test-automation
mvn test
```

### Configuration
Edit `test-automation/src/test/resources/config.properties`:
```properties
baseUrl=http://localhost:3000
browser=chrome      # chrome | firefox | edge
headless=false
```
Any value can be overridden on the command line, e.g.
`mvn test -Dbrowser=firefox -Dheadless=true`.

### How the skeleton is organised
- `pages/` — **Page Object** classes. Locators are declared as `@FindBy`
  **stubs** with `TODO` placeholders; action methods are signatures with
  `// TODO: implement` bodies and JavaDoc describing intended behaviour.
- `tests/` — **Test** classes. Each `@Test` is a descriptive stub
  (`// TODO: implement this test`). Every test class has ≥ 3 positive,
  2 negative and 1 edge case. `BaseTest` owns the WebDriver lifecycle
  (`@BeforeMethod` / `@AfterMethod`).
- `utils/` — `DriverManager` (WebDriverManager setup) and `ConfigReader`
  (reads `config.properties`). These are fully implemented.

### Suggested learning path
1. Fill in the real locator values in one Page Object (start with `LoginPage`).
2. Implement its action methods and `waitForPageLoad()`.
3. Implement the `LoginTests` against it.
4. Repeat per page. Use the failing tests to confirm the planted bugs.

---

## Tech notes
- The cart is stored client-side in `localStorage` (`freshmart_cart`).
- Auth is session-based (`express-session`).
- Filtering, search and sorting on the products page happen **client-side** in
  vanilla JS, so the DOM is the single source of truth for assertions.
