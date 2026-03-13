package Arrays;

class Reverse {

    static int min_distance(int[] nums) {
        int lastPos = -1;
        int lastNeg = -1;
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                if (lastNeg != -1) {
                    minDist = Math.min(minDist, i - lastNeg);
                }
                lastPos = i;
            } else if (nums[i] < 0) {
                if (lastPos != -1) {
                    minDist = Math.min(minDist, i - lastPos);
                }
                lastNeg = i;
            }
        }

        return (minDist == Integer.MAX_VALUE) ? -1 : minDist;
    }
}
//{0, -1, 0, 2, 0}));
