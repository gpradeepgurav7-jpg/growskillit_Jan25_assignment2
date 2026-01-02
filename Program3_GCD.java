package assignment2;

public class Program3_GCD {
	static int findGCD(int a,int b)
	{
		int result=Math.min(a,b);
		while(result>0) {
			if (a% result==0 && b% result==0) { 
				break;
			}
			result--;	
		}	
		return result;				
 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a =36; int b=60;
		System.out.println(findGCD(a,b));

	}

}
