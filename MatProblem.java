/*class MatProblem{
    public static void main(String args[]){
        int[][] mat={{10,20,30},{40,50,60},{70,80,90}};
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(mat[j][i]+" ");
            }
            System.out.println();
        }
        
    }
}*/
/*class MatProblem{
    public static void main(String args[]){
        int[][] mat={{10,20,30},{40,50,60},{70,80,90}};
        for(int i=0;i<3;i++){
            int sum=0;
            for(int j=0;j<3;j++){
                sum+=mat[i][j];
            }
            System.out.println(sum);
        }
        
    }
}*/
/*class MatProblem{
 public static void main(String args[]){
        int[][] mat={{10,20,30},{40,50,60},{70,80,90}};
        for(int i=0;i<3;i++){
            int sum=0;
            for(int j=0;j<3;j++){
                sum+=mat[j][i];
            }
            System.out.println(sum);
        }
        
    }
}*/
/*class MatProblem{
 public static void main(String args[]){
        int[][] mat={{10,20,30},{40,50,60},{70,80,90}};
        int rsum=0,lsum=0;
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(i==j){
                    rsum=rsum+mat[i][j];
                }
            
            }
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(i+j==mat.length-1){
                    lsum=lsum+mat[i][j];
                }
            
            }
        }
         System.out.println(rsum);
          System.out.println(lsum);
          System.out.println(" "+(rsum+lsum));
 }
}*/







