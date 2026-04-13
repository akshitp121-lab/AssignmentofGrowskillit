package weekly_Assignment;

public class Assignment5 {
	static boolean isSorted(int arr[])
		//array true n false
		{
			for(int i=0;i<arr.length-1;i++)
			{
				if(arr[i+1]<arr[i])
					return false;
			}
			return true;
		}
		
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			int arr[]= {1,2,3,4,5};
			System.out.println(isSorted(arr));
			

	}

}
