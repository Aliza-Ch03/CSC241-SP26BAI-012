public class Show{
     public static void main(String args[]){
    
       Date d1=new Date();
      
       Person p1 = new Person("Aliza","email@email.com",d1,"Lahore");
       Person p2 = new Person("Aliza","email@email.com",d1);
       Person p3= new Person("Irha","email@email.com");
       p1.display();
       p2.display();
       p3.display();
     
}
}