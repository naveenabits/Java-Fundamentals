/*class StringExample{
    public static void main(String args[]){
        String name="naveena";
        int len=name.length();
        for(int i=len-1;i>=0;i--){
        System.out.println(name.charAt(i)+" ");
    }
    }
}*/
/*class StringExample{
    public static void main(String args[]){
        String name="naveena";
        int count=0;
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)=='a'||name.charAt(i)=='e'||name.charAt(i)=='i'||name.charAt(i)=='o'||name.charAt(i)=='u'){
                count++;
            }
    }
      System.out.println(count);
    }
}*/
/*class StringExample{
    public static void main(String[] args) {
        String s="malayalam";
        int len=s.length();
        String reverse="";
        for(int i=len-1;i>=0;i--){
    
            reverse=reverse+s.charAt(i);
        
        }
        System.out.print(reverse);
        if(reverse.equals(s)){
            System.out.print("paildrome");
        }else{
            System.out.print("not paildrome");

        }

    }
}*/
/*class StringExample{
    public static void main(String[] args) {
        String s="hello";
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        char[] characters=s.toCharArray();
        for(char ch:characters){
            System.out.println(ch);
        }

    }
}*/
/*class StringExample{
    public static void main(String[] args) {
        

/*String s="hello";
String s1="hello";
String s=new String("hello");
String s1=new String("hello");
System.out.println(s==s1);
System.out.println(s.equals(s));
    }
}*/
/*class StringExample{
    public static void main(String[] args) {
        char[] letters={'a','p','p','l','e'};
        System.out.println(String.valueOf(letters));
        String s="apple";
        System.out.println(s.substring(0,3));
        System.out.println(s.isEmpty());
        System.out.println(s.indexOf('a'));
        System.out.println(s.contains("ap"));
        System.out.println(s.startsWith("m"));
        System.out.println(s.endsWith("o"));
        
    }
}*/
/*class  StringExample{
    public static void main(String[] args) {
        String s="Bits@8924";
        char[] characters=s.toCharArray();
        int len=s.length();
        int ucount=0,lcount=0,dcount=0,scount=0;
        if(len>=8){
            for(char ch:characters){
                if(ch>='A'&& ch<='Z'){
                 ucount++;
                }
                else if(ch>='a'&&ch<='b'){
                    lcount++;

                }
                else if(ch>='0'  && ch<='9'){
                    dcount++;

                }else{
                    scount++; 

                }

            }
        

        }
        else{
            System.out.println("invalid input");

        }
        if(len>=8 && ucount>0 && lcount>0 && dcount>0 && scount>0){
            System.out.println("valid");
        }else{
            System.out.println("invalid");
        }
        
    }
}*/
/*class StringExample{
    public static void main(String[] args){
        char c='a';
        System.out.println(c-96);
        String s="bits";
        char[] character=s.toCharArray();
        for(char ch:character){
            System.out.println(ch+"->"+(ch-96));
    
        }

    }
}*/

/*class StringExample{
    public static void main(String[] args){
        String s="a1s2c5d8";
        int sum=0;
        char[] character=s.toCharArray();
        for(char ch:character){
            System.out.println((int)ch);
            if(ch>='0' && ch<='9'){
                sum+=(int)ch-48;
            
        }
        }
        System.err.println(sum);
    
    }
}*/




