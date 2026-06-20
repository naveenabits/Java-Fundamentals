import java.util.*;
class HashExample{
    public static void main(String args[]){
        HashMap<Integer,Integer> hm=new HashMap<>();
        int[] nums={1,4,3,1,2,5,3};
        for(int ele:nums){
            if(hm.containsKey(ele)){
             hm.put(ele,hm.get(ele)+1);
               
            }else{
                hm.put(ele,1);
            }
        }
        System.out.println(hm);

    }
}