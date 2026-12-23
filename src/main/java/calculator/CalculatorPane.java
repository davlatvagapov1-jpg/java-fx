package calculator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class CalculatorPane extends VBox {

    private static final double KEY = 64;
    private static final String DISPLAY = "-fx-font-size: 28px; -fx-background-color: #F4F4F4;"
            + " -fx-padding: 6 10 6 10; -fx-border-color: #CCCCCC;";
    private static final String ERROR = " -fx-font-size: 17px; -fx-text-fill: #C62828;";

    private final Calculator calculator = new Calculator();
    private final Label expression = new Label();
    private final Label display = new Label();

    public CalculatorPane() {
        super(10);
        setPadding(new Insets(16));

        expression.setId("expression");
        expression.setMaxWidth(Double.MAX_VALUE);
        expression.setAlignment(Pos.CENTER_RIGHT);
        expression.setStyle("-fx-font-size: 14px; -fx-text-fill: #666666;");
        expression.setMinHeight(20);

        display.setId("display");
        display.setMaxWidth(Double.MAX_VALUE);
        display.setMinHeight(52);
        display.setAlignment(Pos.CENTER_RIGHT);

        GridPane keys = new GridPane();
        keys.setHgap(6);
        keys.setVgap(6);
        keys.add(key("C", "clear", calculator::clear), 0, 0);
        keys.add(key("±", "sign", calculator::toggleSign), 1, 0);
        keys.add(key(Operation.DIVIDE), 2, 0);
        keys.add(key(Operation.MULTIPLY), 3, 0);
        int[][] layout = {{7, 8, 9}, {4, 5, 6}, {1, 2, 3}};
        for (int r = 0; r < layout.length; r++) {
            for (int c = 0; c < 3; c++) {
                int d = layout[r][c];
                keys.add(key(String.valueOf(d), "d" + d, () -> calculator.digit(d)), c, r + 1);
            }
        }
        keys.add(key(Operation.SUBTRACT), 3, 1);
        keys.add(key(Operation.ADD), 3, 2);
        Button zero = key("0", "d0", () -> calculator.digit(0));
        zero.setPrefWidth(KEY * 2 + 6);
        keys.add(zero, 0, 4, 2, 1);
        keys.add(key(",", "point", calculator::point), 2, 4);
        Button equals = key("=", "equals", calculator::equalsPressed);
        equals.setPrefHeight(KEY * 2 + 6);
        equals.setStyle(equals.getStyle() + " -fx-base: #4A90D9;");
        keys.add(equals, 3, 3, 1, 2);

        getChildren().addAll(expression, display, keys);
        refresh();
    }

    private Button key(Operation operation) {
        Button button = key(operation.symbol(), operation.name().toLowerCase(),
                () -> calculator.operation(operation));
        button.setStyle(button.getStyle() + " -fx-base: #E8E8E8;");
        return button;
    }

    private Button key(String text, String id, Runnable action) {
        Button button = new Button(text);
        button.setId(id);
        button.setPrefSize(KEY, KEY);
        button.setStyle("-fx-font-size: 20px;");
        button.setFocusTraversable(false);
        button.setOnAction(e -> {
            action.run();
            refresh();
        });
        return button;
    }

    private void refresh() {
        display.setText(calculator.display().replace('.', ','));
        expression.setText(calculator.expression().replace('.', ','));
        display.setStyle(calculator.hasError() ? DISPLAY + ERROR : DISPLAY);
    }
}
