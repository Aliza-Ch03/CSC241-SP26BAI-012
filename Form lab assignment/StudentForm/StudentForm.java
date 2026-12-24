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

public class StudentForm extends Application {

    @Override
    public void start(Stage stage) {
        // --- Form 1: Entry Form ---
        Label heading1 = new Label("Enter Student Marks");
        heading1.setFont(Font.font("System", FontWeight.BOLD, 18));

        GridPane formGrid = new GridPane();
        formGrid.setAlignment(Pos.CENTER);
        formGrid.setHgap(15);
        formGrid.setVgap(15);

        Label regNoLabel = new Label("Registration No.:");
        TextField regNoField = new TextField();

        Label subjectLabel = new Label("Subject:");
        TextField subjectField = new TextField();

        Label marksLabel = new Label("Marks:");
        TextField marksField = new TextField();

        Button saveButton = new Button("Save");
        Button exitButton = new Button("Exit");

        HBox formButtonBox = new HBox(10);
        formButtonBox.setAlignment(Pos.CENTER_RIGHT);
        formButtonBox.getChildren().addAll(saveButton, exitButton);

        formGrid.add(regNoLabel, 0, 0);
        formGrid.add(regNoField, 1, 0);

        formGrid.add(subjectLabel, 0, 1);
        formGrid.add(subjectField, 1, 1);

        formGrid.add(marksLabel, 0, 2);
        formGrid.add(marksField, 1, 2);

        formGrid.add(formButtonBox, 1, 3);

        VBox formRoot = new VBox(15, heading1, formGrid);
        formRoot.setAlignment(Pos.CENTER);
        formRoot.setPadding(new Insets(25));

        Scene formScene = new Scene(formRoot, 400, 300);

        // --- Form 2: Details Form ---
        Label heading2 = new Label("Saved Record Details");
        heading2.setFont(Font.font("System", FontWeight.BOLD, 18));

        GridPane detailsGrid = new GridPane();
        detailsGrid.setAlignment(Pos.CENTER);
        detailsGrid.setHgap(15);
        detailsGrid.setVgap(15);

        Label regDisplayTitle = new Label("Registration No.:");
        Label regDisplayValue = new Label();

        Label subjectDisplayTitle = new Label("Subject:");
        Label subjectDisplayValue = new Label();

        Label marksDisplayTitle = new Label("Marks:");
        Label marksDisplayValue = new Label();

        Button backButton = new Button("Back");

        HBox detailsButtonBox = new HBox(10);
        detailsButtonBox.setAlignment(Pos.CENTER_RIGHT);
        detailsButtonBox.getChildren().add(backButton);

        detailsGrid.add(regDisplayTitle, 0, 0);
        detailsGrid.add(regDisplayValue, 1, 0);

        detailsGrid.add(subjectDisplayTitle, 0, 1);
        detailsGrid.add(subjectDisplayValue, 1, 1);

        detailsGrid.add(marksDisplayTitle, 0, 2);
        detailsGrid.add(marksDisplayValue, 1, 2);

        detailsGrid.add(detailsButtonBox, 1, 3);

        VBox detailsRoot = new VBox(15, heading2, detailsGrid);
        detailsRoot.setAlignment(Pos.CENTER);
        detailsRoot.setPadding(new Insets(25));

        Scene detailsScene = new Scene(detailsRoot, 400, 300);

        // --- Button Actions ---
        saveButton.setOnAction(e -> {
            regDisplayValue.setText(regNoField.getText());
            subjectDisplayValue.setText(subjectField.getText());
            marksDisplayValue.setText(marksField.getText());

            stage.setTitle("Details Form");
            stage.setScene(detailsScene);
        });

        exitButton.setOnAction(e -> stage.close());

        backButton.setOnAction(e -> {
            stage.setTitle("Student Form");
            stage.setScene(formScene);
        });

        stage.setTitle("Student Form");
        stage.setScene(formScene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}