class Max{
    public static void main(String args[]){
        int[] arr={4,6,12,89,45,34};
        int fmax=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>fmax){
                smax=fmax;
                fmax=arr[i];
            }
            else if(arr[i]>smax && arr[i]!=fmax){
                smax=arr[i];
            }
            
        }
        if(smax==Integer.MIN_VALUE){
            System.out.println(-1);
        }else{
            System.out.println(smax);
        }
    }
}