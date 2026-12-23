class ProductPage {
  get name() {
    return cy.getByTest('inventory-item-name');
  }

  get price() {
    return cy.getByTest('inventory-item-price');
  }

  get description() {
    return cy.getByTest('inventory-item-desc');
  }

  get image() {
    return cy.get('.inventory_details_img');
  }

  get addToCartButton() {
    return cy.contains('button', 'Add to cart');
  }

  goBack() {
    cy.getByTest('back-to-products').click();
  }
}

export default new ProductPage();
