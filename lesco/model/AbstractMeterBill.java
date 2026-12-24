package lesco.model;

public abstract class AbstractMeterBill implements Billable{
         private final ConsumerAccount account;
         private final int unitsConsumed;
         private final double unitRate;
       
       protected AbstractMeterBill(ConsumerAccount account,int unitsConsumed,double unitRate){
       this.account = account;
       this.unitsConsumed = unitsConsumed;
       this.unitRate = unitRate;
}
          public ConsumerAccount getAccount(){
               return account;
}
          public int getUnitsConsumed(){
               return unitsConsumed;
}
          public double getUnitRate(){
               return unitRate;
}
          
          @Override 
          public double calculateEnergyCost(){
            return unitsConsumed * unitRate;
    }
          @Override
        public double calculateSurcharge(){
          double energyCost = calculateEnergyCost();
         if ( unitsConsumed > 300){
           return 0.10 * energyCost;
          }
         return 0.00;
   }
         @Override
        public double calculateTotalBill(){
          return calculateEnergyCost() + calculateSurcharge();
   }
        protected String formatMoney(double amount){
              return String.format("%,.2f",amount);
  }
        protected String formatMoney(double amount, String prefix) {
        return prefix + String.format("%,.2f", amount);
    }
         @Override
         public String toString(){
              return "Name: " + account.getConsumerName()
                      + ", MeterNo. : " + account.getMeterNumber()
                      + ", MeterType: " + account.getMeterType()
                + ", UnitsConsumed: " + unitsConsumed
                + ", UnitRate: " + formatMoney(unitRate, "Rs. ")
                + ", EnergyCost: " + formatMoney(calculateEnergyCost(), "Rs. ")
                + ", Surcharge: " + formatMoney(calculateSurcharge(), "Rs. ")
                + ", TotalBill: " + formatMoney(calculateTotalBill(), "Rs. ");
    }
}
