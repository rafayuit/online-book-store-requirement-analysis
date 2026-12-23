const { test, expect } = require('@playwright/test');
const { HomePage } = require('../pages/HomePage');
const { SearchResultsPage } = require('../pages/SearchResultsPage');
const { searchKeyword } = require('../utils/testData');

test('Searching for electronics shows the results page', async ({ page }) => {
  const home = new HomePage(page);
  const results = new SearchResultsPage(page);

  await home.open();
  await home.searchFor(searchKeyword);

  await expect(page).toHaveURL(new RegExp(`catalog/.*q=${searchKeyword}`));
  await expect(results.searchBox).toHaveValue(searchKeyword);
  await expect(results.resultSummary).toContainText(searchKeyword);
});

test('Number of products on the results page is greater than zero', async ({ page }) => {
  const results = new SearchResultsPage(page);
  await results.open(searchKeyword);

  const count = await results.getProductCount();
  console.log(`Products displayed: ${count}`);
  expect(count).toBeGreaterThan(0);
});
