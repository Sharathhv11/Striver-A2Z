import java.util.*;

public class SubarraySum0 {

    public int maxLengthBrute(int[] nums) {
        // ^ solves the problem in brute force manner
        // ^ time complexity will be o(n^2)

        int n = nums.length;

        int maxL = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += nums[j];
                if (sum == 0) {
                    maxL = Math.max(maxL, j - i + 1);
                }
            }
        }
        return maxL;
    }

    public int maxLengthOptimal(int nums[]) {

        //^ compute the cumulative sum and store the first occurence of the sum in the map
        //^ if the sum occurs again then it means the subarray between the two indices has sum 0
        //^ time complexity will be o(n) and space complexity will be o(n)
        
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        int maxL = 0;
        map.put(0, -1);
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];
            if (map.containsKey(sum)) {
                maxL = Math.max(maxL, i - map.get(sum));
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }

        }
        return maxL;
    }

    public static void main(String argu[]) {
        int nums[] = { 15, -2, 2, -8, 1, 7, 10, 23 };

        SubarraySum0 sol = new SubarraySum0();
        int result = sol.maxLengthBrute(nums);
        System.out.println(result);

    }
}