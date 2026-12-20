package demo.tests;

import demo.flows.WorkflowRunner;
import demo.fw.*;
import java.util.List;
import java.util.Map;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/** One test per entry in resources/workflows/*.json. Add a JSON entry and you get a new test, no Java needed. */
public class WorkflowTests extends BaseTest {
    @DataProvider(name = "workflows")
    public Object[][] workflows() {
        List<Map<String, Object>> all = WorkflowRunner.load("/workflows/shopping.json");
        return all.stream().map(w -> new Object[]{w}).toArray(Object[][]::new);
    }

    @Test(dataProvider = "workflows", retryAnalyzer = RetryAnalyzer.class, groups = {"regression"})
    public void workflow(Map<String, Object> workflow) {
        WorkflowRunner.run(workflow);
    }
}
