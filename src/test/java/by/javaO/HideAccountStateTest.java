package by.javaO;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.codeborne.selenide.WebDriverRunner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/*
* "C:\Program Files\Google\Chrome\Application\chrome.exe" --remote-debugging-port=9222 --user-data-dir="C:\chrome-debug-profile"
* */

public class HideAccountStateTest {

    private static final Logger log = LoggerFactory.getLogger(HideAccountStateTest.class);

    @BeforeAll
    static void setup() {
        Configuration.timeout = 10_000;
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("debuggerAddress", "127.0.0.1:9222");
        WebDriverRunner.setWebDriver(new ChromeDriver(options));
    }

    @Test
    @DisplayName("TC-08")
    void hidingAccount() {
        var hideButton = $("button[aria-label='Скрыть все балансы']");
        hideButton.shouldBe(visible, enabled).click();

        $("button[aria-label*='Показать все балансы']").shouldBe(visible);

        var hiddenMasks = $$("canvas[aria-label='Информация скрыта']");
        hiddenMasks.shouldHave(sizeGreaterThan(0));
        hiddenMasks.first().shouldBe(visible);

        log.info("Маски появились, количество: {}", hiddenMasks.size());

        refresh();

        $("button[aria-label*='Показать все балансы']").shouldBe(visible);

        var masksAfterRefresh = $$("canvas[aria-label='Информация скрыта']");
        masksAfterRefresh.shouldHave(sizeGreaterThan(0));
        masksAfterRefresh.first().shouldBe(visible);

        log.info("После обновления маски сохранились, количество: {}", masksAfterRefresh.size());

        var walletLink = $("a[href='/app/wallet']");
        walletLink.shouldBe(visible, enabled).click();

        webdriver().shouldHave(urlContaining("/app/wallet"), Duration.ofSeconds(10));
        log.info("Перешли в Кошелёк");

        var masksWallet = $$("canvas[aria-label='Информация скрыта']");
        masksWallet.shouldHave(sizeGreaterThan(0));
        masksWallet.first().shouldBe(visible);

        log.info("В кошельке маски сохранились, количество: {}", masksWallet.size());

        back();

        log.info("Вернулись назад");

        var masksAfterBack = $$("canvas[aria-label='Информация скрыта']");
        masksAfterBack.shouldHave(sizeGreaterThan(0));
        masksAfterBack.first().shouldBe(visible);

        log.info("После возвращения на главную страницу маски сохранились, количество: {}", masksAfterBack.size());
    }
}
