import java.util.*;
class SetExample{
    public static void main(String args[]){
        HashSet<Integer> s=new HashSet<Integer>();
        s.add(10);
        s.add(20);
        s.add(30);
        s.add(30);
        System.out.println(s);
        s.remove(40);
        System.out.println(s.size());
        System.out.println(s.contains(20));
        Iterator itr=s.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        s.removeAll(s);
        System.out.println(s);
    }
}