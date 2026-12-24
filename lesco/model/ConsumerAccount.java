package lesco.model;

public class ConsumerAccount{
       private final String consumerName;
       private final int meterNumber;
       private final String meterType;
 
      public ConsumerAccount(String consumerName, int meterNumber, String meterType){
         this.consumerName = consumerName;
         this.meterNumber = meterNumber;
         this.meterType = meterType;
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
}