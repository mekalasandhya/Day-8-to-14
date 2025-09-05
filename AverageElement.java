package ArraysPrograms;
import java.util.Scanner;
public class AverageElement {

	public static void main(String[] args) {
		//creating scanner class
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		//array size creation
		System.out.println("Enter the size of an array");
		int[] arr=new int[n];
		int sum=0;
		//reading the values
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			sum+=arr[i];
		}
		System.out.println("sum of an array elements is "+sum);
		double avg=(double)sum/n;
		System.out.println("Average of an array is "+avg);
		sc.close();

	}

}
