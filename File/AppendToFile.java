import java.io.FileWriter;
import java.io.IOException;
 
public class AppendToFile{
       public static void main(String[] args){
       try(FileWriter myWriter = new FileWriter("filename.txt",true)){
          myWriter.write("\nI want my preparation!");
          System.out.println("Successfully appended to the file.");
      }catch (IOException e){
          System.out.println("An error occurred.");
       e.printStackTrace();
    }
}
}