package forgotpassword;

import base.TestBase;
import org.example.constant.Constants;
import org.example.driver.DriverManager;
import org.example.pages.*;
import org.example.utilities.Account;
import org.example.utilities.LogUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.Helpers;
import utilities.mailHelpers.MailHelpers;

import java.util.Map;

public class TC13 extends TestBase {
    @Test(dataProvider = "dataTestProvider", dataProviderClass = TestBase.class)
    public void errorsDisplayIfPasswordAndConfirmPasswordDontMatchWhenResettingPassword(Map<String, Object> data) {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage();
        ResetPasswordPage resetPasswordPage = new ResetPasswordPage();

        MailHelpers mailHelpers = new MailHelpers();

        LogUtils.startStep("Pre-condition: Create and activate a new account");
        String emailAddress = Helpers.registerNewAccountUsingAPI();

        LogUtils.startStep("1. Navigate to QA Railway Login page");
        LogUtils.startStep("2. Click on 'Forgot Password page' link");
        homePage.clickOnTab(Constants.TabMenu.LOGIN_TAB);
        loginPage.goToForgotPasswordLink();

        // Forgot password
        LogUtils.startStep("3. Enter the email address of the created account in Pre-condition");
        forgotPasswordPage.sendInstructions(emailAddress);

        LogUtils.startStep("4. Open mailbox and click on reset password link");
        String linkResetPassword = mailHelpers.getLinkInEmailByAPI(Constants.MailSlurp.EMAIL_RESET_PASSWORD_SUBJECT + " " + emailAddress);
        DriverManager.getDriver().get(linkResetPassword);

        LogUtils.startStep("5. Reset password different values for password fields");
        Account account = new Account(
                data.get(Constants.DataKeys.NEW_PASSWORD).toString(),
                data.get(Constants.DataKeys.CONFIRM_PASSWORD).toString(),
                true
        );
        resetPasswordPage.resetPassword(account);

        Assert.assertTrue(resetPasswordPage.isErrorMessageAboveDisplayed(), "Error message element does not exist");
        Assert.assertEquals(resetPasswordPage.getErrorMessageAbove(), Constants.ResetPasswordMessage.ERROR_MESSAGE_COULD_NOT_RESET_PASSWORD);
        Assert.assertEquals(resetPasswordPage.getErrorMessageConfirmPasswordNextToField(), Constants.ResetPasswordMessage.ERROR_MESSAGE_CONFIRM_PASSWORD_NEXT_TO_FIELD);
    }
}
