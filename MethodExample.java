/*class MethodExample{
    public static void sayHello(String name){
        System.out.println("hello "+name);
    }
    public static void main(String args[]){
        sayHello("naveena");

    }
}*/

/*class MethodExample{

    
    public static void  add(int a,int b){
        
        
        System.out.println("sum"+(a+b));
        
    }
     public static void sub(int x,int y){
        
        
        System.out.println("subtraction is:"+(x-y));
        
    }
    public static void main(String args[]){
        add(10,20);
        sub(20,30);

    }
}*/
/*import java.util.Scanner;
class MethodExample{
    public static double areaCircle(int r){
        return (3.14*r*r);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        areaCircle(r);
        System.err.println(areaCircle(r));
        
        

        
    }
}*/

/*class MethodExample{
    public static int evenArraySum(int nums[]){
        int pro=1;
        for(int ele:nums){
            if(ele%2==0){
                pro*=ele;
            }
        }
        return pro;
    }
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5,6,7};
        System.err.println("the even sum is:"+evenArraySum(nums));
        
    }
}*/
/*class MethodExample{
    public static void star(String s){
        int count=0;
        char[] arr=s.toCharArray();
        for(char ch:arr){
         if(ch=='*'){
            count++;
         }
        }
        System.err.println(count);
    }
    public static void main(String[] args) {
        star("b*tse*ge*");
        
}}*/
/*class MethodExample{

    public static int binary(int n){
        int sum=0,e=0,val;
        int rem;
        while(n>0){
            rem=n%10;
            val=rem*((int)Math.pow(2, e));
            sum+=val;
            e++;
            n=n/10;
        }
        return sum;
    }
    public static void main(String[] args){
        System.out.println(binary(1111));
        
    }
}*/
/*class MethodExample{
    public static int fact(int n){
        if(n==1){
            return 1;
        }else{
            return n*fact(n-1);
        }
    }

    public static void main(String[] args) {
        System.err.println(fact(5));
        
    }
} */
/*class MethodExample{
    public static int fib(int n){
        if(n==1){
            return 1;

        }else if(n==0){
            return 0;
        }
        else{
            return fib(n-2)+fib(n-1);
        }
    }

    public static void main(String[] args){
        System.err.println(fib(6));
        
    }
} */
/*class MethodExample{
    public static int sum(int n){
        if(n==1){
            return 1;
        }else{
            return n+sum(n-1);
        }
    }
    public static void main(String[] args) {
        System.out.println(sum(5));
    }
}*/

/*class MethodExample{
    public static int reverse(int[] nums){
        int rev=0;
        for(int ele:nums){
            int digit=ele%10;
            rev+=rev*10+digit;
            ele=ele/10;
        }
        return rev;
    }
    public static void main(String[] args) {
        int[] nums={124,234,345,456,672};
        System.out.println(reverse(nums));
        
    }
}*/

/*class MethodExample{
    public static void towerOfHanoi(int n,char s,char aux,char d){
        if(n==0){
            return;
        }else{
            towerOfHanoi(n-1, s, aux, d);
            System.err.println(+n+"transferred from "+s+"to the destination "+d);
            towerOfHanoi(n-1,aux,d,s);
        }
    }
    public static void main(String[] args) {
        towerOfHanoi(3, 'a', 'b', 'c');
        
    }
}*/
/*class MethodExample{
    public static int mul(int a,int b){
        return a*b;
    }
    public static int mul(int x,int y,int z){
        return x*y*z;
    }
    public static void main(String[] args) {
        System.err.println(mul(10,20));
        System.err.println(mul(1,2,3));
        
    }
}*/
/*class MethodExample{
    public static int add(int n){
        int sum=0,rem;
        while(n>0){
            rem=n%10;
            sum+=rem;
            n=n/10;
        }
        return sum;
        if(sum>=0&&sum<=9){
            System.err.println(sum);
        }else{
            int sum1=0;
            sum=sum%10;
            sum1+=sum;
            sum=sum/10;

        }
        System.out.println(sum1);
    }
    public static void main(String[] args) {
        System.out.println(add(16831));

        
    }
}*/




