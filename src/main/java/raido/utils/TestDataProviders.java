package raido.utils;

import org.testng.annotations.DataProvider;

import java.util.List;
import java.util.Map;

public class TestDataProviders {
    @DataProvider(name = "taskData")
    public Object[][] getLoginDataCorrect() {
        List<Map<String, String>> data = DataReader.readJsonData("task_data.json");
        Object[][] result = new Object[data.size()][1];

        for (int i = 0; i < data.size(); i++) {
            result[i][0] = data.get(i);
        }
        return result;
    }
}
