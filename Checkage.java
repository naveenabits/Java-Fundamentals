import java.util.Scanner;
class Checkage{
    
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter age:");
    int age=sc.nextInt();
    String res=(age>=18)?("eligible for vote "):("not eligible for vote");
    System.out.println(res);

    }
}