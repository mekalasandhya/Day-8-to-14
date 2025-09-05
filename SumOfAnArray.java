package ArraysPrograms;

import java.util.Scanner;

public class SumOfAnArray {

	public static void main(String[] args) {
		//****scanner class creation***
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the numbers of an Array");
    int n=sc.nextInt();
    //***array size creation***
    System.out.println("Enter the size of an Array");
    int[] arr=new int[n];
    //***initializing of an array element***
    int sum=0;
    System.out.println("Enter the"+n+"elements");
    //***reading an array elements***
    for(int i=0;i<arr.length;i++) {
    	arr[i]=sc.nextInt();
    	sum+=arr[i];
    }
    System.out.println("sum of array elements is "+sum);
    sc.close();

	}

}
