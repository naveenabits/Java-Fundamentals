import java.util.Arrays;
class Example10{
    public static void main(String args[]){
        String s="bat";
        String s1="taba";
        String t="";
        String t1="";
        char[] arr=s.toCharArray();
        char[] arr1=s1.toCharArray();
        Arrays.sort(arr);
        Arrays.sort(arr1);
        System.out.println(arr);
        System.out.println(arr1);
        for(int i=0;i<arr.length;i++){
           t+=arr[i];
        }

        for(int i=0;i<arr1.length;i++){

            t1+=arr1[i];
        }
        
        if(t.equals(t1)){
            System.out.println("anagram");
        }else{
            System.err.println("not a anagram");
        }
    }
        
}