package bookticket;

import base.TestBase;
import org.example.constant.Constants;
import org.example.pages.*;
import org.example.utilities.LogUtils;
import org.example.utilities.Ticket;
import org.example.utilities.enums.SeatTypeEnum;
import org.example.utilities.enums.StationEnum;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class TC14 {
    @Test(dataProvider = "dataTestProvider", dataProviderClass = TestBase.class)
    public void userCanBookOneTicketAtATime(Map<String, Object> data) {
        HomePage homePage = new HomePage();
        LoginPage loginPage = new LoginPage();
        BookTicketPage bookTicketPage = new BookTicketPage();
        BookTicketSuccessfulPage bookTicketSuccessfulPage = new BookTicketSuccessfulPage();
        MyTicketPage myTicketPage = new MyTicketPage();

        LogUtils.startStep("Pre-condition: Create and activate a new account");
        LogUtils.startStep("1. Navigate to QA Railway Website");
        homePage.clickOnTab(Constants.TabMenu.LOGIN_TAB);

        LogUtils.startStep("2. Login with a valid account");
        loginPage.loginSuccess();

        // Check the number of ticket rows before booking a ticket
        Ticket ticket = new Ticket(
                Integer.parseInt(data.get(Constants.DataKeys.DAYS).toString()),
                StationEnum.fromStationName(data.get(Constants.DataKeys.DEPART_STATION).toString()).getStationName(),
                StationEnum.fromStationName(data.get(Constants.DataKeys.ARRIVE_STATION).toString()).getStationName(),
                SeatTypeEnum.fromSeatType(data.get(Constants.DataKeys.SEAT_TYPES).toString()).getSeatTypeName(),
                data.get(Constants.DataKeys.AMOUNT).toString()
        );

        homePage.clickOnTab(Constants.TabMenu.MY_TICKET_TAB);
        int countTicketBeforeAdd = myTicketPage.countOfRowTicket(ticket);

        LogUtils.startStep("3. Click on 'Book ticket' tab");
        homePage.clickOnTab(Constants.TabMenu.BOOK_TICKET_TAB);

        LogUtils.startStep("4. Book a ticket");
        bookTicketPage.bookATicket(ticket);

        // Check Message "Ticket booked successfully!" displays
        Assert.assertEquals(bookTicketSuccessfulPage.getPageTitle(), Constants.PageTitles.BOOK_TICKET_SUCCESS_PAGE_TITLE, "Book ticket failed!");
        Assert.assertEquals(bookTicketSuccessfulPage.getBookSuccessHeadingMessage(), Constants.BookTicketMessage.SUCCESSFUL_MESSAGE, "Book ticket failed!");

        // Check information display correctly (Depart Date, Depart Station, Arrive Station, Seat Type, Amount)
        Assert.assertEquals(
                bookTicketSuccessfulPage.getTicketValueInAColumn(Constants.BookTicketSuccess.DEPART_STATION_COLUMN_NAME),
                ticket.getDepartStation()
        );
        Assert.assertEquals(
                bookTicketSuccessfulPage.getTicketValueInAColumn(Constants.BookTicketSuccess.ARRIVE_STATION_COLUMN_NAME),
                ticket.getArriveStation()
        );
        Assert.assertEquals(
                bookTicketSuccessfulPage.getTicketValueInAColumn(Constants.BookTicketSuccess.SEAT_TYPE_COLUMN_NAME),
                ticket.getSeatType()
        );
        Assert.assertEquals(
                bookTicketSuccessfulPage.getTicketValueInAColumn(Constants.BookTicketSuccess.DEPART_DATE_COLUMN_NAME),
                ticket.getDepartDate()
        );
        Assert.assertEquals(
                bookTicketSuccessfulPage.getTicketValueInAColumn(Constants.BookTicketSuccess.AMOUNT_COLUMN_NAME),
                ticket.getTicketAmount()
        );

        // Check the number of ticket rows after booking a ticket
        homePage.clickOnTab(Constants.TabMenu.MY_TICKET_TAB);
        int countTicketAfterAdd = myTicketPage.countOfRowTicket(ticket);

        Assert.assertEquals(countTicketBeforeAdd, countTicketAfterAdd - 1);

        // Delete ticket after book success
        myTicketPage.cancelATicket(ticket);
    }
}
