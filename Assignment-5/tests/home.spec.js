const { test, expect } = require('@playwright/test');
const { HomePage } = require('../pages/HomePage');

test('Daraz homepage loads successfully', async ({ page }) => {
  const home = new HomePage(page);
  await home.open();

  await expect(page).toHaveURL(/daraz\.pk/);
  await expect(page).toHaveTitle(/Daraz/i);
  await expect(home.logo).toBeVisible();
  await expect(home.searchBox).toBeVisible();
});
