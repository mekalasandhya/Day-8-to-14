package ArraysPrograms;
import java.util.Scanner;

public class FindingMaxValue {

	public static void main(String[] args) {
		//creation of scanner class
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		//creation of size of an array
        System.out.println("Enter the size of an array");
        int[] arr=new int[n];
        //reading an array elements 
        System.out.println("Enter the n elements");
        for(int i=0;i<n;i++) {
        	arr[i]=sc.nextInt();
        }
        //checking condition
        int max=arr[0];
        for(int i=1;i<n;i++) {
        	if(arr[i]>max) {
        	max=arr[i];
        	}
        }
        System.out.println("maximum value is"+max);
        sc.close();
  

	}

}
