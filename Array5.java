class Array5{
    public static void main(String args[]){
        int[] arr={54,93,12,65};
        
        int rem,sum=0;       
        for(int i=0;i<arr.length;i++){
        rem=arr[i]%10;
        int digit=arr[i]/10;
        sum=rem+digit;
        System.out.println(sum);
        }
            
    }
}