package parking.app;
import parking.core.*;
import parking.student.*;
import parking.office.*;
  
public class Demo{
  public static void main(String[] args){
   ParkingOffice office = new ParkingOffice();
   ParkingZone shared = new ParkingZone("Block A");
   office.addZone(shared);
   office.addZone(new ParkingZone("Staff",2));
   System.out.println("Registered zones:");
   office.printZones();
   
   ParkingPermit standard= new ParkingPermit(
    "LEA-101",office.getZone(0),12,10,2026);
     StudentPermit student = new StudentPermit("LEB-202",office.getZone(1),13,10,2026,"BCS");
     ReservedStudentPermit reserved = new ReservedStudentPermit("LEC-303",office.getZone(1),14,10,2026,"BCS",12);
     standard.printBasic();
     System.out.println("Fee: Rs. " + standard.standardFee());
     System.out.println("--");

     student.printStudent();
     System.out.println("Fee: Rs. " + student.studentFee());
     System.out.println("--");

     reserved.printReserved();
     System.out.println("Fee: Rs. " + reserved.reservedFee());
     System.out.println("Verification: " + reserved.verificationCode());
     System.out.println("--");

     System.out.println("Total permits: " + ParkingPermit.getIssuedCount());
     
     shared.setName("Block B");
     System.out.println("After zone rename:");
     standard.printBasic();
     }
}