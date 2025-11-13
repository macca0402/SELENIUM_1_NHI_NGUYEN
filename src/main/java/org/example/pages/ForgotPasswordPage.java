package org.example.pages;

import org.example.driver.DriverManager;
import org.example.utilities.MailBoxManager;
import org.openqa.selenium.By;

import static org.example.utilities.DriverUtils.clickOnElement;
import static org.example.utilities.DriverUtils.sendKeyElement;

public class ForgotPasswordPage extends BasePage{
    private final By emailTextBox = By.id("email");
    private final By submitButton = By.xpath("//input[@type='submit']");

    public void sendInstructions(String email) {
        sendKeyElement(emailTextBox, email);
        clickOnElement(submitButton);
    }

    public void goToMailBox() {
        DriverManager.getDriver().get(MailBoxManager.getMailBoxURL());
    }
}
