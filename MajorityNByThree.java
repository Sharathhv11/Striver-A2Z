import java.util.*;
public class MajorityNByThree {
    public static void main(String[] args) {
        int[] nums = {3,3,3,3,2,2,2,2,6,7};
        Solution sol = new Solution();
        List<Integer> result = sol.majorityElementBrute(nums);
        System.out.println(result);
    }
}


class Solution{
    public List<Integer> majorityElementBrute(int[] nums){
        List<Integer> result = new ArrayList<>();

        Map<Integer,Integer> map = new HashMap<>();

        int n = nums.length;
        for( int i=0; i<n; i++ ){
            int num = nums[i];
            map.put(num,map.getOrDefault(num, 0)+1);
        }

        for( int i : map.keySet()){
            if( map.get(i) > n/3)
                result.add(i);
        }


        return result;
    }
}