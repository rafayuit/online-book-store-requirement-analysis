class InventoryPage {
  url = '/inventory.html';

  get title() {
    return cy.getByTest('title');
  }

  get products() {
    return cy.getByTest('inventory-item');
  }

  get productNames() {
    return cy.getByTest('inventory-item-name');
  }

  get sortDropdown() {
    return cy.getByTest('product-sort-container');
  }

  get cartLink() {
    return cy.getByTest('shopping-cart-link');
  }

  get menuButton() {
    return cy.get('#react-burger-menu-btn');
  }

  // The whole card (name, price, button) of one product
  productCard(name) {
    return cy.contains('[data-test="inventory-item"]', name);
  }

  productLink(name) {
    return cy.contains('[data-test="inventory-item-name"]', name);
  }
}

export default new InventoryPage();
