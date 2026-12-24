public class Fooditem{
     private int itemCode;
     private String name;
     private double price;
     private FoodCategory category;
    

      public Fooditem(int itemCode,String name,double price){
      this.itemCode = itemCode;
      this.name = name;
      this.price = price;
 }
    


      public Fooditem(int itemCode,String name,double price,FoodCategory category){
      this.itemCode = itemCode;
      this.name = name;
      this.price = price;
      this.category= category;
}

      public void displayitem(){
      System.out.println("itemCode:" + itemCode);
      System.out.println("Name:" + name);
      System.out.println("price:" + price);
      System.out.println("FoodCategory:" + category);
}
}
