package base;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.constant.Constants;
import org.example.driver.DriverManager;
import org.example.utilities.LogUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.asserts.SoftAssert;
import utilities.AppListener;
import utilities.extendReport.ExtentTestManager;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Listeners(AppListener.class)
public class TestBase {

    protected SoftAssert softAssert;

    @BeforeMethod
    public void beforeTest(ITestResult testResult) {
        // Khởi tạo SoftAssert cho mỗi test
        softAssert = new SoftAssert();

        // Khởi tạo driver và mở URL
        DriverManager.createDriver();
        DriverManager.getDriver().get(Constants.URL.RAILWAY_URL);

        // Khởi tạo ExtentTest cho mỗi test
        if (ExtentTestManager.getTest() == null) {
            ExtentTestManager.startTest(testResult.getMethod().getMethodName());
        }
    }

    @AfterMethod
    public void afterTest() {
        try {
            // Kiểm tra SoftAssert
            if (softAssert != null) {
                softAssert.assertAll();
            }
        } finally {
            // Đóng driver
            DriverManager.quitDriver();
        }
    }

    @DataProvider(name = "dataTestProvider")
    public Object[][] getDataFromDataset(Method method) throws IOException {
        String testClass = method.getDeclaringClass().getSimpleName();
        File file = new File(Constants.URL.DATA_PATH);

        ObjectMapper mapper = new ObjectMapper();
        JsonNode testCaseNodes = mapper.readTree(file).get(testClass);

        if (testCaseNodes == null || testCaseNodes.isNull()) {
            LogUtils.warn("No data found for test class: " + testClass + " — skipping test.");
            return new Object[0][0];
        }

        List<Map<String, Object>> dataList = new ArrayList<>();

        if (testCaseNodes.isArray()) {
            for (JsonNode node : testCaseNodes) {
                Map<String, Object> map = mapper.convertValue(node, Map.class);
                dataList.add(map);
            }
        } else {
            Map<String, Object> map = mapper.convertValue(testCaseNodes, Map.class);
            dataList.add(map);
        }

        Object[][] datas = new Object[dataList.size()][1];
        for (int i = 0; i < dataList.size(); i++) {
            datas[i][0] = dataList.get(i);
        }

        return datas;
    }
}

