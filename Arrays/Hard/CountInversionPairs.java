import java.util.*;

public class CountInversionPairs {
   public static void main(String argu[]) {
    Solution sol = new Solution();

    // Test Case 1: Already sorted
    int[] nums1 = {1, 2, 3, 4, 5};
    System.out.println("Input: [1,2,3,4,5] -> Inversions: " + sol.countInversionPairs(nums1));

    // Test Case 2: Reverse sorted
    int[] nums2 = {5, 4, 3, 2, 1};
    System.out.println("Input: [5,4,3,2,1] -> Inversions: " + sol.countInversionPairs(nums2));

    // Test Case 3: Random small
    int[] nums3 = {2, 4, 1, 3, 5};
    System.out.println("Input: [2,4,1,3,5] -> Inversions: " + sol.countInversionPairs(nums3));

    // Test Case 4: With duplicates
    int[] nums4 = {1, 3, 2, 3, 1};
    System.out.println("Input: [1,3,2,3,1] -> Inversions: " + sol.countInversionPairs(nums4));

    // Test Case 5a: Single element
    int[] nums5 = {7};
    System.out.println("Input: [7] -> Inversions: " + sol.countInversionPairs(nums5));

    // Test Case 5b: Empty array
    int[] nums6 = {};
    System.out.println("Input: [] -> Inversions: " + sol.countInversionPairs(nums6));
}

}

class Solution {
    //^if 2 arrays are sorted example 
    //^[1,2,3] [0,1,2];

    //^ we can see the 1>0 means all the elements after the 1 also be greater then 0 so we add mid-i+1
    //^ while doing the merge sort we perform this operation to build the ultimate solution.
    
    //!time complexity = nlogn
    private int merger(int nums[], int low, int mid, int high) {
        ArrayList<Integer> temp = new ArrayList<>();

        int i = low;
        int j = mid + 1;
        int res = 0;

        while (i <= mid && j <= high) {
            if (nums[i] <= nums[j]) {
                temp.add(nums[i]);
                i++;
            } else {
                temp.add(nums[j]);
                res += mid - i + 1;
                j++;
            }
        }

        while (i <= mid) {
            temp.add(nums[i]);
            i++;
        }

        while (j <= high) {
            temp.add(nums[j]);
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {
            nums[low + k] = temp.get(k);
        }

        return res;
    }

    private int findInverionspvt(int[] nums, int low, int high) {
        if (low >= high)
            return 0;
        int mid = (low + high) / 2;

        int leftres = findInverionspvt(nums, low, mid);
        int rightres = findInverionspvt(nums, mid + 1, high);

        int subRes = merger(nums, low, mid, high);
        return subRes+leftres+rightres;
    }

    public int countInversionPairs(int[] nums) {
        int n = nums.length;
        int[] dupli = new int[n];
        for (int i = 0; i < n; i++)
            dupli[i] = nums[i];
        return findInverionspvt(dupli, 0, n - 1);
    }
}
