package Recursion;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		int[] arr = {4,3,2,1};
		System.out.println(Arrays.toString(arr));
		bubble(arr, 0, arr.length-1);
		System.out.println(Arrays.toString(arr));
		
	}
	
	static void bubble(int[] arr, int i, int j) {
		if(j==0) {
			return;
		}
		
		if(i==j) {
			bubble(arr, 0, j-1);
			return;
		}
		
		if(arr[i]>arr[j]) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			
		}
		
		bubble(arr, i+1, j);
	}

}
