import java.util.Scanner;
import java.math.*;
class Main{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        while(n-->0){
            BigInteger a=in.nextBigInteger();
            String ch=in.next();
            BigInteger b=in.nextBigInteger();
            BigInteger gcd_ab=a.gcd(b);
            System.out.println(a.divide(gcd_ab)+" / "+b.divide(gcd_ab));
        }
    }
}