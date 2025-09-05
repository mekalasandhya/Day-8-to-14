package ArraysPrograms;

import java.util.Scanner;

public class NormalForLoop {

	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the array size:");
    int size=sc.nextInt();
    int[] a=new int[size];
    System.out.println("Enter the elements:");
    for(int i=0;i<size;i++) {
    a[i]=sc.nextInt();
    System.out.println("Elements in array is ");
    for( i=0;i<a.length;i++) {
    	System.out.println("element at index"+i+""+a[i]);
    }
    }
    sc.close();
  }
}