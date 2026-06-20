class Array1{
    public static void main(String args[]){
        int[] apples={5,6,-2,12};
        int[] oranges={-9,-7,8,2};
        int s=7;
        int t=17;
        int A=5;
        int B=23;
        int acount=0,bcount=0;
        for(int i=0;i<apples.length;i++){
            if(A+apples[i]>=s && A+apples[i]<=t){
                acount++;
            }
        }
         for(int i=0;i<oranges.length;i++){
            if(B+oranges[i]>=s && B+oranges[i]<=t){
                bcount++;
            }
        }
        System.out.println("apples count"+acount);
        System.out.println("oranges count"+bcount);
    }
}