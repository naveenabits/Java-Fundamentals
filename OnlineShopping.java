/*import java.util.*;
class OnlineShopping{
    public static void main(String args[]){
        List<String> products=new ArrayList<String>();
        products.add("mobile");
        products.add("laptop");
        products.add("AC");
        products.add("computer");
        products.remove("laptop");
        products.remove(0);
        for(String ele:products)
        System.out.println(products);
        System.out.println(products.size());
        System.out.println(products.isEmpty());
    
    }
}*/

import java.util.*;
class OnlineShopping{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        List<String> products=new ArrayList<String>();
        products.add("mobile");
        products.add("laptop");
        products.add("AC");
        products.add("microwave");
        String s=sc.nextLine();
        boolean isthere=false;
       for(String ele:products){
    
       if(ele.equals(s)){
        isthere=true;
        break;
       }
       }
       if(isthere==true){
       System.out.println("already exist");
       }else{
       products.add(s);
       System.out.println("successfully added");
       System.out.println(products);
      }
    
 }
 }
