package demo.flows;

import demo.fw.UIFoundation;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.json.Json;

/** Runs a JSON workflow: each step names a BusinessFlows method, then one expectation is checked. */
public final class WorkflowRunner {
    private WorkflowRunner() {}

    @SuppressWarnings("unchecked")
    public static List<Map<String, Object>> load(String resource) {
        try (InputStream in = WorkflowRunner.class.getResourceAsStream(resource)) {
            if (in == null) throw new IllegalArgumentException("Workflow file not found: " + resource);
            return new Json().toType(new String(in.readAllBytes(), StandardCharsets.UTF_8), List.class);
        } catch (IOException e) { throw new RuntimeException(e); }
    }

    @SuppressWarnings("unchecked")
    public static void run(Map<String, Object> workflow) {
        for (Object o : (List<Object>) workflow.get("steps")) {
            Map<String, Object> step = (Map<String, Object>) o;
            String flow = (String) step.get("flow");
            Map<String, Object> args = (Map<String, Object>) step.getOrDefault("args", Map.of());
            try { runStep(flow, args); }
            catch (RuntimeException e) { throw new RuntimeException("Flow '" + flow + "' failed in workflow '" + workflow.get("name") + "': " + e.getMessage(), e); }
        }
        Map<String, Object> ex = (Map<String, Object>) workflow.get("expect");
        if (ex == null) return;
        By by = By.cssSelector((String) ex.get("selector"));
        if (ex.get("text") != null) {
            String actual = UIFoundation.text(by);
            if (!actual.contains((String) ex.get("text"))) throw new AssertionError("Expected text '" + ex.get("text") + "' but found '" + actual + "'");
        }
        if (ex.get("count") != null) {
            int expected = ((Number) ex.get("count")).intValue(), actual = UIFoundation.count(by);
            if (actual != expected) throw new AssertionError("Expected count " + expected + " but found " + actual);
        }
    }

    @SuppressWarnings("unchecked")
    private static void runStep(String flow, Map<String, Object> args) {
        switch (flow) {
            case "login" -> BusinessFlows.login();
            case "addProducts" -> BusinessFlows.addProducts(items(args));
            case "removeProducts" -> BusinessFlows.removeProducts(items(args));
            case "openCart" -> BusinessFlows.openCart();
            case "checkoutToSummary" -> BusinessFlows.checkoutToSummary();
            case "completeOrder" -> BusinessFlows.completeOrder();
            case "sortBy" -> BusinessFlows.sortBy((String) args.get("option"));
            case "logout" -> BusinessFlows.logout();
            default -> throw new IllegalArgumentException("Unknown flow '" + flow + "'");
        }
    }

    @SuppressWarnings("unchecked")
    private static String[] items(Map<String, Object> args) {
        return ((List<String>) args.get("items")).toArray(new String[0]);
    }
}
