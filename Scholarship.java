import java.util.*;
public class Scholarship {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.println("enter a marks");
     double marks=sc.nextDouble();
     System.out.println("Enter a attendance percentage");
     double attendance=sc.nextDouble();
     System.out.println("Enter a family income");
     double income=sc.nextDouble();
     if(marks>70 && attendance>75 && income>100000)
        {
            System.out.println("eligible for Scholarship");
        }   
        else{
            System.out.println("not eligible for Scholarship");
        }
    }
}
