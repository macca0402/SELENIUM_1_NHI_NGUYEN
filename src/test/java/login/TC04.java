package login;

import base.TestBase;
import org.example.constant.Constants;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.example.utilities.LogUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC04 extends TestBase {
    @Test
    public void loginPageDisplaysWhenUnLoggedUserClicksOnBookTicketTab() {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();

        LogUtils.startStep("1. Navigate to QA Railway Website");
        LogUtils.startStep("2. Click on 'Book ticket' tab");
        homePage.clickOnTab(Constants.TabMenu.BOOK_TICKET_TAB);

        Assert.assertEquals(loginPage.getLoginPageTitle(), Constants.PageTitles.LOGIN_PAGE_TITLE);
    }
}
