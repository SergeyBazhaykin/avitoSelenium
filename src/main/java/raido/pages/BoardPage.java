package raido.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import raido.utils.WaitUtils;

public class BoardPage {
    private final WebDriver driver;
    private final int waitTimeInSeconds;

    private final By boardTitleLocator = By.xpath("//div//h4");

    public BoardPage(WebDriver driver) {
        this.driver = driver;
        this.waitTimeInSeconds = 5;
    }

    @Step("Получение текущего адреса")
    public String getCurrentUrl() {
        WaitUtils.waitForPageLoad(driver, waitTimeInSeconds);
        return driver.getCurrentUrl();
    }

    @Step("Получение заголовка доски")
    public String getBoardTitle() {
        WaitUtils.waitForElementVisibility(driver, boardTitleLocator, waitTimeInSeconds);
        return driver.findElement(boardTitleLocator).getText().trim();
    }
}
