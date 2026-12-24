public class Rental{
   private String studentName;
   private String equipmentName;
   private int rentalDays;
   private double dailyRate;
    
   public Rental(String studentName,String equipmentName, int rentalDays,double dailyRate){
   this.studentName = studentName;
   this.equipmentName = equipmentName;
   this.rentalDays = rentalDays;
   this.dailyRate = dailyRate;
  }

   public String getStudentName(){
       return studentName;
}
   public String getEquipmentName(){
       return equipmentName;
}
   public int getRentalDays(){
       return rentalDays;
}
    public double dailyRate(){
      return dailyRate;
}

   public  double calculateSubtotal(){
      return dailyRate * rentalDays; 
}
   public double calculateDiscount(){
      double subtotal = calculateSubtotal();
      if (rentalDays >=5) {
           return subtotal * 0.15;
      }
      return 0.0;
}
    public double calculateTotal(){
      return calculateSubtotal() - calculateDiscount();
}
   @Override 
   public String toString(){
      return "Student: " + studentName
         + ", Equipment: " + equipmentName
         + ", Days: " + rentalDays
         + ", Rate: Rs. " + String.format("%.2f", dailyRate)
         + ", Subtotal: Rs. " + String.format("%.2f", calculateSubtotal())
         + ", Discount: Rs. " + String.format("%.2f", calculateDiscount())
         + ", Total: Rs. " + String.format("%.2f", calculateTotal());
    }
         }