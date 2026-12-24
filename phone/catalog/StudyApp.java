package phone.catalog;
import phone.device.PowerCell;
import phone.catalog.App;
public class StudyApp extends App{

     protected int goalMinutes;
    
     public StudyApp(String name, int goalMinutes){
     super(String name);
     this.goalMinutes= goalMinutes;
}
    public StudyApp(String name,int rate, int goalMinutes){
     super(String name,int rate);
     this.goalMinutes= goalMinutes;
}
    public int remianingGoal(){
    return remainingGoal;
}
    public int goalBattery(){
    return goalBattery;
}
