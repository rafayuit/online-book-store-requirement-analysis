const { test, expect } = require('@playwright/test');
const { SearchResultsPage } = require('../pages/SearchResultsPage');
const { ProductPage } = require('../pages/ProductPage');
const { searchKeyword } = require('../utils/testData');

test.describe('Product details page', () => {
  let product;
  let cardTitle;

  test.beforeEach(async ({ page }) => {
    const results = new SearchResultsPage(page);
    product = new ProductPage(page);
    await results.open(searchKeyword);
    cardTitle = await results.openProduct();
  });

  test('Opens from the search results', async ({ page }) => {
    await expect(page).toHaveURL(/\/products\//);
    await expect(product.title).toHaveText(cardTitle);
    await expect(product.price).toContainText('Rs.');
    await expect(product.addToCartButton).toBeVisible();
  });

  test('Free shipping label is visible if available', async () => {
    const isFree = await product.hasFreeShipping();
    await expect(product.deliverySection).toBeVisible();

    if (isFree) {
      await expect(product.freeShippingLabel).toBeVisible();
    } else {
      // Not a free shipping product: a delivery fee must be shown instead
      expect(await product.getStandardDeliveryFee()).toMatch(/^Rs\.\s*[\d,]+/);
    }
    const note = isFree ? 'Free shipping is available' : `Not available, fee is ${await product.getStandardDeliveryFee()}`;
    test.info().annotations.push({ type: 'Free shipping', description: note });
    console.log(note);
  });
});
