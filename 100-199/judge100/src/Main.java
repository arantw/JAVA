import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextInt()) {
            int i=in.nextInt();
            int j=in.nextInt();
            int st=Math.min(i,j);
            int end=Math.max(i,j);
            int max=1;
            for(int a=st;a<=end;a++){
                int scoring=1;

                long b=a;
                while(b!=1){
                    if(b%2!=0){
                        b=3*b+1;
                        scoring++;
                    }else{
                        b/=2;
                        scoring++;
                    }
                }

                max=Math.max(max,scoring);
            }
            System.out.println(i+" "+j+" "+max);
        }
    }
}