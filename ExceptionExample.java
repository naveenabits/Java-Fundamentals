/*class ExceptionExample{
    public static void main(String[] args) {
        System.out.println("hi");
        try {
            int a=10,b=0;
            System.out.println(a/b);
            
        } catch (ArithmeticException e) {
            System.out.println("cannot divide by 0");
        }
        System.out.println("bye");
    }
}*/
/*class ExceptionExample{
    public static void main(String[] args) {
        System.out.println("hi");
        try {
            String s=null;
            System.out.println(s.length());
            
        } catch (NullPointerException e) {
            System.out.println("String is null");
        }
        finally{
            System.out.println("exicuted successfully");
        }
    }
}*/
/*class ExceptionExample{
    public static void main(String[] args) {
        System.out.println("hi");
        try {
            int a=10,b=0;
            System.out.println(a/b);
            
        }catch(ArithmeticException e) {
            System.out.println("cannot divide by 0");
        }catch(Exception e) {
            System.out.println("cannot divide by 0");
        }
        System.out.println("bye");
    }
}*/
/*class ExceptionExample{
    public static void main(String[] args) {
        int n=5;
        int[] arr=new int[n];
        arr[0]=10;
        arr[1]=20;
        arr[2]=30;
        arr[3]=40;
        arr[4]=50;
        try {
            System.out.println(arr[9]);
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("cannot access beyond limit"+e.getMessage());
        }

    }
}*/

/*class InsufficientFundsException extends Exception{
    public InsufficientFundsException(String msg){
        super(msg);
    }
}
class BankExample{
    String name;
    int inbal;
    public BankExample(String name,int inbal){
        this.name=name;
        this.inbal=inbal;  
    }
    public void withdraw(int amount)throws InsufficientFundsException{
        if(amount>inbal){
            throw new InsufficientFundsException("not having enough money");
        }
        System.out.println("withdraw success");
        inbal-=amount;
        System.out.println("balance is"+inbal);

    }

}
class ExceptionExample{
    public static void main(String[] args) {
        BankExample obj=new BankExample("naveena",4000);
        try {
            obj.withdraw(6000);
            
        } catch (InsufficientFundsException e) {
            System.out.println(e);
        }
    }
}*/



