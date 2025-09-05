package ArraysPrograms;
import java.util.Scanner;

public class FindingMinValue {

	public static void main(String[] args) {
		// creating the scanner class 
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		//creating size of an array
		System.out.println("enter the size of an array");
		int[] arr=new int[n];
		//reading elements 
        for(int i=0;i<n;i++) {
        	arr[i]=sc.nextInt();
        	}
        //checking condition to find minimum value
        int min=arr[0];
        for(int i=0;i<n;i++) {
        	if(arr[i]<min) {
        	min=arr[i];
        	}
        }
        System.out.println("minimum value is "+min);
        sc.close();
	}

}
