package org.example.pages;

import org.openqa.selenium.By;

import static org.example.utilities.DriverUtils.getElementText;

public class ThankRegisterPage extends BasePage {
    private final By registerValidInfoHeading = By.xpath("//h1[@align='center']");

    public String getRegisterValidInforHeading() {
        return getElementText(registerValidInfoHeading);
    }
}
