package assignment1;

public class Assignment1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr= {8,7,6,3,5,9};
		int smallest=arr[0];
		int secsmallest=arr[0];
		
	
		for (int i=0;i<arr.length-1;i++)
		{
			if(arr[i]<smallest)
				smallest=arr[i];				
		}
		System.out.println(smallest);
		for (int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]<secsmallest && arr[i]>smallest)
				secsmallest=arr[i];	
		}
		System.out.println(secsmallest);
		

	}

}
