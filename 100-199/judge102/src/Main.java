import java.util.*;
class Main{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);

        while(in.hasNext()) {
            int bin[]=new int[9];
            long all=0;
            for (int i = 0; i < 9; i++) {
                bin[i] = in.nextInt();
                all += bin[i];
            }


            long[] keep = new long[6];
            String[] name = {"BCG", "BGC", "CBG", "CGB", "GBC", "GCB"};

            keep[0] = (long) bin[0] + bin[5] + bin[7]; // BCG
            keep[1] = (long) bin[0] + bin[4] + bin[8]; // BGC
            keep[2] = (long) bin[2] + bin[3] + bin[7]; // CBG
            keep[3] = (long) bin[2] + bin[4] + bin[6]; // CGB
            keep[4] = (long) bin[1] + bin[3] + bin[8]; // GBC
            keep[5] = (long) bin[1] + bin[5] + bin[6]; // GCB
            long minMove = Long.MAX_VALUE;
            String Ans="";
            for(int i = 0; i < 6; i++) {
                long Move=all-keep[i];
                if(Move<minMove){
                    minMove=Move;
                    Ans=name[i];
                }
            }
            System.out.println(Ans+" "+minMove);
        }
    }
}