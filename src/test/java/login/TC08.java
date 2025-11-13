package login;

import base.TestBase;
import org.example.constant.Constants;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.example.utilities.Account;
import org.example.utilities.LogUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class TC08 extends TestBase {
    @Test(dataProvider = "dataTestProvider", dataProviderClass = TestBase.class)
    public void userCannotLoginWithAnAccountHasNotBeenActivated(Map<String, Object> data) {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();

        // Login
        LogUtils.startStep("1. Navigate to QA Railway Website");
        LogUtils.startStep("2. Click on 'Login' tab");
        homePage.clickOnTab(Constants.TabMenu.LOGIN_TAB);

        LogUtils.startStep("3. Register with an account hasn't been activated.");
        Account account = new Account(data.get(Constants.DataKeys.USERNAME).toString(), data.get(Constants.DataKeys.PASSWORD).toString());
        loginPage.login(account);

        Assert.assertEquals(loginPage.getErrorMessage(), Constants.LoginMessage.ERROR_MESSAGE_LOGIN_WITH_INVALID_FIELDS);
    }
}
