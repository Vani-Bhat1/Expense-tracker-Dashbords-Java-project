package tracker;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Map;   // ✅ REQUIRED

public class DashboardApp extends Application {

    private ExpenseManager manager = new ExpenseManager();

    @Override
    public void start(Stage stage) {

        // 1️⃣ Load expenses from file
        manager.loadFromFile();

        // 2️⃣ Get category summary
        Map<String, Double> summary = manager.getCategorySummary();

        // 3️⃣ Calculate total amount
        double total = 0;
        for (double value : summary.values()) {
            total += value;
        }

        // 4️⃣ Create pie chart (ONLY ONCE)
        PieChart pieChart = new PieChart();
        pieChart.setTitle("Category Wise Expenses");

        // 5️⃣ Add data with percentage
        for (Map.Entry<String, Double> entry : summary.entrySet()) {

            String category = entry.getKey();
            double amount = entry.getValue();

            double percent = (amount / total) * 100;

            pieChart.getData().add(
                new PieChart.Data(
                    category + String.format(" (%.1f%%)", percent),
                    amount
                )
            );
        }

        VBox root = new VBox(pieChart);
        Scene scene = new Scene(root, 600, 400);

        stage.setTitle("Smart Expense Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}