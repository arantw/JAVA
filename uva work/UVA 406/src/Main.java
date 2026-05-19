import java.util.*;
class Main{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        while(in.hasNext()){
            int n=in.nextInt();
            int c=in.nextInt();
            int[]prime=new int[n+1];
            int count=0;
            if(n>=1)
                prime[count++]=1;
            for(int i=2;i<=n;i++){
                if(isPrime(i))
                    prime[count++]=i;
            }

            int output;
            if(count%2==0)
                output=2*c;
            else
                output=2*c-1;


            int start,end;
            if(output>count) {
                start = 0;
                end = count;
            }else{
                start=(count-output)/2;
                end=start+output;
            }


            System.out.print(n+" "+c+":");
            for(int i=start;i<end;i++)
                System.out.print(" "+prime[i]);

            System.out.println();
            System.out.println();
        }
    }

    public static boolean isPrime(int num){
        for(int i=2;i*i<=num;i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }
}