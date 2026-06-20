class Swap{
    public static void main(String args[]){
        int a=5,b=7;
        System.out.println("before swap a is:"+a+"and before swap b is:"+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("after swap a is:"+a+"and after swap b is:"+b);
        
    }
}