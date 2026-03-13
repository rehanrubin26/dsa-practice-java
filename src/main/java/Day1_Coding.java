import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Day1_Coding {
    // Question1 Earliest array
    // input [5,1,2,1,5]
    // output 1
    static int earliest(int nums[]) {
        int n = nums.length;
        int ans = -1;
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            if (set.contains(nums[i])) {
                return nums[i];
            }
            set.add(nums[i]);
        }
        return -1;
    }
}
 class Demo {
     public static void main(String[] args) {
         ExecutorService executorService = Executors.newFixedThreadPool(3);

         for (int i = 1; i <= 5; i++) {
             int taskid = i;
             executorService.execute(() -> {
                 System.out.println("Executing " + taskid + " by " + Thread.currentThread().getName());
             });

         }
         executorService.shutdown();
     }
 }

