public class Date{
   
       //private int day;
      // private int month;
      // private int year;


     // Date(){
      //  System.out.println("Constructor called");
 
      //  day=1;
      //  month = 10;
      //  year = 2026;
   //  }

   //  Date(int day,int month,int year){
    //   this.setDay(day);
     //  setMonth(month);
     //  setYear(year);
//}
    // Date(int month,int year){
    //   this(1,month,year);
    //   }
    // Date(int year){
     //   this(1,year);
//}
 
    // public void setDay(int day){
   //    if(day>=1 && day<=30)
     //   this.day=day;
//}

  //  public void setMonth(int month){
   //    if(month>=1 && month<=12)
    //    this.month=month;
//}
  //  public void setYear(int year){
    //   if(year>1)
      //  this.year=year;
//}
    
    //  public int getDay(){return day;}
    //  public int getMonth(){return month;}
    //  public int getYear(){return year;}

    //  public void displayDate(){
    //     System.out.printf("Date : %02d-%02d-%04d \n",day,month,year);
//}
//}


          int d;
          int m;
          int y;
 
        Date(int d,int m,int y){
          this.d=d;
          this.m=m;
          this.y=y;
}
    
       public String toString(){
          return String.format("%d-%d-%d",d,m,y);

}
}