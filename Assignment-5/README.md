# Assignment 5 – Playwright Automation (Daraz.pk)

**Name:** Abdul Rafay  
**Student ID:** 23sp-098-cs

UI tests for [Daraz.pk](https://www.daraz.pk/) written in JavaScript with Playwright, using the Page Object Model.

## Project structure

```
Assignment-5/
├── pages/                  Page objects (locators and actions)
│   ├── HomePage.js
│   ├── SearchResultsPage.js
│   └── ProductPage.js
├── tests/                  Test files
│   ├── home.spec.js
│   ├── search.spec.js
│   ├── filters.spec.js
│   ├── product.spec.js
│   └── e2e.spec.js
├── utils/                  Test data and price helper
├── Test-Report/            HTML report of the last run
├── playwright.config.js
└── package.json
```

## How to run

Node.js 18 or newer is needed.

```bash
cd Assignment-5
npm install
npx playwright install chromium
npm test
```

| Command | Use |
|---|---|
| `npm test` | Run all tests (headless) |
| `npm run test:headed` | Run with the browser visible |
| `npm run test:ui` | Open Playwright UI mode |
| `npm run report` | Open the HTML report |
| `npx playwright test tests/filters.spec.js` | Run one file |

The search keyword and price range are in `utils/testData.js`.

## Test coverage

| Task | Test file | What is checked |
|---|---|---|
| Open homepage | home.spec.js | URL, title, logo and search box |
| Search "electronics" | search.spec.js | Results URL, search box value, results heading |
| Brand filter | filters.spec.js | Brand is ticked, "Brand" tag is shown, product list changes |
| Price filter 500–5000 | filters.spec.js | URL has the range, every displayed price is within it |
| Product count | search.spec.js | Number of product cards is greater than 0 |
| Product details page | product.spec.js | URL, same title as the card, price, Add to Cart button |
| Free shipping | product.spec.js | Label is visible if available, otherwise a delivery fee is shown |
| Full flow | e2e.spec.js | Search, brand filter, price filter, open product |

## Result

8 tests passed on Chromium on 23-Dec-2026. Download the repo and open [Test-Report/index.html](Test-Report/index.html) in a browser to see the report.

## Notes

- **Free shipping:** the product opened in this run was not free (the delivery fee was shown), so the "label is visible" check did not run on a real free shipping product. Some products listed under Daraz's own "Free Delivery" filter also showed a paid fee.
- The brand filter uses the first brand in the list, because brands change with stock.
- Daraz is a live site. If its design changes, the locators in `pages/` may need an update.
