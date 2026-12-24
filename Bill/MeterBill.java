public class MeterBill{
        private String consumerName;
        private int meterNumber;
        private String meterType;
        private int unitsConsumed;
        private double unitRate;
  
        public MeterBill(String consumerName,int meterNumber,String
meterType,int unitsConsumed,double unitRate){
        this.consumerName = consumerName;
        this.meterNumber = meterNumber;
        this.meterType = meterType;
        this.unitsConsumed = unitsConsumed;
        this.unitRate = unitRate;
}
        public String getConsumerName(){
          return consumerName;
    }
        public int getMeterNumber(){
           return meterNumber;
    }
        public String getMeterType(){
           return meterType;
    }
        public int getUnitsConsumed(){
           return unitsConsumed;
    }
        public double getUnitRate(){
           return unitRate;
    }
        public double calculateEnergyCost(){
            return unitsConsumed * unitRate;
    }
        public double calculateSurcharge(){
          double energyCost = calculateEnergyCost();
         if ( unitsConsumed > 300){
           return 0.10 * energyCost;
          }
         return 0.00;
   }
        public double calculateTotalBill(){
          return calculateEnergyCost() + calculateSurcharge();
   }
    @Override
     public String toString(){
         return "Name: " + consumerName
         + ",MeterNo. : "  + meterNumber
         + ",MeterType : " + meterType
         + ",UnitsConsumed: " + unitsConsumed
         + ",UnitRate: " + String.format("%.2f",unitRate)
         + ",EnergyCost: " + String.format("%.2f",calculateEnergyCost())
         + ",Surcharge:  " + String.format("%.2f",calculateSurcharge())
         + ",TotalBill: " + String.format("%.2f",calculateTotalBill());
}
}