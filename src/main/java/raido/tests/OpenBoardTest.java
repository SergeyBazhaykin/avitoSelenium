package raido.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import raido.BaseTest;
import raido.pages.BoardPage;
import raido.pages.IssuesPage;

public class OpenBoardTest extends BaseTest {
    @Story("Переход на доску проекта")
    @Owner("SergeyB")
    @Description("Попытка перехода на доску проекта")
    @TmsLink("AV004")
    @Test(description = "Попытка перехода на доску проекта")
    public void openCard() {
        SoftAssert softAssert = new SoftAssert();
        IssuesPage issuesPage = new IssuesPage(driver);
        BoardPage boardPage = new BoardPage(driver);

        issuesPage.openFirstTaskCardOnIssuesPage();
        String cardProject = issuesPage.getOpenedCardProjectOnIssuesPage();

        issuesPage.clickGoBoardOnInterfaceOnIssuesPage();
        String actualUrl = boardPage.getCurrentUrl();
        String expectedSubstring = "board";
        String boardTitle = boardPage.getBoardTitle();

        softAssert.assertTrue(actualUrl.toLowerCase().contains(expectedSubstring),
                "Переход на страницу доски проекта не произошел.");

        softAssert.assertEquals(cardProject, boardTitle,
                String.format("Заголовок доски [%s] не соответствует проекту карточки [%s]", boardTitle, cardProject));

        softAssert.assertAll();
    }
}
