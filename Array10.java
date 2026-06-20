class Array10{
    public static void main(String args[]){
        int[] arr={1,2,2,1};
        int[] arr1={};
        for(int i=arr.length-1;i>=0;i--){
             System.out.println(arr[i]);
             arr1=arr;
         }
         if(arr1==arr){
                System.out.println("palindrome");
            }else{
                System.out.println("not a palindrome");
            }

    }
}