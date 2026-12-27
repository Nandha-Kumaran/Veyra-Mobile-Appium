# Nivrelo Mobile Appium

[![Android tests](https://github.com/Nandha-Kumaran/Veyra-Mobile-Appium/actions/workflows/android-tests.yml/badge.svg)](https://github.com/Nandha-Kumaran/Veyra-Mobile-Appium/actions/workflows/android-tests.yml)

A showcase Android test automation framework built by **[Nivrelo](https://nivrelo.pages.dev/)**, a QA and test automation consultancy.
It tests a real shopping app end to end on an Android emulator in GitHub Actions, with no physical devices,
and publishes an Allure report on every run.

**Live report:** https://nandha-kumaran.github.io/Veyra-Mobile-Appium/

## What it demonstrates

| Area | How it's done here |
| --- | --- |
| Framework design | Page Object Model with a shared `BasePage`; tests read as user journeys and never touch locators |
| Stable locators | Resource ids and accessibility ids taken from the app's source, no brittle index-based XPath |
| Synchronisation | Explicit waits only, no `Thread.sleep` |
| Test isolation | A fresh Appium session per test with app data cleared, so tests can run in any order |
| Data | Typed test data (`User`, `Address`, `PaymentCard`, `Product`) and a TestNG data provider |
| Configuration | `local` and `ci` profiles, each overridable by `-Dkey=value` or an environment variable |
| Flakiness control | One retry on CI only, still visible in the report; animations disabled on the emulator |
| Evidence | Allure steps for every page action; screenshot and UI hierarchy attached on failure |
| CI | GitHub Actions boots a cached Android emulator, starts Appium, runs the suite and publishes the report |

## App under test

[My Demo App for Android](https://github.com/saucelabs/my-demo-app-android) by Sauce Labs, an open-source (MIT)
app published for practising mobile test automation. It is downloaded at run time from its public releases
and is not redistributed in this repository.

## Defects found

The demo app ships with deliberate bugs for testers to find. Running this suite on an emulator
surfaced two of them:

| Defect | How it shows up |
| --- | --- |
| Opening the 2nd product in the catalog crashes the app | "My Demo App keeps stopping" (a null entry in the product metadata) |
| Opening any product below the 6th crashes the app | Same crash (the metadata array only has 6 entries) |

The regression tests therefore open products from the first card, so they check the shopping flow
rather than tripping over a known crash. The failure listener prints the on-screen elements to the
build log, which is how these crashes were diagnosed straight from CI.

## Test coverage

| Suite | Test | What it checks |
| --- | --- | --- |
| Smoke | `SmokeTest.appLaunchesToCatalog` | App opens on a populated catalog with an empty cart |
| Smoke | `LoginTest.standardUserCanLogIn` | Valid login from the side menu |
| Smoke | `CartTest.addSingleProductToCart` | Badge count, cart contents and total |
| Smoke | `CheckoutTest.guestCompletesCheckout` | Cart, login at checkout, address, payment, review, order placed |
| Regression | `LoginTest.lockedOutUserIsRejected` | Locked-out account error |
| Regression | `LoginTest.requiredFieldsAreValidated` | Empty username or password (data-driven) |
| Regression | `CatalogTest.sortBy*` | Price ascending and descending, name descending |
| Regression | `CatalogTest.productDetailMatchesCatalog` | Detail page title and price |
| Regression | `CartTest.quantityIsReflectedInTotal` | Quantity multiplies into the cart total |
| Regression | `CartTest.zeroQuantityDisablesAddToCart` | Boundary at zero quantity |
| Regression | `CartTest.removeItemEmptiesCart` | Remove item and empty state |
| Regression | `CheckoutTest.shippingAddressIsRequired` | Form validation on the address step |

The regression suite includes the smoke tests.

## Project layout

```
src/main/java/com/veyra/mobile
├── config/     Config: loads the local or ci profile, with overrides
├── driver/     DriverFactory (UiAutomator2 options) and a thread-safe DriverManager
├── pages/      Page objects: Catalog, ProductDetail, Cart, Login, Checkout steps, HeaderBar, menus
├── data/       Test data records and the product catalogue
└── utils/      Small helpers such as price parsing
src/test/java/com/veyra/mobile
├── base/       BaseTest: session per test
├── listeners/  Allure failure evidence, retry analyzer
└── tests/      Smoke, Login, Catalog, Cart, Checkout
src/test/resources
├── config/     local.properties, ci.properties
└── suites/     smoke.xml, regression.xml
.github/workflows/android-tests.yml   Emulator pipeline and report publishing
scripts/                              App download and CI run helpers
```

## Run it locally

You need Java 17+, Maven 3.9+, Node.js 20+, the Android SDK with an emulator (or a device with USB debugging on).

```bash
# 1. Appium 2 or later and the Android driver
npm install -g appium
appium driver install uiautomator2

# 2. The app under test
./scripts/download-app.sh

# 3. Start an emulator, then Appium in another terminal
emulator -avd <your_avd_name>
appium

# 4. Run a suite
mvn test -Dsuite=smoke
mvn test                       # regression, the default

# 5. Open the report
mvn allure:serve
```

Point at a different device or server without editing files:

```bash
mvn test -Ddevice.udid=emulator-5556 -Dappium.url=http://127.0.0.1:4724
```

## Run it in CI

The workflow runs on every push to `main`, on pull requests, weekly, and on demand from the Actions tab,
where you can choose the smoke or regression suite. Each run:

1. Installs Java 17, Node.js, Appium and the UiAutomator2 driver
2. Downloads the latest app release
3. Boots an Android 13 (API 33) Pixel 6 emulator with hardware acceleration, reusing a cached snapshot
4. Starts Appium and runs the suite with the `ci` profile
5. Uploads the Allure report, TestNG results, failure screenshots and the Appium log as artifacts
6. Publishes the Allure report to GitHub Pages from `main`

To add more Android versions, extend `matrix.api-level` in the workflow.

## Author

Built by **Nandha Kumar**, Founder of [Nivrelo](https://nivrelo.pages.dev). The studio was called VEYRA until November 2026, so the repository and package names still use the old name.

Nivrelo is a test automation consultancy. We build [Playwright](https://nivrelo.pages.dev/playwright-testing/)
and [Appium](https://nivrelo.pages.dev/appium-mobile-testing/) test suites, move
[Selenium suites to Playwright](https://nivrelo.pages.dev/selenium-to-playwright/), set up frameworks and CI/CD, and maintain tests every month.

## Licence

MIT, see [LICENSE](LICENSE). The app under test is © Sauce Labs and licensed separately under MIT.
