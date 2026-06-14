//write a code to input principal, rate and time from the user and display simple interest
import java.util.Scanner;
public class Main
{
    public static void main (String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount =" );
        long l = sc.nextLong();
        System.out.print("Enter interest rate = " );
        float r = sc.nextFloat();
        System.out.print("Enter time in years = " );
        int t = sc.nextInt();
        double d = (l*r*t)/100;
        System.out.println ("Your simple interest is = " +d);
        double d1 = l+d;
        System.out.println("Your total amount is = " +d1);
    }
}
