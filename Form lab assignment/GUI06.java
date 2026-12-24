import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class GUI06 extends Application {

    @Override
    public void start(Stage stage) {
        // --- First Form: Input ---
        GridPane pane1 = new GridPane();
        pane1.setAlignment(Pos.CENTER);
        pane1.setHgap(10);
        pane1.setVgap(10);
        pane1.setPadding(new Insets(20));

        TextField regField = new TextField();
        TextField subField = new TextField();
        TextField marksField = new TextField();

        Button saveBtn = new Button("Save");
        Button exitBtn = new Button("Exit");

        HBox buttons1 = new HBox(10, saveBtn, exitBtn);
        buttons1.setAlignment(Pos.CENTER_RIGHT);

        pane1.add(new Label("Registration No.:"), 0, 0);
        pane1.add(regField, 1, 0);
        pane1.add(new Label("Subject:"), 0, 1);
        pane1.add(subField, 1, 1);
        pane1.add(new Label("Marks:"), 0, 2);
        pane1.add(marksField, 1, 2);
        pane1.add(buttons1, 1, 3);

        Scene scene1 = new Scene(pane1, 400, 250);

        // --- Second Form: Details ---
        GridPane pane2 = new GridPane();
        pane2.setAlignment(Pos.CENTER);
        pane2.setHgap(10);
        pane2.setVgap(10);
        pane2.setPadding(new Insets(20));

        Label regOutput = new Label();
        Label subOutput = new Label();
        Label marksOutput = new Label();

        Button backBtn = new Button("Back");

        pane2.add(new Label("Registration No.:"), 0, 0);
        pane2.add(regOutput, 1, 0);
        pane2.add(new Label("Subject:"), 0, 1);
        pane2.add(subOutput, 1, 1);
        pane2.add(new Label("Marks:"), 0, 2);
        pane2.add(marksOutput, 1, 2);
        pane2.add(backBtn, 1, 3);

        Scene scene2 = new Scene(pane2, 400, 250);

        // --- Button Clicks ---
        saveBtn.setOnAction(e -> {
            regOutput.setText(regField.getText());
            subOutput.setText(subField.getText());
            marksOutput.setText(marksField.getText());
            stage.setScene(scene2);
        });

        exitBtn.setOnAction(e -> stage.close());

        backBtn.setOnAction(e -> stage.setScene(scene1));

        // --- Start App ---
        stage.setTitle("Student Marks");
        stage.setScene(scene1);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}