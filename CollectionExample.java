import java.util.*;
class CollectionExample{
    public static void main(String args[]){
        Stack<String> stack=new Stack<String>();
        stack.push("apple");
        stack.push("mango");
        stack.push("orange");
        stack.push("papaya");
        stack.pop();
        System.out.println(stack.size());
        System.out.println(stack.indexOf("mango"));
        System.out.println(stack.contains("papaya"));
        
    }
}