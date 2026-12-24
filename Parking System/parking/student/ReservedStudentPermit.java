package parking.student;
import parking.core.ParkingZone;
public class ReservedStudentPermit extends StudentPermit{
          private  int slotNo;
        
       public ReservedStudentPermit(String plateNo,ParkingZone zone,int d,int m,int y,String department,int slot){
       super(plateNo,zone,d,m,y,department);
       this.slotNo = slotNo;
}

      public int reservedFee(){
      return 800;
}
   
      public void printReserved(){
        printStudent();
        System.out.println("Reserved slot:" + slotNo);
}
 
    public String verificationCode(){
      int check = (permitId + slotNo) % 10;
      return department + "-" + permitId + "-S" + slotNo + "-" + check;
}
}
         