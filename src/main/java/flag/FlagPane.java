package flag;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class FlagPane extends VBox {

    private static final String[] STRIPES = {"Верхняя полоса", "Средняя полоса", "Нижняя полоса"};

    private final ToggleGroup[] groups = new ToggleGroup[TextFlag.STRIPES];
    private final Label result = new Label();

    public FlagPane() {
        super(16);
        setPadding(new Insets(20));

        HBox columns = new HBox(32);
        for (int i = 0; i < TextFlag.STRIPES; i++) {
            groups[i] = new ToggleGroup();
            VBox column = new VBox(8);
            Label title = new Label(STRIPES[i]);
            title.setStyle("-fx-font-weight: bold;");
            column.getChildren().add(title);
            for (FlagColor color : FlagColor.values()) {
                RadioButton radio = new RadioButton(color.title());
                radio.setId("s" + i + "_" + color.name().toLowerCase());
                radio.setUserData(color);
                radio.setToggleGroup(groups[i]);
                column.getChildren().add(radio);
            }
            columns.getChildren().add(column);
        }

        Button draw = new Button("Нарисовать");
        draw.setId("draw");
        draw.setDefaultButton(true);
        draw.setOnAction(e -> draw());

        result.setId("result");
        result.setStyle("-fx-font-size: 16px;");
        result.setMinHeight(24);

        getChildren().addAll(columns, draw, result);
    }

    private void draw() {
        FlagColor[] colors = new FlagColor[TextFlag.STRIPES];
        for (int i = 0; i < colors.length; i++) {
            Toggle selected = groups[i].getSelectedToggle();
            if (selected == null) {
                result.setText("Выберите цвет для полосы: " + STRIPES[i].toLowerCase());
                return;
            }
            colors[i] = (FlagColor) selected.getUserData();
        }
        result.setText(TextFlag.message(colors));
    }
}
