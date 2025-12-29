package raido.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import raido.utils.WaitUtils;

import java.util.List;

public class IssuesPage {
    private final WebDriver driver;
    private final int waitTimeInSeconds;

    private final By buttonCreateTaskLocator = By.xpath("//button[.//text()='Создать задачу']");
    private final By fieldFindLocator = By.xpath("//input[@placeholder='Поиск']");
    private final By taskNameFieldLocator = By.xpath("//div[.//span[text()='Название']]//input");
    private final By taskDescriptionFieldLocator = By.xpath("//div[label[text()='Описание']]//textarea");
    private final By taskDescriptionFieldParentLocator = By.xpath("//div[label[text()='Описание']]");
    private final By taskProjectFieldLocator = By.xpath("//label[text()='Проект']/following-sibling::div[1]");
    private final By taskPriorityFieldLocator = By.xpath("//label[text()='Приоритет']/following-sibling::div[1]");
    private final By taskPersonFieldLocator = By.xpath("//label[text()='Исполнитель']/following-sibling::div[1]");
    private final By buttonCreateLocator = By.xpath("//button[.//text()='Создать']");
    private final By goBoardLocator = By.xpath("//a[.//text()='Перейти на доску']");
    private final By firstCardLocator = By.xpath("//div[contains(@class, 'MuiPaper-outlined')]");
    private final By interfaceCardLocator = By.xpath("//div[.//h5[contains(text(), 'Редактирование')]]");
    private final By presentCardsTitleLocator = By.xpath("//h6");
    private final By openedCardProjectLocator = By.xpath("//label[contains(text(), 'Проект')]/following-sibling::div//div");


    public IssuesPage(WebDriver driver) {
        this.driver = driver;
        this.waitTimeInSeconds = 5;
    }

    @Step("Открытие интерфейса создания задачи")
    public void clickCreateTaskButtonOnIssuesPage() {
        WaitUtils.waitForElementClickable(driver, buttonCreateTaskLocator, waitTimeInSeconds);
        driver.findElement(buttonCreateTaskLocator).click();
    }

    @Step("Ввод данных :{taskName} в Поиск")
    public void inputTaskNameInFindFieldOnIssuesPage(String taskName) {
        WaitUtils.waitForElementVisibility(driver, fieldFindLocator, waitTimeInSeconds);
        driver.findElement(fieldFindLocator).sendKeys(taskName);
    }

    @Step("Открытие карточки: '{taskName}'")
    public void openTaskCardByNameOnIssuesPage(String taskName) {
        By taskLocator = By.xpath(String.format("//div[.//h6[text()='%s']]", taskName));

        WaitUtils.waitForElementClickable(driver, taskLocator, waitTimeInSeconds);
        driver.findElement(taskLocator).click();
    }

    @Step("Открытие первой карточки")
    public void openFirstTaskCardOnIssuesPage() {
        WaitUtils.waitForElementClickable(driver, firstCardLocator, waitTimeInSeconds);
        driver.findElement(firstCardLocator).click();
    }

    @Step("Ввод названия новой карточки: '{taskName}'")
    public void inputNewCardNameOnIssuesPage(String taskName) {
        WaitUtils.waitForElementVisibility(driver, taskNameFieldLocator, waitTimeInSeconds);
        driver.findElement(taskNameFieldLocator).sendKeys(taskName);
    }

    @Step("Ввод описания новой карточки: '{taskDescription}'")
    public void inputNewCardDescriptionOnIssuesPage(String taskDescription) {
        WaitUtils.waitForElementClickable(driver, taskDescriptionFieldParentLocator, waitTimeInSeconds);
        driver.findElement(taskDescriptionFieldParentLocator).click();
        WaitUtils.waitForElementClickable(driver, taskDescriptionFieldLocator, waitTimeInSeconds);
        driver.findElement(taskDescriptionFieldLocator).sendKeys(taskDescription);
    }

    @Step("Выбор проекта новой карточки: '{taskProject}'")
    public void setNewCardProjectOnIssuesPage(String taskProject) {
        WaitUtils.waitForElementVisibility(driver, taskProjectFieldLocator, waitTimeInSeconds);
        driver.findElement(taskProjectFieldLocator).click();

        By taskProjectFieldPoint = By.xpath(String.format("//li[text()='%s']", taskProject));
        WaitUtils.waitForElementClickable(driver, taskProjectFieldPoint, waitTimeInSeconds);
        driver.findElement(taskProjectFieldPoint).click();
    }

    @Step("Выбор приоритета новой карточки: '{taskPriority}'")
    public void setNewCardPriorityOnIssuesPage(String taskPriority) {
        WaitUtils.waitForElementVisibility(driver, taskPriorityFieldLocator, waitTimeInSeconds);
        driver.findElement(taskPriorityFieldLocator).click();

        By taskPriorityFieldPoint = By.xpath(String.format("//li[text()='%s']", taskPriority));
        WaitUtils.waitForElementClickable(driver, taskPriorityFieldPoint, waitTimeInSeconds);
        driver.findElement(taskPriorityFieldPoint).click();
    }

    @Step("Выбор исполнителя новой карточки: '{taskPerson}'")
    public void setNewCardPersonOnIssuesPage(String taskPerson) {
        WaitUtils.waitForElementVisibility(driver, taskPersonFieldLocator, waitTimeInSeconds);
        driver.findElement(taskPersonFieldLocator).click();

        By taskPersonFieldPoint = By.xpath(String.format("//li[text()='%s']", taskPerson));
        WaitUtils.waitForElementClickable(driver, taskPersonFieldPoint, waitTimeInSeconds);
        driver.findElement(taskPersonFieldPoint).click();
    }

    @Step("Нажатие кнопки создания карточки в интерфейсе создания")
    public void clickCreateButtonOnInterfaceOnIssuesPage() {
        WaitUtils.waitForElementClickable(driver, buttonCreateLocator, waitTimeInSeconds);
        driver.findElement(buttonCreateLocator).click();
    }

    @Step("Переход на доску карточки в интерфейсе")
    public void clickGoBoardOnInterfaceOnIssuesPage() {
        WaitUtils.waitForElementClickable(driver, goBoardLocator, waitTimeInSeconds);
        driver.findElement(goBoardLocator).click();
    }

    @Step("Проверка, что карточка на странице: '{taskName}'")
    public boolean isCardPresentOnIssuesPage(String taskName) {
        By taskLocator = By.xpath(String.format("//div[.//h6[text()='%s']]", taskName));

        try {
            WaitUtils.waitForElementVisibility(driver, taskLocator, waitTimeInSeconds);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Проверка, что интерфейс карточки открылся")
    public boolean isCardInterfaceOpenedOnIssuesPage() {
        try {
            WaitUtils.waitForElementVisibility(driver, interfaceCardLocator, waitTimeInSeconds);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Находим все заголовки карточек на странице")
    public List<WebElement> getAllPresentedCardsNamesOnIssuesPage() {
        WaitUtils.waitForElementVisibility(driver, presentCardsTitleLocator, waitTimeInSeconds);
        return driver.findElements(presentCardsTitleLocator);
    }

    @Step("Получение проекта данной карточки")
    public String getOpenedCardProjectOnIssuesPage() {
        WaitUtils.waitForElementToHaveAnyText(driver, openedCardProjectLocator, waitTimeInSeconds);
        return driver.findElement(openedCardProjectLocator).getText().trim();
    }
}
