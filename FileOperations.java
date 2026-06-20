/*import java.io.*;
class FileOperations{
    public static void main(String args[]){
        File file=new File("demo1.txt");
        try{
            if(file.createNewFile()){
                System.out.println("file "+file.getName()+"created successfully");

            }else{
                System.out.println("already exist "+file.getName());
            }
        }catch(IOException e){
            System.out.println("issue while creating the file");
        }
    }
}*/

/*import java.io.*;
class FileOperations{
    public static void main(String args[]){
        try{
        File file=new File("demo.txt");
        FileWriter writer=new FileWriter(file,true);
        writer.write("this is a laptop");
        writer.close();
        System.out.println("data is written successfully into the file");
        }catch(IOException e){
            System.out.println("issue while writing the data");
        }

    }
}*/

import java.io.*;
import java.util.*;
class FileOperations{
    public static void main(String args[]){
        try{
        File file=new File("demo.txt");
        Scanner reader=new Scanner(file);
        while(reader.hasNextLine()){
            String data=reader.nextLine();
            System.out.println(data);
        }
        reader.close();

        }catch(IOException e){
            System.out.println("file not found");
        }
    }

}