import LoginPage from '../pages/LoginPage';
import InventoryPage from '../pages/InventoryPage';

describe('Login failure', () => {
  let users;

  beforeEach(() => {
    cy.fixture('users').then((data) => {
      users = data;
    });
  });

  // Every failed login must show the message and stay on the login page
  function checkError(message) {
    LoginPage.errorMessage.should('be.visible').and('contain.text', message);
    cy.location('pathname').should('eq', '/');
  }

  it('shows an error for a wrong password', () => {
    cy.login(users.wrongPassword.username, users.wrongPassword.password);
    checkError('Username and password do not match any user in this service');
  });

  it('shows an error for a wrong username', () => {
    cy.login(users.wrongUsername.username, users.wrongUsername.password);
    checkError('Username and password do not match any user in this service');
  });

  it('shows an error when the username is empty', () => {
    cy.login('', users.wrongPassword.password);
    checkError('Username is required');
  });

  it('shows an error when the password is empty', () => {
    cy.login(users.valid.username, '');
    checkError('Password is required');
  });

  it('shows an error for a locked out user', () => {
    cy.login(users.lockedOut.username, users.lockedOut.password);
    checkError('Sorry, this user has been locked out.');
  });

  it('does not open the products page without login', () => {
    // SauceDemo answers direct links with status 404 but still loads the app
    cy.visit(InventoryPage.url, { failOnStatusCode: false });
    checkError("You can only access '/inventory.html' when you are logged in.");
  });
});
