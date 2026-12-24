import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class GUI07 extends Application {

    @Override
    public void start(Stage stage) {
        // --- First Form: Enter Student Marks ---
        Label title1 = new Label("Enter Student Marks");
        title1.setFont(Font.font("System", FontWeight.BOLD, 18));

        TextField regField = new TextField();

        TextField subField = new TextField();
        subField.setPromptText("e.g., Data Structures");

        TextField marksField = new TextField();
        marksField.setPromptText("e.g., 88");

        GridPane pane1 = new GridPane();
        pane1.setHgap(15);
        pane1.setVgap(15);
        pane1.add(new Label("Registration No.:"), 0, 0);
        pane1.add(regField, 1, 0);
        pane1.add(new Label("Subject:"), 0, 1);
        pane1.add(subField, 1, 1);
        pane1.add(new Label("Marks:"), 0, 2);
        pane1.add(marksField, 1, 2);

        Button saveBtn = new Button("Save");
        saveBtn.setDefaultButton(true);

        Button exitBtn = new Button("Exit");

        HBox buttons1 = new HBox(10, saveBtn, exitBtn);
        buttons1.setAlignment(Pos.CENTER_RIGHT);

        VBox root1 = new VBox(18, title1, pane1, buttons1);
        root1.setPadding(new Insets(25));

        Scene scene1 = new Scene(root1, 520, 320);

        // --- Second Form: Saved Details ---
        Label title2 = new Label("Saved Record Details");
        title2.setFont(Font.font("System", FontWeight.BOLD, 18));

        Label regOutput = new Label();
        Label subOutput = new Label();
        Label marksOutput = new Label();

        GridPane pane2 = new GridPane();
        pane2.setHgap(15);
        pane2.setVgap(15);
        pane2.add(new Label("Registration No.:"), 0, 0);
        pane2.add(regOutput, 1, 0);
        pane2.add(new Label("Subject:"), 0, 1);
        pane2.add(subOutput, 1, 1);
        pane2.add(new Label("Marks:"), 0, 2);
        pane2.add(marksOutput, 1, 2);

        Button backBtn = new Button("Back");

        HBox buttons2 = new HBox(10, backBtn);
        buttons2.setAlignment(Pos.CENTER_RIGHT);

        VBox root2 = new VBox(18, title2, pane2, buttons2);
        root2.setPadding(new Insets(25));

        Scene scene2 = new Scene(root2, 520, 320);

        // --- Button Actions ---
        saveBtn.setOnAction(e -> {
            regOutput.setText(regField.getText());
            subOutput.setText(subField.getText());
            marksOutput.setText(marksField.getText());
            stage.setTitle("Submitted Details");
            stage.setScene(scene2);
        });

        exitBtn.setOnAction(e -> stage.close());

        backBtn.setOnAction(e -> {
            stage.setTitle("Student Marks Entry");
            stage.setScene(scene1);
        });

        // --- Show Window ---
        stage.setTitle("Student Marks Entry");
        stage.setScene(scene1);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}