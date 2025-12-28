package raido.tests;

import io.qameta.allure.TmsLink;
import org.openqa.selenium.WebElement;
import raido.BaseTest;
import raido.pages.IssuesPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import io.qameta.allure.Story;
import io.qameta.allure.Owner;
import io.qameta.allure.Description;
import raido.utils.TestDataProviders;

import java.util.List;
import java.util.Map;

public class FindTaskTest extends BaseTest {
    @Story("Поиск задачи")
    @Owner("SergeyB")
    @Description("Попытка поиска задачи")
    @TmsLink("AV003")
    @Test(description = "Попытка поиска задачи",
            dataProvider = "taskData", dataProviderClass = TestDataProviders.class)
    public void createPage(Map<String, String> testCase) {
        SoftAssert softAssert = new SoftAssert();
        IssuesPage issuesPage = new IssuesPage(driver);

        String taskName = testCase.get("taskName");

        issuesPage.inputTaskNameInFindFieldOnIssuesPage(taskName);
        List<WebElement> cards = issuesPage.getAllPresentedCardsNamesOnIssuesPage();

        softAssert.assertFalse(cards.isEmpty(),
                "Ошибка: На странице не найдено ни одной карточки с именем " + taskName + ".");

        for (WebElement card : cards) {
            String actualText = card.getText();

            softAssert.assertTrue(actualText.contains(taskName),
                    String.format("Карточка имеет некорректный текст. Ожидалось содержание: [%s], но было: [%s]",
                            taskName, actualText));
        }

        softAssert.assertAll();
    }
}