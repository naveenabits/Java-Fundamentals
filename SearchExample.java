/*class SearchExample{
    public static int  linearSearch(int[] arr,int target){
        int index=-1;
        boolean isfound=false;
    for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
              index=i;
              isfound=true;
    }
    }if(isfound=true){
        return index;
    }else{
        return -1;
    }
    }
    public static void main(String args[]){
        int[] arr={9,10,8,4,67,89};
        int target=4;
        System.out.println(linearSearch(arr,target));
    }
}*/


class SearchExample{
    public static int  linearSearch(int[] arr,int target){
        int index=-1;
    for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
              index=i;
              break;
    }
    }
    return index;
    }
    public static void main(String args[]){
        int[] arr={9,10,8,4,67,89};
        int target=4;
        int result=linearSearch(arr,target);
        if(result!=-1){
            System.out.println("element is found:"+result);
        }else{
            System.out.println("element is not found");
        }
    }
}