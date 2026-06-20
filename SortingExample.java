/*class SortingExample{
    public static void  bubbleSort(int[] arr){
        int temp;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
    }
    public static void main(String args[]){
        int[] arr={1,4,5,3,2};
        bubbleSort(arr);
        for(int ele:arr){
            System.out.println(ele);
        }
    }
}*/
class SortingExample{
    public static void selectionSort(int[] arr){
        int min_index,temp;
        for(int i=0;i<arr.length;i++){
            min_index=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[min_index]){
                    min_index=j;
                }
            }
        
        temp=arr[i];
        arr[i]=arr[min_index];
        arr[min_index]=temp;
    }
    }
    public static void main(String[] args) {
        int[] arr={5,2,3,1,4};
        selectionSort(arr);
        for(int ele:arr){
            System.out.println(ele);
        }
    }
}