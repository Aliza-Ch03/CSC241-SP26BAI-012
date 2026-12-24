import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
  
public class LescoBillingApp extends Application{
        private String savedName = "";                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  
        private String savedMeter = "";
        private String savedType = "";
 
     @Override
    
       public void start(Stage stage){
       stage.setTitle("LESCO Meter Reading & Billing System");
       TextField nameField = new TextField();
       nameField.setPromptText("Enter Consumer Name");
    
       TextField meterField = new TextField();
       meterField.setPromptText("Enter meter number");
   
       TextField typeField = new TextField();
       typeField.setPromptText("Enter meter type");
 
       Label form1Error = new Label();
       form1Error.setStyle("-fx-text-fill: red;");
      
       Button nextBtn = new Button("Next");
     
       VBox form1Box = new VBox(8,
                       new Label("Consumer Name"),nameField,
                       new Label("Reference Number"),meterField,
                       new Label("Meter Type"),typeField,
                       form1Error,
                       nextBtn
);
      form1Box.setPadding(new Insets(20));
      Scene form1Scene = new Scene(form1Box, 360, 260);

      Label consumerName = new Label();
      Label meterNumber  = new Label();
      Label meterType    = new Label();
  
       VBox topBox = new VBox(4,
new Label("Meter Reading & Bill"),
           consumerName,
           meterNumber,
           meterType
);
 
       TextField unitField = new TextField();
       unitField.setPromptText("Enter units");
       TextField rateField = new TextField();
       rateField.setPromptText("Enter rate");
       
       Label form2Error = new Label();
       form2Error.setStyle("-fx-text-fill: red;");
       form2Error.setWrapText(true);
    
       Button calcBtn =  new Button("Calculate Bill");
       Button backBtn = new Button("Back");
       Button clearBtn = new Button("Clear");
       Button exitBtn = new Button("Exit");
  
       VBox leftCol = new VBox(7,
                      new Label("Unit Consumed (kwh)"),unitField,
                      new Label("Unit Rate (Rs.)"),rateField,
                      form2Error,
                      new HBox(8, calcBtn, backBtn),
                      new HBox(8, clearBtn, exitBtn)
);
      leftCol.setPrefWidth(260);
 
      Label sumType = new Label("Meter type: -");
      Label sumConsumed = new Label("Units consumed: -");
      Label sumRate = new Label("Unit rate: -");
      Label sumCost = new Label("Energy cost: -");
      Label sumSurcharge = new Label("Surcharge: -");
      Label sumTotal = new Label("Total payable bill: -");
      
      VBox rightCol =new VBox(7,
           new Label("Billing Summary"),
              sumType,sumConsumed,sumRate,sumCost,sumSurcharge,sumTotal
);
       rightCol.setPrefWidth(240);
  
      VBox form2Box = new VBox(12, topBox, new HBox(20, leftCol, rightCol));
       form2Box.setPadding(new Insets(20));
       Scene form2Scene = new Scene(form2Box, 580, 360);
       nextBtn.setOnAction(e->{
          String name = nameField.getText().trim();
          String meter = meterField.getText().trim();
          String type = typeField.getText().trim();
  
      if (name.isEmpty() || meter.isEmpty() || type.isEmpty()){
           form1Error.setText("Please enter Consumer name , reference number and meter type.");
      }else {
          savedName = name;
          savedMeter = meter;
          savedType = type;
          form1Error.setText("");
           consumerName.setText("Consumer Name:" + savedName);
           meterNumber.setText("Meter Number:" + savedMeter);
           meterType.setText("Meter Type:" +  savedType);
          stage.setScene(form2Scene);
}
});
         calcBtn.setOnAction(e ->{
         String unitText =  unitField.getText().trim();
         String rateText =  rateField.getText().trim();
         int meterNo;
            try {
                meterNo = Integer.parseInt(savedMeter);             
            } catch (NumberFormatException ex) {
                form2Error.setText("Meter number must be a valid whole number.");
                resetSummary(sumType, sumConsumed, sumRate, sumCost, sumSurcharge, sumTotal);
                return;
            }

      
        int unit;
        try{
            unit = Integer.parseInt(unitText);
         }catch (NumberFormatException ex){
          form2Error.setText("unit must be in whole number");
          resetSummary(sumType, sumConsumed, sumRate, sumCost, sumSurcharge, sumTotal);
                return;   
}
         if( unit <=0 ){
           form2Error.setText("Unit must be greater than 0");
           resetSummary(sumType, sumConsumed, sumRate, sumCost, sumSurcharge, sumTotal);
        return;
}
       double rate;
       try{
           rate = Double.parseDouble(rateText);
      } catch(NumberFormatException ex){
           form2Error.setText("Rate must be valid Number");
           resetSummary(sumType, sumConsumed, sumRate, sumCost, sumSurcharge, sumTotal);
        return;
}
         if(!Double.isFinite(rate) || rate <= 0 ){
            form2Error.setText("Unit rate must be positive number");
            resetSummary(sumType, sumConsumed, sumRate, sumCost, sumSurcharge, sumTotal);
        return;
}
      form2Error.setText("");
          MeterBill meterBill = new MeterBill(savedName,meterNo,savedType,unit,rate);
         sumType.setText("Meter type: " + meterBill.getMeterType());
         sumConsumed.setText("Unit consumed:" + meterBill.getUnitsConsumed());
         sumRate.setText("Unit rate: Rs. " + meterBill.getUnitRate());
         sumCost.setText("Energy cost: Rs. " + String.format("%.2f",meterBill.calculateEnergyCost()));
         sumSurcharge.setText("Surcharge: Rs. " + String.format("%.2f",meterBill.calculateSurcharge()));
         sumTotal.setText("Total payable Bill: Rs. " + String.format("%.2f",meterBill.calculateTotalBill()));
});
        backBtn.setOnAction(e->{
         nameField.setText(savedName);
         meterField.setText(savedMeter);
         typeField.setText(savedType);
         form1Error.setText("");
         stage.setScene(form1Scene);
 });
         clearBtn.setOnAction(e->{
          unitField.clear();
          rateField.clear();
          form2Error.setText("");
          resetSummary(sumType, sumConsumed, sumRate, sumCost, sumSurcharge, sumTotal);
        });

         exitBtn.setOnAction(e-> Platform.exit());
          stage.setScene(form1Scene);
          stage.show();
}
   private void resetSummary(Label sumType, Label sumConsumed, Label sumRate, Label sumCost, Label sumSurcharge, Label sumTotal) {
        sumType.setText("Meter type: -");
        sumConsumed.setText("Units consumed: -");
        sumRate.setText("Unit rate: -");
        sumCost.setText("Energy cost: -");
        sumSurcharge.setText("Surcharge: -");
        sumTotal.setText("Total payable bill: -");
    }
         public static void main(String[] args){
           launch(args);
}
}
           

                       
                      
       
       