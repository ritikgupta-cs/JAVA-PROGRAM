import java.util.Scanner;
class IndividualSum
{

public static void main(String args[])
{
int n,c,sum=0;
Scanner sc = new Scanner(System.in);
System.out.println("Enter any number: ");
n = sc.nextInt();
while(n!=0)
{
c=n%10;
sum=sum+c;
n=n/10;
}
System.out.println("the sum of individual numbers is :"+sum);
}
}
