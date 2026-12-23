package restaurant;

import java.util.LinkedHashMap;
import java.util.Map;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class RestaurantPane extends VBox {

    private final Map<CheckBox, Spinner<Integer>> rows = new LinkedHashMap<>();
    private final Map<CheckBox, Dish> dishes = new LinkedHashMap<>();

    public RestaurantPane() {
        super(16);
        setPadding(new Insets(20));

        Label title = new Label("Меню");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(10);
        grid.addRow(0, header("Блюдо"), header("Цена"), header("Порций"));

        int row = 1;
        for (Dish dish : Dish.menu()) {
            CheckBox box = new CheckBox(dish.name());
            box.setId("dish" + row);
            Label price = new Label(Money.format(dish.price()));
            GridPane.setHalignment(price, HPos.RIGHT);
            Spinner<Integer> quantity = new Spinner<>(1, 20, 1);
            quantity.setId("qty" + row);
            quantity.setPrefWidth(80);
            quantity.setDisable(true);
            box.setOnAction(e -> {
                quantity.setDisable(!box.isSelected());
                quantity.getValueFactory().setValue(1);
            });
            rows.put(box, quantity);
            dishes.put(box, dish);
            grid.addRow(row++, box, price, quantity);
        }

        Button checkout = new Button("Оформить заказ");
        checkout.setId("checkout");
        checkout.setDefaultButton(true);
        checkout.setOnAction(e -> checkout());

        getChildren().addAll(title, grid, checkout);
    }

    public Order order() {
        Order order = new Order();
        rows.forEach((box, quantity) -> {
            if (box.isSelected()) {
                order.add(dishes.get(box), quantity.getValue());
            }
        });
        return order;
    }

    private void checkout() {
        Order order = order();
        if (order.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Выберите хотя бы одно блюдо.");
            alert.setHeaderText(null);
            alert.setTitle("Заказ");
            alert.initOwner(getScene().getWindow());
            alert.showAndWait();
            return;
        }
        Stage receipt = new Stage();
        receipt.setTitle("Чек");
        receipt.initOwner(getScene().getWindow());
        receipt.initModality(Modality.WINDOW_MODAL);
        receipt.setResizable(false);
        receipt.setScene(new Scene(new ReceiptView(order)));
        receipt.showAndWait();
    }

    private static Label header(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-weight: bold;");
        return label;
    }
}
