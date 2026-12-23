import InventoryPage from '../pages/InventoryPage';
import ProductPage from '../pages/ProductPage';
import products from '../fixtures/products.json';

describe('Product navigation', () => {
  beforeEach(() => {
    cy.loginAsValidUser();
  });

  it('lists every product with the correct price', () => {
    InventoryPage.products.should('have.length', products.length);
    products.forEach(({ name, price }) => {
      InventoryPage.productCard(name).should('be.visible').and('contain.text', price);
    });
  });

  products.forEach(({ name, price }) => {
    it(`opens the product page of ${name}`, () => {
      cy.openProduct(name);

      ProductPage.name.should('have.text', name);
      ProductPage.price.should('have.text', price);
      ProductPage.description.should('not.be.empty');
      ProductPage.image.should('be.visible');
      ProductPage.addToCartButton.should('be.visible');
    });
  });

  it('goes back to the product list', () => {
    cy.openProduct(products[0].name);
    ProductPage.goBack();

    cy.location('pathname').should('eq', InventoryPage.url);
    InventoryPage.products.should('have.length', products.length);
  });

  it('sorts products by price from low to high', () => {
    InventoryPage.sortDropdown.select('Price (low to high)');
    InventoryPage.productNames.first().should('have.text', 'Sauce Labs Onesie');
    InventoryPage.productNames.last().should('have.text', 'Sauce Labs Fleece Jacket');
  });
});
