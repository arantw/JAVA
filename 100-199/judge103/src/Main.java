import java.util.*;
class Main{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        while(in.hasNext()){
            int box=in.nextInt();
            int num=in.nextInt();
            int[][]size=new int[box][num];
            for(int i=0;i<box;i++){
                for(int k=0;k<num;k++)
                    size[i][k]=in.nextInt();

                Arrays.sort(size[i]);
            }
        }
    }
}