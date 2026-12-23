package app;

import java.util.function.Supplier;

import calculator.CalculatorPane;
import flag.FlagPane;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import restaurant.RestaurantPane;
import swapper.SwapperPane;
import visibility.VisibilityPane;

public class Main extends Application {

    private Stage primary;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        primary = stage;
        Label title = new Label("Выберите задание");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox menu = new VBox(10, title,
                task("1. Перекидыватель слов", SwapperPane::new, true),
                task("2. Скрытие виджетов", VisibilityPane::new, true),
                task("3. Заказ в ресторане", RestaurantPane::new, true),
                task("4. Калькулятор", CalculatorPane::new, false),
                task("5. Текстовый флаг", FlagPane::new, false));
        menu.setPadding(new Insets(20));
        menu.setId("menu");

        stage.setTitle("JavaFX");
        stage.setScene(new Scene(menu));
        stage.show();
    }

    private Button task(String title, Supplier<Parent> content, boolean resizable) {
        Button button = new Button(title);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setOnAction(e -> {
            Stage stage = new Stage();
            stage.initOwner(primary);
            stage.setTitle(title.substring(3));
            stage.setScene(new Scene(content.get()));
            stage.setResizable(resizable);
            stage.show();
        });
        return button;
    }
}
