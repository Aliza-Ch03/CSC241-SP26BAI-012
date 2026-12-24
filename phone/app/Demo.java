package phone.app;
import phone.catalog.*;
import phone.device.*;
 
public class Demo{
    public static void main(String[] args){
    Battery battery = new Battery(30,40);
    Phone phone = new Phone(battery,3);
    App chat = new App("Chat",2);
    App maps = new App ("Maps",3);
    StudyApp notes = new StudyApp("Notes",8);
    FocusStudyApp tutor = new FocusStudyApp("Tutor",10,3);
    
    System.out.println("Spare battery: " + new Battery(8).getLevel());
    System.out.println("Default rate: " + new App("Music").getDrainRate());
    System.out.println("Study rate: " + notes.getDrainRate());
    System.out.println("Focus rate: " + tutor.getDrainRate());
    System.out.println("Goal Battery: " + tutor.goalBattery());
    FocusStudyApp timer= new FocusStudyApp("Timer",2,7,4);
    System.out.println("Custom Focus:" + timer.getDrainRate() + "/" + timer.nextBlockMinutes());
    System.out.println("Fist blck:" + tutor.nextBlockMinutes());
    System.out.println("Blocks needed:" + tutor.blocksNeeded());

   System.out.println("Install:" + phone.install(chat) + "," + phone.install(maps)+ "," phone.install(tutor);

    System.out.println("Extra install:" + phone.install(new App("Music")));
    phone.printApps();
    
    System.out.println(phone.use("Chat",6));
    System.out.println(phone.use("Maps",5));
    System.out.println(phone.use("Tutor",4));
    battery.change(8);
    System.out.println("After charge: " + battery.getLevel());
    System.out.println(phone.use("Maps",4));
    System.out.println("Battery: " + phone.getBatteryLevel());
    System.out.println("Tutor remaining:" + tutor.remainingGoal());
    System.out.println("Next Block: " + tutor.nextBlockMinutes);
    System.out.println("Blocks needed now:" + tutor.blocksNeeded);
    System.out.println(phone.blockHighestDrain());
    System.out.println(phone.use("Chat",1));
    System.out.println(phone.use("Tutor",2));
    System.out.println(phone.blockHighestDrain());
    System.out.println(phone.use("Maps",1));
    System.out.println(phone.blockHighestDrain());
    System.out.println(phone.blockHighestDrain();
    phone.printUsage();
    System.out.println("Sessions:" + App.getSuccessfulSessions());
    System.out.println("Remaining:" + battery.getLevel()):
 }
}

    




     
