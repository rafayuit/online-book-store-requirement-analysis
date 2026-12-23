class HomePage {
  constructor(page) {
    this.page = page;
    this.logo = page.getByAltText(/Daraz\.PK Logo/i).first();
    this.searchBox = page.getByPlaceholder('Search in Daraz');
  }

  async open() {
    await this.page.goto('/', { waitUntil: 'domcontentloaded' });
  }

  async searchFor(keyword) {
    await this.searchBox.fill(keyword);
    await this.searchBox.press('Enter');
  }
}

module.exports = { HomePage };
