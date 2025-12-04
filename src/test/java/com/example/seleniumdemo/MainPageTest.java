package com.example.seleniumdemo;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class MainPageTest {
    MainPage mainPage = new MainPage();



    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1920x1080";  // tamanho desktop grande
        SelenideLogger.addListener("allure", new AllureSelenide());
    }


    @BeforeEach
    public void setUp() {
        open("https://www.jetbrains.com/");
        mainPage.closeCookieBannerIfPresent();
    }


    @Test
    public void search() {
        mainPage.searchButton.shouldBe(visible).click();

        $("[data-test='search-input']")
                .shouldBe(visible)
                .setValue("Selenium");

        $("button[data-test='full-search-button']").click();

        $("input[data-test='search-input']")
                .shouldHave(attribute("value", "Selenium"));
    }

    @Test
    public void toolsMenu() {
        mainPage.toolsMenu.shouldBe(visible).hover();
        $("div[data-test='main-submenu']").shouldBe(visible);
    }

    @Test
    public void navigationToAllTools() {
        mainPage.seeDeveloperToolsButton.shouldBe(visible).click();
        mainPage.findYourToolsButton.shouldBe(visible).click();

        $("#products-page").shouldBe(visible);

        assertEquals(
                "All Developer Tools and Products by JetBrains",
                Selenide.title()
        );
    }
}
