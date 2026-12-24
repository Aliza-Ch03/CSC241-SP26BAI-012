package lesco.storage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import lesco.model.Billable;

 
public class FileBillStorage{
    private final String fileName;

    public FileBillStorage(String fileName){
        this.fileName = fileName;
}
 
      
  public void save(Billable bill) throws IOException{
     try(FileWriter fw = new FileWriter(fileName,true)){
           fw.write(bill.toString() + System.lineSeparator());
}
 }
  public String readAll() throws IOException{
          File file = new File(fileName);
        if(!file.exists()){
            return "No saved bills yet.";
}
  StringBuilder sb = new StringBuilder();
       try(BufferedReader br = new BufferedReader(new FileReader(file))){
        String line;
        while((line = br.readLine()) != null){
        sb.append(line).append("\n");
}
}
        return sb.toString();
}
}
