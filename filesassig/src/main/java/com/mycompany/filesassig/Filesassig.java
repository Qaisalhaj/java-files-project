package com.mycompany.filesassig;
import javax.swing.*;

public class Filesassig {

    public static void main(String[] args) {
        String str1 = JOptionPane.showInputDialog(null, "enter the elements :");
        String[] str2 = str1.split(",");
        
        int x [] = new int [str2.length];
        
        for (int i = 0; i < str2.length; i++) {
            x[i] = Integer.parseInt(str2[i]);
            
        }
        
        int A = Integer.parseInt(JOptionPane.showInputDialog(null, "chose your algo : \n 1-SelectionSort \n 2-bubbleSort \n 3-quicksort \n 4-heapshort "));
        String ALGO = "";
        switch (A) {
            case 1:
                SelectionSort(x);
                ALGO = "selectionSort";
                 String S = "";
        for (int i = 0; i < x.length; i++) {
            if (i!=x.length-1){
                S = S + x[i]+",";
            }
            else
                S = S+x[i];
            
        }
        JOptionPane.showMessageDialog(null, "your sorted Arr by :" + ALGO + " is : " + S);
                break;
            case 2:
                bubbleSort (x);
                ALGO = "bubbleSort";
                 String t = "";
        for (int i = 0; i < x.length; i++) {
            if (i!=x.length-1){
                t = t + x[i]+",";
            }
            else
                t = t+x[i];
            
        }
        JOptionPane.showMessageDialog(null, "your sorted Arr by :" + ALGO + " is : " + t);
                break;
            case 3:
                quickSort (x , 0 , x.length);
                ALGO = "quicksort";
                 String b = "";
        for (int i = 0; i < x.length; i++) {
            if (i!=x.length-1){
                b = b + x[i]+",";
            }
            else
                b = b+x[i];
            
        }
        JOptionPane.showMessageDialog(null, "your sorted Arr by :" + ALGO + " is : " + b);
                break;
            case 4:
                HeapSort H = new HeapSort();
                H.sort(x);
                ALGO = "heapSort";
                 String n = "";
        for (int i = 0; i < x.length; i++) {
            if (i!=x.length-1){
                n = n + x[i]+",";
            }
            else
                n = n+x[i];
            
        }
        JOptionPane.showMessageDialog(null, "your sorted Arr by :" + ALGO + " is : " + n);
                break;
            default:
                break;
        }
       
    }
    
    public static void SelectionSort( int[] number )
{
	int startIndex, minIndex, length, temp;
	length = number.length;

	for (startIndex = 0; startIndex <= length-2; startIndex++){
 		//each iteration of the for loop is one pass
		minIndex = startIndex;

		//find the smallest in this pass at position minIndex
		for (int i = startIndex+1; i <= length-1; i++) {
			if (number[i] < number[minIndex]) minIndex = i;
		}
		//exchange number[startIndex] and number[minIndex]
		temp				  = number[startIndex];
		number[startIndex] = number[minIndex];
		number[minIndex] 	  = temp;
	}
}

    public static void bubbleSort(int[] number) {

	int 		  temp, bottom, i; 
	boolean	  exchanged = true;
	bottom = number.length - 2;
	while (exchanged)  {		
		exchanged = false; 
		for (i = 0; i <= bottom; i++) {
			if (number[i] > number[i+1]) {
				temp		   = number[i];    //exchange
				number[i]   = number[i+1];
				number[i+1] = temp;
				exchanged = true; //exchange is made 
			}
		}		
		bottom--;
	}
}

    static int partition (int a[] , int p , int r){
        int temp [] = new int [(p - r)+1];
        int x = a[r];
        int i = p-1;
        for ( int j = p ; i <= r ; ++j){
            if (a[j] < x){
                temp[i++] = a[j];
            }
        }
        int N = i;
        temp [i++] = x;
        for (int t = p ; t <= r ; ++r){
            if (a[i]>x){
                temp[i++] = a[t];
            }
                
        }
        for (int y = p ; y <=r ; ++i){
            a[i]=temp[i-p];
        }
        return N;  
    }
    
    public static void quickSort( int[] number,  int low, int high ) {

	if ( low < high ) {

		int mid = partition( number, low, high );
		
		quickSort( number, low, mid-1 );
		quickSort( number, mid+1, high );
	}
}
    
   // Java program for implementation of Heap Sort

public static class HeapSort  {
	public void sort(int arr[])
	{
		int N = arr.length;

		// Build heap (rearrange array)
		for (int i = N / 2 - 1; i >= 0; i--)
			heapify(arr, N, i);

		// One by one extract an element from heap
		for (int i = N - 1; i > 0; i--) {
			// Move current root to end
			int temp = arr[0];
			arr[0] = arr[i];
			arr[i] = temp;

			// call max heapify on the reduced heap
			heapify(arr, i, 0);
		}
	}

	// To heapify a subtree rooted with node i which is
	// an index in arr[]. n is size of heap
	void heapify(int arr[], int N, int i)
	{
		int largest = i; // Initialize largest as root
		int l = 2 * i + 1; // left = 2*i + 1
		int r = 2 * i + 2; // right = 2*i + 2

		// If left child is larger than root
		if (l < N && arr[l] > arr[largest])
			largest = l;

		// If right child is larger than largest so far
		if (r < N && arr[r] > arr[largest])
			largest = r;

		// If largest is not root
		if (largest != i) {
			int swap = arr[i];
			arr[i] = arr[largest];
			arr[largest] = swap;

			// Recursively heapify the affected sub-tree
			heapify(arr, N, largest);
		}
	}
}
public void printArray(int arr[])
	{
		int r = arr.length;

		for (int i = 0 ; i < r ; ++i)
			System.out.print(arr[i] + " ");
		System.out.println();
	}

 /*public static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
        }
 }*/
}

