package com.rathna.playwright;

import com.microsoft.playwright.*;
import org.testng.annotations.Test;

public class BasicTest {
    @Test
    public void autosuggestionTest1(){
        Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        Page page = browser.newPage();

        try{
            page.navigate("https://www.google.com/");
            page.locator("[title='Search']").fill("Playwright");
            Locator listBox = page.locator("//div[@role='presentation']/ul");
            listBox.nth(0).click();
            System.out.println("Test executed successfully");

        }finally {
            browser.close();
            page.close();
        }
    }
}
