import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {

        long max1 = 0;
        long max2 = 0;

        // Find two largest absolute values
        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val >= max1) {
                max2 = max1;
                max1 = val;
            } 
            else if (val > max2) {
                max2 = val;
            }
        }

        // Replace one element with +100000 or -100000
        return 100000L * max1 * max2;
    }
}