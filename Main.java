import java.util.Random;

public class Main{
    public static void main(String args[]){
        Random sc=new Random();
        int a= sc.nextInt(1,10);
        int b= sc.nextInt(1,10);
        System.out.println("SUM="+ (a+b));
    }
}