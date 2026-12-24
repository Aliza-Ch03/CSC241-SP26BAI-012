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

public class GUI05 extends Application {

    @Override
    public void start(Stage stage) {
        // --- Form 1: Entry Form ---
        GridPane formGrid = new GridPane();
        formGrid.setAlignment(Pos.CENTER);
        formGrid.setHgap(15);
        formGrid.setVgap(15);
        formGrid.setPadding(new Insets(25));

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

        Scene formScene = new Scene(formGrid, 400, 300);

        // --- Form 2: Details Form ---
        GridPane detailsGrid = new GridPane();
        detailsGrid.setAlignment(Pos.CENTER);
        detailsGrid.setHgap(15);
        detailsGrid.setVgap(15);
        detailsGrid.setPadding(new Insets(25));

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

        Scene detailsScene = new Scene(detailsGrid, 400, 300);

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