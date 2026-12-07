import java.util.Scanner;
public class Price{
    public static void main(String[] args)
    {
       Scanner sc=new Scanner(System.in);
 double subtotal=0;
      for(int i=1;i<=5;i++)
     {
    System.out.println("Enter a price :"+i);
    double price=sc.nextDouble();
    System.out.println("Enter a Quantity :"+i);
    double Quantity=sc.nextDouble();
     subtotal=subtotal+(price*Quantity);

    }
    double gst=subtotal*18/100;
    double discount=0;
    if(subtotal>3000)
    {
        discount=subtotal*5/100;
    }

    System.out.println(subtotal);
    System.out.println(gst);
    System.out.println(discount);
    System.out.println("final bill :"+(subtotal+gst-discount));

    
    }
}