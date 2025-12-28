package raido.tests;

import io.qameta.allure.TmsLink;
import raido.BaseTest;
import raido.pages.IssuesPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import io.qameta.allure.Story;
import io.qameta.allure.Owner;
import io.qameta.allure.Description;
import java.util.Map;
import raido.utils.TestDataProviders;

public class CreateTaskTest extends BaseTest {
    @Story("Создание задачи")
    @Owner("SergeyB")
    @Description("Попытка создания задачи")
    @TmsLink("AV001")
    @Test(description = "Попытка создания задачи",
            dataProvider = "taskData", dataProviderClass = TestDataProviders.class)
    public void createPage(Map<String, String> testCase) {
        SoftAssert softAssert = new SoftAssert();
        IssuesPage issuesPage = new IssuesPage(driver);

        String taskName = testCase.get("taskName");
        String taskDescription = testCase.get("taskDescription");
        String taskProject = testCase.get("taskProject");
        String taskPriority = testCase.get("taskPriority");
        String taskPerson = testCase.get("taskPerson");

        issuesPage.clickCreateTaskButtonOnIssuesPage();
        issuesPage.inputNewCardNameOnIssuesPage(taskName);
        issuesPage.inputNewCardDescriptionOnIssuesPage(taskDescription);
        issuesPage.setNewCardProjectOnIssuesPage(taskProject);
        issuesPage.setNewCardPriorityOnIssuesPage(taskPriority);
        issuesPage.setNewCardPersonOnIssuesPage(taskPerson);
        issuesPage.clickCreateButtonOnInterfaceOnIssuesPage();

        softAssert.assertTrue(
                issuesPage.isCardPresentOnIssuesPage(taskName),
                "Карточка " + taskName + " не найдена на странице."
        );

        softAssert.assertAll();
    }
}
