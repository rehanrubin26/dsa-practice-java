package Sorting;

import java.util.Scanner;

public class MergeSort {
    static void mergesort(int nums[],int low,int high){
       if(low<high){
           int mid=low+(high-low)/2;
           mergesort(nums,low,mid);
           mergesort(nums,mid+1,high);
           merge(nums,low,mid,high);
       }
    }
    static void merge(int nums[],int low,int mid,int high){
        int n1=low-mid+1;
        int n2=high-mid;
        int left[]=new int[n1];
        int right[]=new int[n2];
        for(int i=0;i<n1;i++){
            left[i]=nums[low+i];
        }
        for(int j=0;j<n2;j++){
            right[j]=nums[mid+j+1];
        }
        int i=0,j=0,k=low;
        while(i<n1&&j<n2){
            if(left[i]<=right[j]){
                nums[k++]=left[i++];

            }else{
                nums[k++]=right[j++];
            }
        }
        while (i<n1){
            nums[k++]=left[i++];
        }
        while (j<n2){
            nums[k++]=right[j++];
        }
    }

    public static void main(String[] args) {
       int arr[]={1,31,4,11,19,2};

        mergesort(arr,0,arr.length-1);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
