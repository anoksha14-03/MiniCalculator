import java.util.Scanner;

public class MiniCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("Enter the operation you want to perform \n Add=1\nSub=2\nProduct=3\nQuotient=4\nReminder=5");
		int op=sc.nextInt();
		int o;
		if(op==1)
		{
			 o=add(a,b);
			 System.out.println("Add of a,b="+o);
		}
		else if(op==2)
		{
			o=sub(a,b);
			System.out.println("Sub of a,b="+o);
		}
		else if(op==3)
		{
			o=mul(a,b);
			System.out.println("Product of a,b="+o);
		}
		else if(op==4)
		{
			o=quo(a,b);
			System.out.println("Quotient of a,b="+o);
		}
		else if(op==5)
		{
			o=rem(a,b);
			System.out.println("Rem of a,b="+o);
		}
		

	}
	public static int add(int a , int b) {
		int o;
		o=a+b;
		return o;
		
		
	}
	public static int sub(int a , int b) {
		int o;
		o=a-b;
		return o;
		
		
	}
	public static int mul(int a , int b) {
		int o;
		o=a*b;
		return o;
		
		
	}
	public static int quo(int a , int b) {
		int o;
		o=a/b;
		return o;
		
		
	}
	public static int rem(int a , int b) {
		int o;
		o=a%b;
		return o;
		
		
	}
	

}
