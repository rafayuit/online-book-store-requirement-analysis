# Assignment 6 – Cypress Automation (SauceDemo)

**Name:** Abdul Rafay  
**Student ID:** 23sp-098-cs

UI tests for [SauceDemo](https://www.saucedemo.com/) written with Cypress, using the Page Object Model and custom commands.

## Project structure

```
Assignment-6/
├── cypress/
│   ├── e2e/                    Test files
│   │   ├── loginFailure.cy.js
│   │   ├── loginSuccess.cy.js
│   │   └── products.cy.js
│   ├── fixtures/               Test data
│   │   ├── users.json
│   │   └── products.json
│   ├── pages/                  Page objects
│   │   ├── LoginPage.js
│   │   ├── InventoryPage.js
│   │   └── ProductPage.js
│   └── support/
│       ├── commands.js         Custom commands
│       └── e2e.js
├── Screenshots/                Test result
├── cypress.config.js
└── package.json
```

## How to run

```bash
cd Assignment-6
npm install
```

| Command | Use |
|---|---|
| `npm run cy:open` | Open the Cypress Test Runner (choose E2E Testing, then a browser) |
| `npm test` | Run all tests in the terminal |
| `npx cypress run --spec cypress/e2e/products.cy.js` | Run one file |

## Test coverage

| Task | File | Tests |
|---|---|---|
| Login failure | loginFailure.cy.js | Wrong password, wrong username, empty username, empty password, locked out user, opening the products page without login |
| Login success and homepage | loginSuccess.cy.js | Redirect to the products page, main homepage parts are visible, logout |
| Product navigation | products.cy.js | Names and prices in the list, product page of all 6 products, back to the list, sort by price |

There are 18 tests in total.

## Custom commands

| Command | Use |
|---|---|
| `cy.getByTest(name)` | Find an element by its `data-test` attribute |
| `cy.login(username, password)` | Open the login page and submit the form |
| `cy.loginAsValidUser()` | Log in with the valid user from the fixture |
| `cy.openProduct(name)` | Open a product page from the list |
| `cy.logout()` | Log out from the side menu |

## Result

All 18 tests passed on 23-Dec-2026.

![Cypress test results](Screenshots/Cypress_Test_Results.png)

## Notes

- The usernames and password in `users.json` are the public demo ones shown on the SauceDemo login page.
- SauceDemo is a live site. If its design or products change, update the files in `pages/` and `fixtures/`.
