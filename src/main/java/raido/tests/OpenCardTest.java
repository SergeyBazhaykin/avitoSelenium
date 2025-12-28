package raido.tests;

import io.qameta.allure.TmsLink;
import raido.BaseTest;
import raido.pages.IssuesPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import io.qameta.allure.Story;
import io.qameta.allure.Owner;
import io.qameta.allure.Description;

public class OpenCardTest extends BaseTest {
    @Story("Открытие карточки задачи")
    @Owner("SergeyB")
    @Description("Попытка открытие карточки задачи")
    @TmsLink("AV002")
    @Test(description = "Попытка открытие карточки задачи")
    public void openCard() {
        SoftAssert softAssert = new SoftAssert();
        IssuesPage issuesPage = new IssuesPage(driver);

        issuesPage.openFirstTaskCardOnIssuesPage();

        softAssert.assertTrue(
                issuesPage.isCardInterfaceOpenedOnIssuesPage(),
                "Интерфейс карточки не открывается."
        );

        softAssert.assertAll();
    }
}
