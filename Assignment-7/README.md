# Assignment 7 – Selenium Automation (SauceDemo)

**Name:** Abdul Rafay  
**Student ID:** 23sp-098-cs

UI tests for [SauceDemo](https://www.saucedemo.com/) written in Java with Selenium WebDriver and TestNG, using the Page Object Model and reusable commands.

## Project structure

```
Assignment-7/
├── src/main/java/com/saucedemo/
│   ├── driver/DriverFactory.java       Starts and stops the browser
│   ├── pages/                          Page objects (locators and actions)
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   ├── InventoryPage.java
│   │   └── ProductPage.java
│   └── utils/
│       ├── ConfigReader.java           Reads config.properties
│       └── ElementActions.java         Reusable commands
├── src/main/resources/config.properties
├── src/test/java/com/saucedemo/
│   ├── base/BaseTest.java              Opens and closes the browser for each test
│   ├── data/TestData.java              Users and products
│   ├── listeners/ScreenshotListener.java   Screenshot when a test fails
│   └── tests/
│       ├── LoginFailureTest.java
│       ├── LoginSuccessTest.java
│       └── ProductTest.java
├── Certificate/                        Course certificate
├── Screenshots/                        Test result
├── Test-Report/index.html              TestNG report
├── pom.xml
└── testng.xml
```

## How to run

You need JDK 17 or newer, Maven, and Chrome. Selenium Manager gets the matching browser driver by itself.

```bash
cd Assignment-7
mvn test
```

| Command | Use |
|---|---|
| `mvn test` | Run all tests in Chrome |
| `mvn test -Dheadless=true` | Run without opening browser windows |
| `mvn test -Dbrowser=edge` | Run in another browser (`chrome`, `edge` or `firefox`) |

In IntelliJ IDEA, Eclipse or NetBeans, open the folder as a Maven project and run the `test` goal.

After a run, the report is in `target/surefire-reports/emailable-report.html` and screenshots of failed tests are in `target/screenshots/`.

## Test coverage

| Task | File | Tests |
|---|---|---|
| Login failure | LoginFailureTest | Wrong password, wrong username, empty username, empty password, locked out user, opening the products page without login |
| Login success and homepage | LoginSuccessTest | Redirect to the homepage and logged in user, main homepage elements, navigation menu links, logout |
| Product navigation | ProductTest | Names and prices in the list, details of all 6 products (name, price, description, image, availability), add to cart, back to the list, sort by price |

There are 20 tests in total.

## Reusable commands (ElementActions)

| Method | Use |
|---|---|
| `click(locator)` | Wait until the element can be clicked, then click it |
| `type(locator, text)` | Clear a field and enter text |
| `selectByText(dropdown, option)` | Choose an option in a dropdown |
| `getText(locator)` / `getTexts(locator)` | Read the text of one or all matching elements |
| `waitForVisible`, `waitForAllVisible`, `waitForClickable`, `waitForUrlContains` | Explicit waits |
| `isDisplayed(locator)` | Check if an element is on the page now |
| `isImageLoaded(locator)` | Check that an image file has really loaded |

## Result

All 20 tests passed on 27-Dec-2026 in Chrome 159 and Edge 159. Full report: [Test-Report/index.html](Test-Report/index.html)

![TestNG test results](Screenshots/TestNG_Test_Results.png)

## Certificate

10Pearls University course **Automation With Selenium Web Driver and TestNg**, completed on 27 December 2026 (Certificate No. NK54709-KXN4AAH6).

![Automation With Selenium Web Driver and TestNg certificate](Certificate/Selenium_TestNG_Certificate_Abdul_Rafay.png)

## Notes

- The usernames and password in `TestData.java` are the public demo ones shown on the SauceDemo login page.
- SauceDemo does not show a profile name, so the test checks the user name in the session cookie.
- SauceDemo has no stock label, so a product counts as available when its "Add to cart" button is active.
- Each test has its own browser, so `testng.xml` runs them in parallel. For a slower computer, lower the two thread counts there.
- SauceDemo is a live site. If its design or products change, update the files in `pages/` and `data/`.
- Firefox is supported in the code but was not tested.
