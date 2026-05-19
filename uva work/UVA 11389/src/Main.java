import java.util.*;
class Main{
    public static int n,d,extra;
    public static int[] Morning;
    public static int[] Evening;

    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        while(true){
            n=in.nextInt();
            d=in.nextInt();
            extra=in.nextInt();
            if(n==0&&extra==0)
                break;

            Morning=new int[n];
            Evening=new int[n];

            for(int i=0;i<n;i++)
                Morning[i]=in.nextInt();
            for(int i=0;i<n;i++)
                Evening[i]=-in.nextInt();
            Arrays.sort(Morning);
            Arrays.sort(Evening);

            int Value=0;
            for(int i=0;i<n;i++){
                int Result=Morning[i]+(-Evening[i]);
                if(Result>d)
                    Value+=(Result-d)*extra;
            }
            System.out.println(Value);
        }
    }
}