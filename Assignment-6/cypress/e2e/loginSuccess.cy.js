import LoginPage from '../pages/LoginPage';
import InventoryPage from '../pages/InventoryPage';

describe('Login success and homepage', () => {
  beforeEach(() => {
    cy.loginAsValidUser();
  });

  it('redirects to the products page', () => {
    cy.location('pathname').should('eq', InventoryPage.url);
    InventoryPage.title.should('have.text', 'Products');
  });

  it('shows the main parts of the homepage', () => {
    InventoryPage.menuButton.should('be.visible');
    InventoryPage.cartLink.should('be.visible');
    InventoryPage.sortDropdown.should('be.visible');
    InventoryPage.products.should('have.length', 6);
  });

  it('returns to the login page after logout', () => {
    cy.logout();
    LoginPage.loginButton.should('be.visible');
    cy.location('pathname').should('eq', '/');
  });
});
