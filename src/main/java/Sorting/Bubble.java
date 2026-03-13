package Sorting;

public class Bubble {
    static void bubbleSort(int [] arr){
        int n=arr.length;
        for(int i=n-1;i>0;i--){
            for(int j=0;j<i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                arr[j+1]=temp;
                }
            }
        }
        for(int i:arr){
            System.out.print(i+" ");

        }
    }
    public static void main(String[] args) {
          int nums[]={4,3,1,42,2};
          bubbleSort(nums);
    }
}
