import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class EquipmentRentalApp extends Application{
     private String savedName = "";
     private String savedReg = "";

   @Override
        public void start(Stage stage) {
        stage.setTitle("Campus Equipment Rental System");
        TextField nameField = new TextField();
        nameField.setPromptText ("Enter student name");
       
         
        TextField regField = new TextField();
        regField.setPromptText("Enter registration number");

        Label form1Error = new Label();
        form1Error.setStyle("-fx-text-fill: red;");

        Button nextBtn = new Button("Next");
       
        VBox form1Box = new VBox(8,
                new Label("Student Details"),
                new Label("Student Name"), nameField,
                new Label("Registration Number"), regField,
                form1Error,
                nextBtn
        );
       form1Box.setPadding(new Insets(20));
       Scene form1Scene = new Scene(form1Box, 360, 260);
      
       Lable studentInfo = new Label();
       Label regInfo = new Label();
       VBox topBox = new VBox(3, new Label("Rental Details"), studentInfo, regInfo);
     
        TextField equipField = new TextField();
        equipField.setPromptText("Enter equipment");
        TextField rateField = new TextField();
        rateField.setPromptText("Enter rate");
        TextField daysField = new TextField();
        daysField.setPromptText("Enter days");
        
        Label form2Error = new Label();
        form2Error.setStyle("-fx-text-fill: red;");
        form2Error.setWrapText(true);
     
        Button calcBtn = new Button("Calculate Rental");
        Button backBtn = new Button("Back");
        Button clearBtn = new Button("Clear");
        Button exitBtn = new Button("Exit");
   
        VBox leftCol = new VBox(7,
                new Label("Equipment Name"), equipField,
                new Label("Daily Rate (Rs.)"), rateField,
                new Label("Rental Days"), daysField,
                form2Error,
                new HBox(8, calcBtn, backBtn),
                new HBox(8, clearBtn, exitBtn)
        );
       leftCol.setPrefWiDTH(260);
      
       Label sumEquip = new Label("Equipment: -");
       Label sumDays = new Label ("Rental Days: -");
       Label sumRate = new Label ("Daily Rate: -");
       Label sumSubtotal = new Label ("Subtotal: -");
       Label sumDiscount = new Label ("Discount: -");
       Label sumTotal = new Label("Final Amount: -");
   
       VBox rightCol = new VBox(7,
              new Label("Rental Summary"),
                sumEquip, sumDays, sumRate, sumSubtotal,
sumDiscount,sumTotal );
        rightCol.setPrefWidth(240);

        VBox form2Box = new VBox(12, topBox, new HBox(20, leftCol, rightCol));
        form2Box.setPadding(new Insets(20));
        Scene form2Scene = new Scene(form2Box, 580, 380);
        nextBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String reg = regField.getText().trim();

        iif (name.isEmpty() || reg.isEmpty()) {
                form1Error.setText("Please enter both Student Name and Registration Number.");
            } else {
                savedName = name;
                savedReg = reg;
                form1Error.setText("");
                studentInfo.setText("Student Name: " + savedName);
                regInfo.setText("Registration Number: " + savedReg);
                stage.setScene(form2Scene);
            }
        });
          calcBtn.setOnAction(e -> {
            String equip = equipField.getText().trim();
            String rateText = rateField.getText().trim();
            String daysText = daysField.getText().trim();

           if (equip.isEmpty()){
             form2Error.setText("Equipment name cannot be blank.");
             sumEquip.setText("Equipment: -");
             sumDays.setText("Rental Days: -");
             sumRate.setText("Daily Rate: -");
             sumSubtotal.setText("Subtotal: -");
             sumDiscount.setText("Discount: -");
             sumTotal.setText("Final Amount: -");
             return;
}
         double rate;
         try{
           rate = Double.parseDouble(rateText);
        }catch(NumberFormatException ex){
             form2Error.setText("Daily rate must be a valid number.");
                sumEquip.setText("Equipment: -");
                sumDays.setText("Rental Days: -");
                sumRate.setText("Daily Rate: -");
                sumSubtotal.setText("Subtotal: -");
                sumDiscount.setText("Discount: -");
                sumTotal.setText("Final Amount: -");
                return;
            }
          if ((!Double.isFinite(rate) || rate <= 0) {
                form2Error.setText("Daily rate must be a positive number.");
               sumEquip.setText("Equipment: -");
                sumDays.setText("Rental Days: -");
                sumRate.setText("Daily Rate: -");
                sumSubtotal.setText("Subtotal: -");
                sumDiscount.setText("Discount: -");
                sumTotal.setText("Final Amount: -");
                return;
        }
         
        int days;
        try{
            days = Integer.parseInt(daysText);
        }catch (NumberFormatException ex){
         form2Error.setText("Rental days must be a whole number.");
         sumEquip.setText("Equipment: -");
         sumDays.setText("Rental Days: -");
         sumRate.setText("Daily Rate: -");
         sumSubtotal.setText("Subtotal: -");
         sumDiscount.setText("Discount: -");
         sumTotal.setText("Final Amount: -");
         return;
         }
        if (days <= 0) {
                form2Error.setText("Rental days must be greater than 0.");
                sumEquip.setText("Equipment: -");
                sumDays.setText("Rental Days: -");
                sumRate.setText("Daily Rate: -");
                sumSubtotal.setText("Subtotal: -");
                sumDiscount.setText("Discount: -");
                sumTotal.setText("Final Amount: -");
                return;
            }
        form2Error.setText("");
            Rental rental = new Rental(savedName, equip, days, rate);

            sumEquip.setText("Equipment: " + rental.getEquipmentName());
            sumDays.setText("Rental Days: " + rental.getRentalDays());
            sumRate.setText("Daily Rate: Rs. " + String.format("%.2f", rental.getDailyRate()));
            sumSubtotal.setText("Subtotal: Rs. " + String.format("%.2f", rental.calculateSubtotal()));
            sumDiscount.setText("Discount: Rs. " + String.format("%.2f", rental.calculateDiscount()));
            sumTotal.setText("Final Amount: Rs. " + String.format("%.2f", rental.calculateTotal()));
        });
       backBtn.setOnAction(e -> {
            nameField.setText(savedName);
            regField.setText(savedReg);
            form1Error.setText("");
            stage.setScene(form1Scene);
        });
      clearBtn.setOnAction(e -> {
            equipField.clear();
            rateField.clear();
            daysField.clear();
            form2Error.setText("");
            sumEquip.setText("Equipment: -");
            sumDays.setText("Rental Days: -");
            sumRate.setText("Daily Rate: -");
            sumSubtotal.setText("Subtotal: -");
            sumDiscount.setText("Discount: -");
            sumTotal.setText("Final Amount: -");
        }); 
       exitBtn.setOnAction(e -> Platform.exit());
       
       stage.setScene(form1Scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

  
        
       