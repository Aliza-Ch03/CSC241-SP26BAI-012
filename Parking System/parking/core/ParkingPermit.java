package parking.core;
public class ParkingPermit{
       private static int nextId = 501;
       protected int permitId;
       private String plateNo;
       private ParkingZone zone;
       private IssueDate issueDate;
       private static int issuedCount =0;


public ParkingPermit(String plateNo,ParkingZone zone,int d,int m,int y){
       this.permitId = nextId++;
       this.plateNo = plateNo;
       this.zone = zone;
       this.issueDate = new IssueDate(d,m,y);
       issuedCount++;
}
    public int standardFee(){
      return 1000;
}
    public void printBasic(){
        System.out.println("Permit #" + permitId + " | " + plateNo);
        System.out.println("Zone: " + zone.getLabel());
        System.out.println("Issued: " + issueDate.format());
}
    public static int getIssuedCount(){
     return issuedCount;
}
}

       