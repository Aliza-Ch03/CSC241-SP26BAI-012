package phone.catalog;
import phone.device.*;

public class App{
    private String name;
    protected int drainPerMinute;
    private int minutesUsed;
    private boolean disabled;
    private static int successfulSessions;
       
   public App(String name){
    this.name = name;
}
   public App(String name,int rate){
   this.name = name;
   this.rate = rate;
}
   public String getName(){
   return name;
}
   public int getDrainRate(){
   return DrainRate;
}
   public int getMinutesUsed(){
   return MinutesUsed;
}
   public boolean isDisabled(){
}
   public void record(int minutes){
 }
   public void disable(){

}
   public int totalDrain(){
   return totalDrain;
}
   public  static int getSuccessfulSessions(){
   return SuccessfullSessions;
}



