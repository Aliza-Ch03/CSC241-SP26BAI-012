package parking.office;
import parking.core.ParkingZone;
public class ParkingOffice{
      private ParkingZone[] zones;
      private int count;

     public ParkingOffice(){
       this.zones=new ParkingZone[3];
       this.count=0;
   }
     public ParkingOffice(int capacity){
       this.zones = new ParkingZone[capacity];
       this.count = 0;
 }
     public void addZone(ParkingZone zone){
        if(count < zones.length){
        zones[count++] = zone;
}

}
    public ParkingZone getZone(int index){
     if (index >= 0 && index < count){
         return zones[index];
}
    return null;
}
     public void printZones(){
      System.out.println("Registered zones:");
      for(int i = 0; i < count; i++){
        System.out.println(i + ":" + zones[i].getLabel());
}
}
}