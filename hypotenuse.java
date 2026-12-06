import java.util.Scanner;
public class hypotenuse{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("ENTER HEIGHT OF TRIANGLE:");
        double h= sc.nextDouble();
        System.out.println("ENTER THE BASE OF THE TRIANGLE:");
        double b= sc.nextDouble();
        double a= 0.5*h*b;
        double hyp= Math.sqrt(Math.pow(h,2) + Math.pow(b,2));
        System.out.println("AREA"+ a);
        System.out.println("HYPOTENUSE"+ hyp);


       

    }
}
