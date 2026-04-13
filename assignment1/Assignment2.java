package assignment1;

public class Assignment2 {

	static void moveZeroes(int arr[])
	{
		int pos=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]!=0)
			{
				int temp=arr[pos];
				arr[pos]=arr[i];
				arr[i]=temp;
				pos++;
			}
	}

}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,0,3,0,5};
		moveZeroes(arr);
		for(int num:arr)
			System.out.print(num+" ");
	}
}
