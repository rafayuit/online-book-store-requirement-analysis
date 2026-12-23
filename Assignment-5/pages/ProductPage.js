class ProductPage {
  constructor(page) {
    this.page = page;
    this.title = page.locator('#module_product_title_1 h1');
    this.price = page.locator('#module_product_price_1');
    this.addToCartButton = page.getByRole('button', { name: 'Add to Cart' });

    this.deliverySection = page.locator('#module_seller_delivery');
    this.deliveryFees = this.deliverySection.locator('.delivery-option-item__shipping-fee');
    // Looks only at delivery and promotion areas, so words like "Handsfree"
    // in a product title are not counted
    this.freeShippingLabel = page
      .locator('#module_seller_delivery, #module_promotion_tags')
      .getByText(/^\s*free\s*$|\bfree\s+(shipping|delivery)\b/i)
      .first();
  }

  async waitForDeliveryOptions() {
    // This block loads after the rest of the page
    await this.deliveryFees.first().waitFor();
  }

  async hasFreeShipping() {
    await this.waitForDeliveryOptions();
    return (await this.freeShippingLabel.count()) > 0;
  }

  async getStandardDeliveryFee() {
    return (await this.deliveryFees.first().innerText()).trim();
  }
}

module.exports = { ProductPage };
