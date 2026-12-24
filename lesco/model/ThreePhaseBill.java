package lesco.model;

public class ThreePhaseBill extends AbstractMeterBill{
         
     public ThreePhaseBill(ConsumerAccount account, int unitsConsumed,double unitRate){
          super(account, unitsConsumed, unitRate);
}
 
    @Override
    public double calculateSurcharge(){
             return getUnitsConsumed() > 300 ? 0.15 * calculateEnergyCost() : 0.00;
   }
}
