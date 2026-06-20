/*class StackArray{
    int top=-1;
    int[] arr;
    int size;
    public StackArray(int size){
        this.size=size;
        this.arr=new int[size];
    }
    public void push(int data){
        if(top==size-1){
            System.out.println("stack is overflow");
        }else{
            arr[++top]=data;
        }
    }
    public void pop(){
        if(top==-1){
            System.out.println("stack is underflow");
        }else{
            top--;
        }
    }
    public void display(){
        if(top==-1){
        System.out.println("stack is empty");
    }else{
        for(int i=top;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
    }
    public static void main(String args[]){
        StackArray stack=new StackArray(5);
       
        stack.push(30);
        stack.push(40);

        stack.pop();
        stack.display();
    }
}*/
/*import java.util.*;
class StackArray{
    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();
        char[] ch=s.toCharArray();
        for(char c:ch){
            if(c=='{'||c=='['||c=='('){
                stack.push(c);
            }
            else{
                if(stack.isEmpty()) {
                    return false;
                }else {
                    char top=stack.pop();
                    if(top=='['&&c!=']'||top=='('&&c!=')'||top=='{'&&c!='}'){
                        return false;
                    }
                }

            }
        }
        if(stack.isEmpty()){
            return true;
        }else{
            return false;
        }    
    }
    public static void main(String[] args) {
        String s="{([}])";
        System.out.println(isBalanced(s));
    }
}*/
import java.util.*;
class StackArray{
    public static int[] nextGreaterEle(int[] arr){
    Stack<Integer> stack=new Stack<Integer>();
    int n=arr.length;
    int[] res=new int[n];
    for(int i=n-1;i>=0;i--){
    while(!(stack.isEmpty())&&stack.peek()<=arr[i]){
    stack.pop();
    }
    res[i]=stack.isEmpty()?-1:stack.peek();
    stack.push(arr[i]);
    }
    return res;
    }
    public static void main(String args[]){
        int[] arr={5,7,9,24};
        int[] res=nextGreaterEle(arr);
        System.out.println(Arrays.toString(res));

    }
    }
    /*System.out.println(res);
    for(int j=res.length;j>=0;j--){
        System.out.println(res[j]);
    }
    }
    public static void main(String[] args) {
        int[] arr={5,7,9,24};
        System.out.println(array(arr));
        
    }
}*/