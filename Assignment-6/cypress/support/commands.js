import LoginPage from '../pages/LoginPage';
import InventoryPage from '../pages/InventoryPage';

// Find an element by its data-test attribute
Cypress.Commands.add('getByTest', (name) => cy.get(`[data-test="${name}"]`));

// Open the login page and submit the form
Cypress.Commands.add('login', (username, password) => {
  LoginPage.open();
  LoginPage.submit(username, password);
});

// Log in with the valid user from fixtures/users.json
Cypress.Commands.add('loginAsValidUser', () => {
  cy.fixture('users').then(({ valid }) => {
    cy.login(valid.username, valid.password);
  });
  cy.url().should('include', InventoryPage.url);
});

// Open a product page from the product list
Cypress.Commands.add('openProduct', (name) => {
  InventoryPage.productLink(name).click();
  cy.url().should('include', '/inventory-item.html');
});

// Log out from the side menu
Cypress.Commands.add('logout', () => {
  cy.get('#react-burger-menu-btn').click();
  cy.getByTest('logout-sidebar-link').should('be.visible').click();
});
