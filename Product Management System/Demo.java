public class Demo{
      public static void main(String args[]){
      
       Date date1= new Date(12,5,2024);
  
      ClothingProduct shirt = new ClothingProduct("Cotton Shirt",29.9,date1,"Large");
      shirt.displayDetails();
      System.out.println();
      
      Date date2 = new Date(10,10,2025);
      Laptop myLaptop = new Laptop("Gaming Laptop",1200.00,date2,24,16);
      myLaptop.displayDetails();
}
}