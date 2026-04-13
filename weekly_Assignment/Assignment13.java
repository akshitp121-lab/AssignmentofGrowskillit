package weekly_Assignment;

public class Assignment13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//PrimeFactor
		int num = 60;
        System.out.println("PrimeFactor:");

        for(int i = 2; i <= num; i++) {

            while(num % i == 0) {
                System.out.print(i + " ");
                num = num / i;
            }

        }

	}

}
