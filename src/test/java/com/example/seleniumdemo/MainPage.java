package com.example.seleniumdemo;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

// page_url = https://www.jetbrains.com/
public class MainPage {
    public SelenideElement seeDeveloperToolsButton = $x("//*[@data-test-marker='Developer Tools']");
    public SelenideElement findYourToolsButton = $x("//*[@data-test='suggestion-action']");
    public SelenideElement toolsMenu = $x("//div[@data-test='main-menu-item' and @data-test-marker = 'Developer Tools']");
    public SelenideElement searchButton = $("[data-test='site-header-search-action']");

    public SelenideElement cookieBanner = $("div.ch2-container");
    public SelenideElement cookieAcceptButton = $("button.ch2-allow-all-btn");

    public void closeCookieBannerIfPresent() {
        if (cookieBanner.is(visible)) {
            cookieAcceptButton.click();
        }
    }
}
