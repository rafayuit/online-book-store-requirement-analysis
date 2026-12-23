const { defineConfig } = require('cypress');

module.exports = defineConfig({
  e2e: {
    baseUrl: 'https://www.saucedemo.com',
    viewportWidth: 1366,
    viewportHeight: 768,
    defaultCommandTimeout: 8000,
    // SauceDemo is a live site, so a failed test gets one more try in "cypress run"
    retries: { runMode: 1, openMode: 0 },
    video: false,
  },
});
