# Selenium Automation Framework (Java + TestNG + POM + Allure + Jenkins)

Demo site: https://the-internet.herokuapp.com/login

## Folder Structure

```
selenium-framework/
├── pom.xml                         # Dependencies + Surefire + Allure
├── testng.xml                      # Kaunse tests chalenge
├── Jenkinsfile                     # CI/CD pipeline
└── src/
    ├── main/java/com/framework/
    │   ├── base/BasePage.java      # Common actions (click, type, wait)
    │   ├── pages/                  # POM: LoginPage, SecureAreaPage
    │   └── utils/                  # ConfigReader, DriverFactory
    └── test/
        ├── java/com/framework/
        │   ├── base/BaseTest.java  # Setup/teardown + failure screenshot
        │   └── tests/LoginTest.java
        └── resources/config.properties
```

## Requirements
- Java 21 (Eclipse Temurin JDK 21 LTS) — `java -version` se check karo
- Maven 3.8+
- Chrome / Firefox / Edge (driver Selenium Manager khud download karega)

## Local par chalana

```bash
mvn clean test                                   # config.properties ki settings se
mvn clean test -Dbrowser=firefox -Dheadless=true # override
mvn allure:serve                                 # Allure report browser me khulegi
```

## Naya test kaise add karein
1. `pages/` me naya Page class banao (`extends BasePage`), locators `By` me rakho, methods par `@Step` lagao.
2. `tests/` me Test class banao (`extends BaseTest`).
3. Class ko `testng.xml` me add karo.

## Jenkins Setup (ek baar)

1. **Plugins install karo** (Manage Jenkins > Plugins):
   `Pipeline`, `Git`, `Allure Jenkins Plugin`, `JUnit`, `GitHub` (webhook ke liye)
2. **Tools configure karo** (Manage Jenkins > Tools):
   - JDK → Name: `JDK21` (JAVA_HOME me JDK 21 ka path)
   - Maven → Name: `Maven3` (Install automatically tick kar sakte ho)
   - Allure Commandline → Name: `allure` (Install automatically → latest version)
3. **Code GitHub par push karo.**
4. **New Item > Pipeline** banao:
   - Definition: `Pipeline script from SCM`
   - SCM: Git → apna repo URL (+ credentials agar private hai)
   - Branch: `*/main`, Script Path: `Jenkinsfile`
5. **Build with Parameters** dabao → browser choose karo → Run.
6. Build complete hone par left side me **Allure Report** link aayega.

### CI (auto trigger)
- `githubPush()` → GitHub repo > Settings > Webhooks me add karo:
  `http://<jenkins-url>/github-webhook/` (Content type: application/json)
  Jenkins job me "GitHub hook trigger for GITScm polling" tick karo.
- `cron('H 2 * * *')` → roz raat ~2 baje nightly run.

### Note
- Jenkins server par screen nahi hoti, isliye `HEADLESS=true` rakho.
- Jenkins machine par Chrome installed hona chahiye.
- Test fail hone par build **UNSTABLE** (yellow) hoga, fail nahi — taaki Allure report hamesha bane.
- Windows Jenkins par bhi chalega (`bat` command automatically use hoti hai).
