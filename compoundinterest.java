
import java.util.Scanner;

public class compoundinterest{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // COMPOUND INTEREST CALCULATOR
        double principal,  rate,amount;
int timecompounded;
int years;
System.out.println("Enter the principal");
principal=sc.nextDouble();
System.out.println("enter the interest rate in %");
rate=sc.nextDouble()/100;
System.out.println("Enter the number of times compounded");
timecompounded= sc.nextInt();
System.out.println("Enter the years");
years=sc.nextInt();
amount= principal*Math.pow(1+(rate/timecompounded), timecompounded*years);
System.out.println("The amount after "+ years+"is $"+ amount);

    }
}