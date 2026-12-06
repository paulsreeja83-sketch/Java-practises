import java.util.Scanner;
public class weight{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double weight;
        double newweight;
        int choice;
        System.out.println("WEIGHT CONVERSION PROGRAM");
        System.out.println("1: Convert lbs to kgs");
        System.out.println("2: Convert kgs to lbs");
        System.out.println("choose an option");
        choice= sc.nextInt();
        
        if(choice==1){
            System.out.println("Enter the weight in lbs");
            weight= sc.nextDouble();
            newweight= weight*0.45;
            System.out.println("USER WEIGHT IN LBS:"+ weight);
            System.out.println("NEW WEIGHT IN KGS:"+newweight);
            
        }else
        if (choice==2) {
            System.out.println("Enter the weight in kgs");
            weight=sc.nextDouble();
            newweight= weight*2.20;
            System.out.println("USER WEIGHT IN KGS:"+ weight);
            System.out.println("NEW WEIGHT IN LBS"+ newweight);
            
            
        }

    }

   
}