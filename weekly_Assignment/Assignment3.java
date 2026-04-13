package weekly_Assignment;

public class Assignment3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//numberpatten
				for (int row=1;row<=6;row++)
				{
					for(int sp=row-1;sp<row;sp++)
					{
						System.out.print(" ");
					}
						for(int col=1;col<=row-1;col++)
						{
						System.out.print(col);
						}
					System.out.println();			
				}
			

	}

}
