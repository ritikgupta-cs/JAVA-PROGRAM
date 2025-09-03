import java.util.Scanner;
class SimpleInterest 
{
   public static void main(String args[])
{
int p,r,t,a;
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter the principle amount: ");
   p = sc.nextInt();
   System.out.println("Enter the rate: ");
   r = sc.nextInt();
   System.out.println("Enter the time: ");
   t = sc.nextInt();
   a = p*r*t/100;
   System.out.println("the amount will be:"+a);
}
}
