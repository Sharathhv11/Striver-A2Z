import java.util.*;

public class FourSum {

    // ^Given an array nums of n integers, return an array of all the unique
    // quadruplets [nums[a], nums[b], nums[c], nums[d]] such that: //^ 0 <= a, b, c,
    // d < n
    // ^ a, b, c, and d are distinct.
    // ^ nums[a] + nums[b] + nums[c] + nums[d] == target
    // ^ You may return the answer in any order.
    public List<List<Integer>> fourSumBrute(int[] nums, int target) {
        // ! this finds the 4 elements that sums up to target
        // ! time complexity = O(n) & space Complexity = o(n) except return
        // ArrayList<>();
        Set<List<Integer>> set = new HashSet<>();

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    for (int l = k + 1; l < n; l++) {
                        int sum = nums[i] + nums[j] + nums[k] + nums[l];

                        if (sum == target) {
                            List<Integer> fourplets = new ArrayList<>();
                            fourplets.add(nums[i]);
                            fourplets.add(nums[j]);
                            fourplets.add(nums[k]);
                            fourplets.add(nums[l]);

                            set.add(fourplets);
                        }
                    }
                }
            }
        }

        List<List<Integer>> result = new ArrayList<>(set);
        return result;

    }

    public List<List<Integer>> fourSumOptimal(int[] nums, int target) {
        Arrays.sort(nums); // & logn
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {

            if (i != 0 && nums[i] == nums[i - 1])
                continue;

            for (int j = i + 1; j < n - 2; j++) {

                if (j > i + 1 && nums[j] == nums[j - 1])
                    continue;
                // this condition has to be changed

                int k = j + 1;
                int l = n - 1;

                while (k < l) {
                    long sum = (long) nums[i] + (long) nums[j] + (long) nums[k] + (long) nums[l];

                    if (sum == (long) target) {
                        List<Integer> triplets = new ArrayList<>();
                        triplets.add(nums[i]);
                        triplets.add(nums[j]);
                        triplets.add(nums[k]);
                        triplets.add(nums[l]);
                        result.add(triplets);

                        while (k < l && nums[k] == nums[k + 1])
                            k++;
                        while (l > k && nums[l] == nums[l - 1])
                            l--;

                        k++;
                        l--;

                    } else if (sum < target) {
                        k++;
                    } else {
                        l--;
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 2, 2, 2, 2 };
        int target = 8;

        FourSum sol = new FourSum();
        List<List<Integer>> result = sol.fourSumBrute(nums, target);
        System.out.println(result);
    }
}
