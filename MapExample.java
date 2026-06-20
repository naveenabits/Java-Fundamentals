import java.util.*;
class MapExample{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        HashMap<String,Integer> hm=new HashMap<String,Integer>();
        hm.put("biryani",450);
        hm.put("starters",500);
        hm.put("butter chicken",399);
        hm.put("juicy mandi",450);
        System.out.println(hm);
        int total=0;
        String choice="yes";
        while(choice.equals("yes")){
            System.out.println("enter food to order");
          String  order=sc.nextLine();
        if(hm.containsKey(order)){
            System.out.println("item available");
            total=total+hm.get(order);
            
             
        }else{
            System.out.println("item not available");
        }
        System.out.println("wants to order more (yes/no)?");
        choice=sc.next();
        }
        System.out.println("bill is"+total);



    }

}