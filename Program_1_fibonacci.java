package assignment2;

public class Program_1_fibonacci {
	static int printFibonacci(int n)
	
	{
	    int firstnum=0; int secondnum=1;
		int nextnum;
		for(int i=1; i<=n;i++)
		{
			System.out.println(firstnum + " , ");
			nextnum=firstnum + secondnum;
			firstnum=secondnum;
			secondnum=nextnum;
		}
		return n;
		   
	}
		
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=20;
		System.out.println(printFibonacci(n));
		

	}

}
