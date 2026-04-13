package weekly_Assignment;

public class Assignment12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//FibonacciSeries
		int num=20;
		int  a = 0, b  = 1;
		System.out.println("Fibonacci Series:");
		for (int i = 1; i <= num; i++)
		{
					System.out.println(a +" ");
					int c = a + b;
					a = b;
					b = c;			
				}

	}

}
