import java.util.Scanner;
class Nested{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        float cgpa=sc.nextFloat();
        if(cgpa>=7.5){
            int backlog=sc.nextInt();
            if(backlog<=2){
                int coding=sc.nextInt();
                if(coding>=2){
                    int comm=sc.nextInt();
                    if(comm>=60){

                    }else{
                        System.out.println("improve your communication skills");
                    }
                }else{
                     System.out.println("improve your coding skills");
                }
            }else{
                 System.out.println("clear your backlogs");
            }
        }else{
             System.out.println("not qualified");
        }
    }
}