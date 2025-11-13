package login;

import base.TestBase;
import org.example.constant.Constants;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.example.utilities.Account;
import org.example.utilities.LogUtils;
import org.example.utilities.enums.AccountEnum;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class TC01 extends TestBase {
    @Test(dataProvider = "dataTestProvider", dataProviderClass = TestBase.class)
    public void userCanLogIntoRailwayWithValidUsernameAndPassword(Map<String, Object> data) {
        LoginPage loginPage = new LoginPage();
        HomePage homePage = new HomePage();

        LogUtils.startStep("1. Navigate to QA Railway Website");
        LogUtils.startStep("2. Click on 'Login' tab");
        homePage.clickOnTab(Constants.TabMenu.LOGIN_TAB);

        LogUtils.startStep("3. Login with valid account:");
        Account account = new Account(data.get(Constants.DataKeys.USERNAME).toString(), data.get(Constants.DataKeys.PASSWORD).toString());
        loginPage.login(account);

        Assert.assertEquals(homePage.getPageTitle(), Constants.PageTitles.HOME_PAGE_TITLE);
        Assert.assertEquals(homePage.getWelComeText(), "Welcome " + AccountEnum.VALID_ACCOUNT_LOGIN.getUsername());
    }
}
