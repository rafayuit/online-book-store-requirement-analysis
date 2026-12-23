const { parsePrice } = require('../utils/helpers');

class SearchResultsPage {
  constructor(page) {
    this.page = page;
    this.searchBox = page.getByPlaceholder('Search in Daraz');
    this.productCards = page.locator('[data-qa-locator="product-item"]');
    this.resultSummary = page.getByText(/items? found for|showing results for/i).first().locator('..');

    this.brandFilter = this.filterSection('Brand');
    this.selectedBrands = this.brandFilter.getByRole('checkbox', { checked: true });

    this.priceFilter = this.filterSection('Price');
    this.minPriceInput = this.priceFilter.getByPlaceholder('Min');
    this.maxPriceInput = this.priceFilter.getByPlaceholder('Max');
    this.applyPriceButton = this.priceFilter.getByRole('button');
  }

  // Class names on Daraz are generated, so sections are found by their heading
  filterSection(heading) {
    return this.page
      .locator('[data-spm="funnel_filter"] > div')
      .filter({ has: this.page.getByText(heading, { exact: true }) });
  }

  async open(keyword) {
    await this.page.goto(`/catalog/?q=${encodeURIComponent(keyword)}`, { waitUntil: 'domcontentloaded' });
    await this.waitForProducts();
  }

  async waitForProducts() {
    await this.productCards.first().waitFor();
  }

  async getProductCount() {
    await this.waitForProducts();
    return this.productCards.count();
  }

  async getProductTitles() {
    return this.productCards.locator('a[title]').allInnerTexts();
  }

  // Tag shown under "Filtered By"
  brandTag(name) {
    return this.page.getByText(`Brand: ${name}`);
  }

  // Brands change with stock, so the first one in the list is used
  async applyFirstBrand() {
    const brand = this.brandFilter.locator('label').first();
    const name = (await brand.innerText()).trim();
    await brand.click();
    return name;
  }

  async applyPriceRange(min, max) {
    await this.minPriceInput.fill(String(min));
    await this.maxPriceInput.fill(String(max));
    await this.applyPriceButton.click();
  }

  async getPrices() {
    const cards = await this.productCards.allInnerTexts();
    return cards.map(parsePrice);
  }

  async openProduct(index = 0) {
    const card = this.productCards.nth(index);
    const title = await card.locator('a[title]').getAttribute('title');
    // Badges can cover the title, so the image link is clicked
    await card.getByRole('link').first().click();
    return title.trim();
  }
}

module.exports = { SearchResultsPage };
