# FreshMart — Test Requirements Specification

**Document type:** QA functional specification
**Application:** FreshMart QA Practice Lab
**Base URL:** http://localhost:3000
**Audience:** QA trainees authoring manual and automated test cases

This document describes the **intended behaviour** and **acceptance criteria**
for every feature of FreshMart. Use it to derive your test cases (you should be
able to write 60–80). It describes how the application is *supposed* to work —
it is your job to verify whether the implementation actually meets these
criteria.

> Conventions: **AC** = Acceptance Criterion. Each feature lists what to test
> plus the criteria a passing build must satisfy.

---

## 1. Global / Navigation Bar

The navigation bar appears on every page.

**Elements:** Logo ("FreshMart"), Products link, Cart link with an item-count
badge, and a Login link (or Logout when authenticated).

**Features to test**
- Navbar renders on every page.
- Logo and Products link navigate to the product listing.
- Cart link navigates to the cart page.
- The cart badge reflects the **total quantity** of items currently in the cart.
- Login link is shown when logged out; Logout (with the user's name) is shown
  when logged in.

**Acceptance criteria**
- **AC-1.1** The navbar is visible and consistent across all pages.
- **AC-1.2** Clicking the logo or "Products" loads the product listing.
- **AC-1.3** Clicking "Cart" loads the cart page.
- **AC-1.4** The cart badge shows `0` when the cart is empty.
- **AC-1.5** The badge updates immediately whenever items are added, changed in
  quantity, or removed — including dropping back to `0` when the last item is
  removed, **without requiring a page reload**.
- **AC-1.6** When not authenticated, a "Login" link is shown.
- **AC-1.7** After login, a "Logout" control is shown; clicking it ends the
  session and returns the user to the login page.

---

## 2. Registration Page (`/register.html`)

**Fields:** Full Name, Email, Password, Confirm Password, Register button.

**Features to test**
- All fields are required.
- Email must be in a valid format.
- Password must meet a minimum length requirement.
- Confirm Password must match Password.
- Successful registration confirms and routes the user to login.
- Duplicate email is rejected.

**Acceptance criteria**
- **AC-2.1** Submitting with any empty field shows a "all fields are required"
  style error and does not create an account.
- **AC-2.2** An invalid email (e.g. `test`, `test@`, `test@x`) is rejected with
  a format error.
- **AC-2.3** A valid email (e.g. `jane@example.com`) is accepted.
- **AC-2.4** The password must contain **at least 8 characters**; shorter
  passwords are rejected with a clear message.
- **AC-2.5** If Password and Confirm Password differ, registration is rejected
  with a "passwords must match" error.
- **AC-2.6** When Password and Confirm Password match and all rules pass,
  registration succeeds and the user is informed / routed to login.
- **AC-2.7** Registering with an email that already exists is rejected.

**Suggested cases:** valid registration; each field individually blank; invalid
email variants; password of 1 / 7 / 8 characters (boundary); mismatched
confirm password; duplicate email.

---

## 3. Login Page (`/login.html`)

**Fields:** Email, Password, Login button.

**Features to test**
- Both fields required.
- Valid credentials authenticate and start a session.
- Invalid credentials are rejected.
- Session state is reflected in the navbar.

**Acceptance criteria**
- **AC-3.1** Submitting with an empty email and/or password shows a validation
  error and does not log in.
- **AC-3.2** Correct email + password logs the user in and routes them to the
  products page.
- **AC-3.3** A wrong password for an existing user is rejected with an
  "invalid email or password" message.
- **AC-3.4** An unregistered email is rejected with the same generic message.
- **AC-3.5** After a successful login the navbar shows the Logout state.
- **AC-3.6** Logging out ends the session (navbar returns to "Login").

**Suggested cases:** valid login; empty fields; wrong password; unknown email;
navbar state after login; logout flow.

---

## 4. Product Listing Page (`/products.html`)

**Contents:** 12 products, each with name, price, category, image placeholder
and stock count. Controls: search box + button, category filter dropdown, and a
sort dropdown.

**Features to test**
- All 12 products display by default.
- **Search by name** filters the visible products.
- **Filter by category** (Fruits, Vegetables, Dairy, Bakery) narrows the list.
- **Sort by price** — Low→High and High→Low.
- Combinations of filter + search + sort.
- Clicking a product opens its detail page.

**Acceptance criteria**
- **AC-4.1** On load, all 12 products are displayed.
- **AC-4.2** Searching for a product name returns the matching product(s).
- **AC-4.3** Search is **case-insensitive** — e.g. `apple`, `APPLE` and
  `Apple` all return the "Apple" product.
- **AC-4.4** Searching a term with no match shows a "no products found" message.
- **AC-4.5** Selecting a category shows only products in that category;
  selecting "All Categories" restores the full list.
- **AC-4.6** "Price: Low to High" orders products by **ascending numeric
  price** (e.g. $0.59 before $1.20 before $10.00).
- **AC-4.7** "Price: High to Low" orders products by descending numeric price.
- **AC-4.8** Each product card links to the correct product detail page.

**Suggested cases:** default count; search exact/partial/different casing/no
match; each category filter; both sort directions (assert numeric order,
include values that would expose alphabetical sorting such as $9.xx vs $10.xx);
filter + sort combined.

---

## 5. Product Detail Page (`/product.html?id=:id`)

**Contents:** product name, category, price, description, stock count, an
availability label, a quantity selector and an Add to Cart button.

**Features to test**
- Correct product data is shown for the given id.
- Availability label reflects stock.
- Quantity selector controls how many units are added.
- Add to Cart adds the product and updates the cart badge.

**Acceptance criteria**
- **AC-5.1** The page shows the correct name, price, category and stock for the
  requested id.
- **AC-5.2** When stock is greater than 0, the page shows **In Stock**.
- **AC-5.3** When stock is **0**, the page shows **Out of Stock**.
- **AC-5.4** The quantity selector defaults to 1 and only accepts positive
  whole numbers.
- **AC-5.5** Add to Cart adds the chosen quantity of the product to the cart.
- **AC-5.6** Adding a product that is **already in the cart** increases that
  item's quantity rather than creating a duplicate line — including when the
  button is clicked rapidly/twice.
- **AC-5.7** The navbar cart badge increases to reflect the added quantity.

**Suggested cases:** load several product ids; an in-stock product; the two
zero-stock products (Lemons id=3, Greek Yogurt id=9); default quantity; add with
quantity > 1; add the same product twice (single and rapid double-click).

---

## 6. Cart Page (`/cart.html`)

**Contents:** a row per item (name, unit price, editable quantity, line
subtotal, Remove button), a grand Total, and a Proceed to Checkout button.
Empty state shows an "empty cart" message.

**Features to test**
- Items added appear with correct details.
- Inline quantity editing.
- Line subtotal and grand total calculations.
- Remove item.
- Empty-cart behaviour.
- Proceed to checkout.

**Acceptance criteria**
- **AC-6.1** Each added product appears with the correct name and unit price.
- **AC-6.2** The line subtotal equals unit price × quantity.
- **AC-6.3** The grand Total equals the sum of all line subtotals.
- **AC-6.4** Editing a line's quantity updates **both** that line's subtotal
  **and** the grand Total immediately, without a page reload.
- **AC-6.5** Quantity only accepts positive whole numbers; `0`, negative
  numbers and non-numeric input are rejected.
- **AC-6.6** Remove deletes the line; the Total and cart badge update
  accordingly.
- **AC-6.7** Removing the last item shows the empty-cart message and resets the
  Total and badge to zero.
- **AC-6.8** Proceed to Checkout navigates to the checkout page (and should not
  be possible to complete an order with an empty cart).

**Suggested cases:** single/multiple items; verify subtotal & total math;
increase/decrease quantity and re-check total; enter quantity 0 / -1 /
non-numeric (boundary); remove one of several; remove all; checkout button.

---

## 7. Checkout Page (`/checkout.html`)

**Fields:** Shipping (Name, Address, City, Postal Code); Payment (Card Number,
Expiry MM/YY, CVV); Place Order button.

**Features to test**
- All fields required.
- Field format validation (postal code, card number, expiry, CVV).
- Successful order placement.
- Empty-cart guard.

**Acceptance criteria**
- **AC-7.1** Submitting with any shipping field empty is rejected with a clear
  message.
- **AC-7.2** Submitting with any payment field empty is rejected.
- **AC-7.3** The Postal Code accepts only a valid postal-code format (digits);
  letters/symbols are rejected.
- **AC-7.4** Expiry is validated against the MM/YY format.
- **AC-7.5** With a valid cart and valid details, Place Order creates the order
  and routes the user to the order confirmation page.
- **AC-7.6** Placing an order empties the cart.

**Suggested cases:** valid checkout; each shipping field blank; each payment
field blank; postal code with letters/symbols (boundary); malformed expiry;
checkout with empty cart.

---

## 8. Order Confirmation Page (`/order-confirmation.html`)

**Contents:** confirmation heading, order ID, the list of items ordered, and
the total paid.

**Acceptance criteria**
- **AC-8.1** A unique order ID is displayed.
- **AC-8.2** Every item from the order is listed with its quantity and subtotal.
- **AC-8.3** The total paid matches the cart total at checkout.
- **AC-8.4** Navigating here directly without a recent order shows a sensible
  "no recent order" state.

**Suggested cases:** confirm order ID present; items match the cart; total
matches; direct navigation with no order.

---

## 9. Cross-cutting / End-to-end

- **AC-9.1** A full happy-path journey works end to end: register → login →
  browse/filter/search → open product → add to cart → review cart → checkout →
  confirmation.
- **AC-9.2** The cart badge stays accurate throughout the journey.
- **AC-9.3** Prices are displayed consistently with two decimal places.

---

### Test-case coverage checklist
| Module | Min suggested cases |
|--------|--------------------|
| Navigation | 6 |
| Registration | 10 |
| Login | 8 |
| Product Listing | 14 |
| Product Detail | 10 |
| Cart | 12 |
| Checkout | 10 |
| Order Confirmation | 5 |
| End-to-end | 3 |
| **Total** | **~78** |
