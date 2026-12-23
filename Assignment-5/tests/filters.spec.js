const { test, expect } = require('@playwright/test');
const { SearchResultsPage } = require('../pages/SearchResultsPage');
const { searchKeyword, minPrice, maxPrice } = require('../utils/testData');

test.describe('Search result filters', () => {
  let results;
  let titlesBefore;

  test.beforeEach(async ({ page }) => {
    results = new SearchResultsPage(page);
    await results.open(searchKeyword);
    titlesBefore = await results.getProductTitles();
  });

  test('Brand filter updates the results', async () => {
    const brand = await results.applyFirstBrand();

    await expect(results.selectedBrands).toHaveCount(1);
    await expect(results.brandFilter.getByRole('checkbox', { name: brand, exact: true })).toBeChecked();
    await expect(results.brandTag(brand)).toBeVisible();
    await expect.poll(() => results.getProductTitles()).not.toEqual(titlesBefore);
    expect(await results.getProductCount()).toBeGreaterThan(0);
  });

  test('Price filter shows only products from 500 to 5000', async ({ page }) => {
    await results.applyPriceRange(minPrice, maxPrice);

    await expect(page).toHaveURL(new RegExp(`price=${minPrice}-${maxPrice}`));
    await expect.poll(() => results.getProductTitles()).not.toEqual(titlesBefore);

    const prices = await results.getPrices();
    expect(prices.length).toBeGreaterThan(0);
    for (const price of prices) {
      expect(price).toBeGreaterThanOrEqual(minPrice);
      expect(price).toBeLessThanOrEqual(maxPrice);
    }
  });
});
