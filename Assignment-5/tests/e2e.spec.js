const { test, expect } = require('@playwright/test');
const { HomePage } = require('../pages/HomePage');
const { SearchResultsPage } = require('../pages/SearchResultsPage');
const { ProductPage } = require('../pages/ProductPage');
const { searchKeyword, minPrice, maxPrice } = require('../utils/testData');

test('Search, filter and open a product', async ({ page }) => {
  const home = new HomePage(page);
  const results = new SearchResultsPage(page);
  const product = new ProductPage(page);

  await test.step('Search from the homepage', async () => {
    await home.open();
    await home.searchFor(searchKeyword);
    await results.waitForProducts();
  });

  await test.step('Apply brand filter', async () => {
    const before = await results.getProductTitles();
    const brand = await results.applyFirstBrand();
    await expect(results.selectedBrands).toHaveCount(1);
    await expect(results.brandTag(brand)).toBeVisible();
    await expect.poll(() => results.getProductTitles()).not.toEqual(before);
  });

  await test.step('Apply price filter', async () => {
    await results.applyPriceRange(minPrice, maxPrice);
    await expect(page).toHaveURL(new RegExp(`price=${minPrice}-${maxPrice}`));
    await expect(results.selectedBrands).toHaveCount(1);
    await expect
      .poll(async () => (await results.getPrices()).every((p) => p >= minPrice && p <= maxPrice))
      .toBe(true);
    expect(await results.getProductCount()).toBeGreaterThan(0);
  });

  await test.step('Open a product and check delivery', async () => {
    const title = await results.openProduct();
    await expect(product.title).toHaveText(title);
    if (await product.hasFreeShipping()) {
      await expect(product.freeShippingLabel).toBeVisible();
    }
  });
});
