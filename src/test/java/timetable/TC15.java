package timetable;

import base.TestBase;
import org.example.constant.Constants;
import org.example.pages.BookTicketPage;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.example.pages.TimetablePage;
import org.example.utilities.LogUtils;
import org.example.utilities.enums.StationEnum;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class TC15 extends TestBase {
    @Test(dataProvider = "dataTestProvider", dataProviderClass = TestBase.class)
    public void userCanOpenBookTicketPageByClickingOnBookTicketLinkInTrainTimetablePage(Map<String, Object> data) {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();
        TimetablePage timetablePage = new TimetablePage();
        BookTicketPage bookTicketPage = new BookTicketPage();

        // 2. Login with a valid account
        LogUtils.startStep("Pre-condition: Create and activate a new account");
        LogUtils.startStep("1. Navigate to QA Railway Website");
        homePage.clickOnTab(Constants.TabMenu.LOGIN_TAB);

        LogUtils.startStep("2. Login with a valid account");
        loginPage.loginSuccess();

        // 3. Click on "Timetable" tab
        LogUtils.startStep("3. Click on 'Timetable' tab");
        homePage.clickOnTab(Constants.TabMenu.TIMETABLE_TAB);

        // 4. Click on "book ticket" link of the route from "Huế" to "Sài Gòn"
        LogUtils.startStep("4. Click on 'book ticket' link of the route from 'Huế' to 'Sài Gòn'");
        timetablePage.clickOnBookTicketButton(
                StationEnum.fromStationName(data.get(Constants.DataKeys.DEPART_STATION).toString()).getStationName(),
                StationEnum.fromStationName(data.get(Constants.DataKeys.ARRIVE_STATION).toString()).getStationName()
        );

        // "Book ticket" page is loaded with correct "Depart from" and "Arrive at" values.
        Assert.assertEquals(
                bookTicketPage.getCurrentValueOfASelectBox(Constants.BookTicket.DEPART_FROM_NAME_SELECT_BOX),
                StationEnum.fromStationName(data.get(Constants.DataKeys.DEPART_STATION).toString()).getStationName()
        );
        Assert.assertEquals(
                bookTicketPage.getCurrentValueOfASelectBox(Constants.BookTicket.ARRIVE_AT_NAME_SELECT_BOX),
                StationEnum.fromStationName(data.get(Constants.DataKeys.ARRIVE_STATION).toString()).getStationName()
        );
    }
}
