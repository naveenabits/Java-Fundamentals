class Missing{
public static void main(String args[]){
    int[ ] arr={12,13,15,16};
    int max=arr[0];
    for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
            System.out.println("maximum"+max);
        }

    }
    int n=max*(max+1)/2;
    int sum=0;
    for(int i=0;i<arr.length;i++){
        sum=sum+arr[i];
    }
    System.out.println("missing value: "+(n-sum));
}

}