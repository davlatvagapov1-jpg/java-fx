package swapper;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public class SwapperPane extends HBox {

    private final WordSwapper swapper = new WordSwapper();
    private final TextField left = new TextField();
    private final TextField right = new TextField();
    private final Button button = new Button(swapper.arrow());

    public SwapperPane() {
        super(12);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER);

        left.setId("left");
        right.setId("right");
        button.setId("swap");
        left.setPromptText("Первое поле");
        right.setPromptText("Второе поле");
        left.setPrefColumnCount(14);
        right.setPrefColumnCount(14);
        button.setMinWidth(56);
        button.setStyle("-fx-font-size: 18px;");
        button.setOnAction(e -> swap());

        getChildren().addAll(left, button, right);
    }

    private void swap() {
        swapper.setLeft(left.getText());
        swapper.setRight(right.getText());
        swapper.swap();
        left.setText(swapper.getLeft());
        right.setText(swapper.getRight());
        button.setText(swapper.arrow());
    }
}
