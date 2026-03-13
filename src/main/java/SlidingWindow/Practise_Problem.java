package SlidingWindow;

public class Practise_Problem {
    static int maximum_Sum(int arr[],int k){
        int n=arr.length;
        int maxsum=0;
        int window=0;
        for(int i=0;i<k;i++){
            window+=arr[i];
        }
        maxsum=window;
        for (int i=k;i<n;i++){
            window+=arr[i];
            window-=arr[i-k];
            if(window>maxsum){
                maxsum=window;
            }
        }
        return maxsum;

    }
    public static void main(String[] args) {
              int arr[]={2,1,31,11,12,12};
              int k=2;
        System.out.println(maximum_Sum(arr,k));
    }
}
