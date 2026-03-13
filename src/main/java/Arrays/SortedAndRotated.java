package Arrays;

public class SortedAndRotated {
    static boolean sorted(int arr[]){
        int n=arr.length;
        for(int i=1;i<n;i++){
            if(arr[i-1]>arr[i]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={1,1,3,-4};
        boolean ans=sorted(arr);
        System.out.println("The array is sorted = "+ans);
    }
}
