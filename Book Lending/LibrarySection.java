public class LibrarySection{
    private String sectionName;
    private LibraryItem[] items;
    private int count;
  
    public LibrarySection(String sectionName, int capacity){
    this.sectionName = sectionName;
    this.items = new LibraryItem[capacity];
    this.count= 0;
}

    public void addItem(LibraryItem item){
     if(count < items.length){
        items[count] = item;
        count++;
       System.out.println("Successfully added Item to" + sectionName);
} else 
 {
   System.out.println("Section Full");
}
}
    public void displayItems(){
      System.out.println("section name: " + sectionName + "---");
      for(int i = 0; i < count; i++){
         items[i].displayInfo();
      System.out.println("-----------------------");
}
}
}
       
  