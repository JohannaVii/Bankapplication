package se.iths.johanna.bankapplikation.ui;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BankAppUITest {
    // Attribute
    static Playwright playwright;
    static Browser browser;
    BrowserContext browserContext;
    Page page;

    // Setup
    @BeforeAll
    static void setup() {
        // Start Playwright
        playwright = Playwright.create();

        // Start browser
        browser = playwright.chromium().launch();
    }

    @BeforeEach
    void createSessionAndPage() {
        // Create new session
        browserContext = browser.newContext();

        // Open page
        page = browserContext.newPage();
    }

    // UI tests - Balance page has correct <title>
    @Test
    void balancePageHasCorrectTitle() {
        // Go to Balance page
        page.navigate("http://localhost:8080/balance");

        // Check <title> text
        assertTrue(page.title().contains("Balance"));
    }

    // Balance page shows header
    @Test
    void balancePageShowsHeader() {
        // Go to Balance page
        page.navigate("http://localhost:8080/balance");

        // Check <h1> text
        assertTrue(page.isVisible("text=Account balance"));
    }

    // Balance page shows SEK (Swedish Kronor)
    @Test
    void balancePageShowsSEK() {
        // Go to Balance page
        page.navigate("http://localhost:8080/balance");

        // Check that SEK is visible on the page
        assertTrue(page.isVisible("text=SEK"));
    }

    // Clean up
    @AfterEach
    void closeSession() {
        // Close session
        browserContext.close();
    }

    @AfterAll
    static void cleanUpAll() {
        //Close Playwright
        playwright.close();
    }
}
