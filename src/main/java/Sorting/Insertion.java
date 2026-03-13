package Sorting;

public class Insertion {
    static void insertionSort(int[] arr){
        int n=arr.length;

        for(int i=1;i<n;i++){ // loop through the array
            int key=arr[i]; // select a key to compare with adjacent value;
            int j=i-1;     // define variable j to swap with key like arr[j+1]>key

            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];     // place bigger value at j and smaller at i;
                j--;
            }
            arr[j+1]=key;          // return

        }
        for (int i:arr){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args) {
           int nums[]={3,1,4,11,111,32};
           insertionSort(nums);
    }
}
