package restaurant;

import java.util.function.Function;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ReceiptView extends VBox {

    private static final double ROW = 28;

    public ReceiptView(Order order) {
        super(12);
        setPadding(new Insets(20));

        Label title = new Label("Ваш заказ");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TableView<OrderLine> table = new TableView<>(FXCollections.observableArrayList(order.lines()));
        table.getColumns().add(column("Блюдо", 220, line -> line.dish().name()));
        table.getColumns().add(column("Цена", 90, line -> Money.format(line.dish().price())));
        table.getColumns().add(column("Кол-во", 70, line -> String.valueOf(line.quantity())));
        table.getColumns().add(column("Стоимость", 110, line -> Money.format(line.cost())));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setFixedCellSize(ROW);
        table.setPrefHeight(ROW * order.lines().size() + 29);
        table.setPrefWidth(500);

        Label total = new Label("Итого: " + Money.format(order.total()));
        total.setId("total");
        total.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Button close = new Button("Закрыть");
        close.setCancelButton(true);
        close.setOnAction(e -> getScene().getWindow().hide());

        HBox bottom = new HBox(total);
        bottom.setAlignment(Pos.CENTER_RIGHT);
        HBox buttons = new HBox(close);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        getChildren().addAll(title, table, bottom, buttons);
    }

    private static TableColumn<OrderLine, String> column(String title, double width,
                                                        Function<OrderLine, String> value) {
        TableColumn<OrderLine, String> column = new TableColumn<>(title);
        column.setPrefWidth(width);
        column.setSortable(false);
        column.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(value.apply(c.getValue())));
        return column;
    }
}
