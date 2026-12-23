package visibility;

import java.time.LocalDate;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class VisibilityPane extends GridPane {

    private int row;

    public VisibilityPane() {
        setHgap(24);
        setVgap(14);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER_LEFT);

        Label label = new Label("Текстовая надпись");
        label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField field = new TextField();
        field.setPromptText("Поле ввода");

        Button button = new Button("Кнопка");

        Slider slider = new Slider(0, 100, 40);
        slider.setShowTickMarks(true);
        slider.setShowTickLabels(true);
        slider.setMajorTickUnit(25);

        DatePicker date = new DatePicker(LocalDate.now());

        Circle circle = new Circle(22, Color.CORNFLOWERBLUE);

        addRow("label", "Надпись", label);
        addRow("field", "Поле ввода", field);
        addRow("button", "Кнопка", button);
        addRow("slider", "Ползунок", slider);
        addRow("date", "Выбор даты", date);
        addRow("circle", "Круг", circle);
    }

    private void addRow(String id, String title, Node widget) {
        CheckBox box = new CheckBox(title);
        box.setId(id);
        box.setSelected(true);
        box.setOnAction(e -> widget.setVisible(box.isSelected()));
        addRow(row++, box, widget);
    }
}
