package Recursion;

import java.util.Arrays;

public class SelectionSort {
	public static void main(String[] args) {
		int[] arr = {4,3,2,1};
		System.out.println(Arrays.toString(arr));
		selection_sort(arr, 0, 0, arr.length-1);
		System.out.println(Arrays.toString(arr));
	}
	
	static void selection_sort(int[] arr, int i, int maxIndex, int j) {
		if(j==0) {
			return;
		}
		
		if(i<=j) {
			if(arr[i]>arr[maxIndex]) {
				selection_sort(arr, i+1, i, j);
				}else {
					selection_sort(arr, i+1, maxIndex, j);
					}
		}else {
			int temp = arr[maxIndex];
			arr[maxIndex] = arr[j];
			arr[j] = temp;
			
			selection_sort(arr, 0, 0, j-1);
		}
		
	}

}
