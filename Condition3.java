import java.util.Scanner;
class Condition3{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String Temp=sc.next();
        if(Temp.equals("High")){
            System.out.println("cannot play");
        }
        else if(Temp.equals("Medium")){
            boolean cloudy=sc.nextBoolean();
            if(cloudy==true){
                System.out.println("can play");
            }else{
                System.out.println("can play");
            }
        } else if(Temp.equals("Low")){
            boolean rainy=sc.nextBoolean();
            if(rainy==true){
                System.out.println("cannot play");
            }else{
                System.out.println("can play");
            }
        }
    }
}