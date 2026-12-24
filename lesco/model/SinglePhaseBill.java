package lesco.model;

public class SinglePhaseBill extends AbstractMeterBill{
         
     public SinglePhaseBill(ConsumerAccount account, int unitsConsumed,double unitRate){
          super(account, unitsConsumed, unitRate);
}
 
    @Override
    public double calculateSurcharge(){
             return getUnitsConsumed() > 300 ? 0.10 * calculateEnergyCost() : 0.00;
   }
}
