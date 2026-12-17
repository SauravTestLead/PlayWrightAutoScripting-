package Playwright_Fundamental;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class BrowserOpen {


    public static class OpenBrowser {

        Playwright playwright;
        Browser browser;
        Page page;

        @Test
        public void openBrowser() {

            playwright = Playwright.create();

            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
            );

            page = browser.newPage();

            page.navigate(
                    "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
            );

            System.out.println(
                    "Title of the page is: " + page.title()
            );
        }

        @AfterMethod
        public void closeBrowser() {

            if (browser != null) {
                browser.close();
            }

            if (playwright != null) {
                playwright.close();
            }
        }
    }
}