package TwoPointers;

class ValidPalindrome {
    static int arrays(int arr[]){
        return 0;

    }
    public boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        // Check if the string reads the same forward and backward
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;


    }

    public static void main(String[] args) {
        int []arr=new int[]{1,3,13,1};
        int ar=arrays(arr);
        System.out.println(ar);
    }
}