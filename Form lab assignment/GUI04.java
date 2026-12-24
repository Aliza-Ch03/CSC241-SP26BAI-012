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

public class GUI04 extends Application {

    private Stage primaryStage;
    private Scene formScene;
    private Scene detailsScene;

    // Labels on the second form to display submitted data
    private Label regNoValueLabel;
    private Label subjectValueLabel;
    private Label marksValueLabel;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Student Marks Entry");

        this.formScene = createEntryFormScene();
        this.detailsScene = createDetailsScene();

        primaryStage.setScene(formScene);
        primaryStage.show();
    }

    private Scene createEntryFormScene() {
        Label titleLabel = new Label("Enter Student Marks");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 18));

        TextField regNoField = new TextField();
        regNoField.setPromptText("e.g., REG-2026-001");

        TextField subjectField = new TextField();
        subjectField.setPromptText("e.g., Data Structures");

        TextField marksField = new TextField();
        marksField.setPromptText("e.g., 88");

        Label statusLabel = new Label();
        statusLabel.setStyle("-fx-text-fill: #c62828;");

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.add(new Label("Registration No.:"), 0, 0);
        grid.add(regNoField, 1, 0);
        grid.add(new Label("Subject:"), 0, 1);
        grid.add(subjectField, 1, 1);
        grid.add(new Label("Marks:"), 0, 2);
        grid.add(marksField, 1, 2);

        Button saveButton = new Button("Save");
        saveButton.setDefaultButton(true);

        Button exitButton = new Button("Exit");
        exitButton.setOnAction(e -> primaryStage.close());

        saveButton.setOnAction(e -> {
            String regNo = regNoField.getText().trim();
            String subject = subjectField.getText().trim();
            String marksText = marksField.getText().trim();

            if (regNo.isEmpty() || subject.isEmpty() || marksText.isEmpty()) {
                statusLabel.setText("Please fill in all fields before saving.");
                return;
            }

            try {
                double marks = Double.parseDouble(marksText);
                if (marks < 0) {
                    statusLabel.setText("Marks cannot be negative.");
                    return;
                }

                statusLabel.setText("");
                regNoValueLabel.setText(regNo);
                subjectValueLabel.setText(subject);
                marksValueLabel.setText(marksText);

                primaryStage.setTitle("Submitted Details");
                primaryStage.setScene(detailsScene);
            } catch (NumberFormatException ex) {
                statusLabel.setText("Please enter valid numeric marks.");
            }
        });

        HBox buttonBar = new HBox(12, saveButton, exitButton);
        buttonBar.setAlignment(Pos.CENTER_RIGHT);

        VBox root = new VBox(16, titleLabel, grid, statusLabel, buttonBar);
        root.setPadding(new Insets(24));
        root.setPrefWidth(420);

        return new Scene(root);
    }

    private Scene createDetailsScene() {
        Label titleLabel = new Label("Saved Record Details");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 18));

        regNoValueLabel = new Label();
        subjectValueLabel = new Label();
        marksValueLabel = new Label();

        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(12);
        detailsGrid.setVgap(12);

        Label regHeading = new Label("Registration No.:");
        regHeading.setFont(Font.font("System", FontWeight.BOLD, 13));
        Label subHeading = new Label("Subject:");
        subHeading.setFont(Font.font("System", FontWeight.BOLD, 13));
        Label marksHeading = new Label("Marks:");
        marksHeading.setFont(Font.font("System", FontWeight.BOLD, 13));

        detailsGrid.add(regHeading, 0, 0);
        detailsGrid.add(regNoValueLabel, 1, 0);
        detailsGrid.add(subHeading, 0, 1);
        detailsGrid.add(subjectValueLabel, 1, 1);
        detailsGrid.add(marksHeading, 0, 2);
        detailsGrid.add(marksValueLabel, 1, 2);

        Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            primaryStage.setTitle("Student Marks Entry");
            primaryStage.setScene(formScene);
        });

        HBox buttonBar = new HBox(backButton);
        buttonBar.setAlignment(Pos.CENTER_RIGHT);

        VBox root = new VBox(18, titleLabel, detailsGrid, buttonBar);
        root.setPadding(new Insets(24));
        root.setPrefWidth(420);

        return new Scene(root);
    }

    public static void main(String[] args) {
        launch(args);
    }
}