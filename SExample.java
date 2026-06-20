/*class SExample{
    public static void main(String args[]){
        String s="hello";
        int count=0;
        char[] character=s.toCharArray();
        for(char ch:character){
        if(ch=='a'|| ch=='e'|| ch=='i'||ch=='o'||ch=='u'){
            count++;
        }
    }
    System.out.println(count);
}
}*/

class SExample{
    public static void main(String args[]){
        String s="hello";
        char[] character=s.toCharArray();
        for(int i=0;i<character.length;i++){
               int count=1;
            for(int j=i+1;j<character.length;j++){
            if(character[i]==character[j]){
                count++;
            }
            }
             System.out.println("character:  "+character[i]+" is "+count);
    }
}
}