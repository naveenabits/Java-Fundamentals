class Array3{
    public static void main(String args[])
    {
        int sum=0;
        char gender='g';
        int[] arr={14,23,31,67,32,75};
        if(gender=='g') {
        for(int i=0;i<arr.length;i+=2){
            sum=sum+arr[i]; 
        }
        
        System.out.println(sum);
        }
        else{
            for(int i=1;i<arr.length;i+=2){
            sum=sum+arr[i]; 
        }
        }
        
    }
}