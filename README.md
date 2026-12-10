# SauceDemo-Selenium-Automation

Selenium WebDriver + TestNG automation for [Sauce Demo](https://www.saucedemo.com/), written in Java with the Page Object Model.

This is a **learning project**. I automated 10 test cases from my own manual testing project, keeping my manual test case IDs. I typed and ran every test myself, with step-by-step guidance from an AI assistant for explanations.

**Manual project (test plan, 45 test cases, execution report, Jira bugs):** [SauceDemo-Manual-Testing](https://github.com/Richu-1234/SauceDemo-Manual-Testing)

---

## Tech stack

| Tool | Version |
|---|---|
| Java | 25 |
| Selenium WebDriver | 4.27.0 |
| TestNG | 7.10.2 |
| Maven (with Surefire plugin) | 3.2.5 |
| Browser | Google Chrome |
| IDE | IntelliJ IDEA |

---

## Project structure

```
src/test/java
├── base          BaseTest (opens and closes Chrome, turns off the password popup)
├── pages         Page Objects: LoginPage, ProductsPage, CartPage,
│                 CheckoutPage, OverviewPage, CompletePage
├── tests         Tests mapped to my manual test cases
└── practice      My learning code, kept separate from the framework
    ├── pom       Earlier Page Object Model tests
    ├── scripts   Small Selenium scripts (locators, waits, dropdown, alerts,
    │             frames, windows, Actions, screenshots)
    └── testng    TestNG practice (assertions, DataProvider, groups, soft assert)

testng_automation.xml   Suite that runs the 12 tests in tests
pom.xml                 Dependencies and the Surefire plugin
```

---

## Manual test cases automated

12 TestNG tests cover 10 manual test cases. The test method name starts with the manual ID.

| Manual ID | What it checks | Automated test |
|---|---|---|
| TC_LOGIN_001 | Valid login opens the Products page | `TC_LOGIN_001_validLogin` |
| TC_LOGIN_002 | Invalid password shows the error message | `TC_LOGIN_002_invalidPassword` |
| TC_LOGIN_004 | Empty username and password shows an error | `TC_LOGIN_004_emptyUsernameAndPassword` |
| TC_LOGIN_007 | Locked-out user is blocked | `TC_LOGIN_007_lockedOutUser` |
| TC_PROD_001 | Six products are displayed | `TC_PROD_001_productsAreDisplayed` |
| TC_SORT_003 | Sort price low to high works | `TC_SORT_003_sortPriceLowToHigh` |
| TC_CART_001 | Add to cart changes the button to Remove and the badge shows 1 | `TC_CART_001_addProductToCart` |
| TC_CART_004 | Cart shows the added products (names, quantity, price) | `TC_CART_004_productsDisplayedInCart`, `TC_CART_004_quantityInCart`, `TC_CART_004_priceInCart` |
| TC_CHKINFO_003 | Checkout with all fields blank shows an error | `TC_CHKINFO_003_allFieldsBlank` |
| TC_CONFIRM_002 | Order confirmation message is shown | `TC_CONFIRM_002_orderConfirmationMessage` |

The expected results come from my manual test case document.

---

## How to run

**Requirements:** Java 25, Maven, Google Chrome, and an internet connection (Selenium Manager downloads the matching driver).

**From IntelliJ IDEA**
1. Open the project.
2. Right-click `testng_automation.xml` and choose **Run**.

**With Maven**
- Run the `test` phase. The Surefire plugin in `pom.xml` runs `testng_automation.xml`.
- Reports are created in `target/surefire-reports` (for example `emailable-report.html`).

Last run: **12 tests, 12 passed**.

---

## What I learned and practised

- Locators (id, CSS selector, XPath), explicit and implicit waits
- Page Object Model, page navigation methods that return the next page
- TestNG: `@Test`, assertions, `@BeforeMethod`/`@AfterMethod`, DataProvider, groups, `testng.xml`, soft assert
- Handling dropdowns, alerts, iframes, windows and the Actions class (on practice sites, in `practice`)
- Debugging flaky tests, including a Chrome password popup that blocked clicks

---

## Scope

A small project on purpose: 10 of my 45 manual cases are automated, and the test data is kept inside the code. Next, I plan to add automated checks for my three known defects (SDQ-1, SDQ-2, SDQ-3).