import java.util.HashMap;
import java.util.Map;

public class XorSubarray {

     public int subarrayXorBrute(int nums[], int k){
        //^ brute force approach
        //^ time complexity will be o(n^2)
        int n = nums.length;
        int totalXors = 0;

        for( int i=0; i<n; i++ ){
            int cxor = 0;
            for( int j=i; j<n; j++ ){
                cxor ^= nums[j];
                if( cxor == k ){
                    totalXors++;
                }
            }
        }

        return totalXors;
     }

     public int subarrayXorOptimal(int nums[], int k) {
        
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        
        int totalXors = 0;
        
        int cxor = 0;
        
        for( int i=0; i<n; i++ ){
            cxor ^= nums[i];
            
            int reqNum = k ^ cxor;
            
            if( map.containsKey(reqNum)){
                totalXors += map.get(reqNum);
            }
            map.put(cxor,map.getOrDefault(cxor,0)+1);
        }
        
        return totalXors;
        
    }
    public static void main(String[] args) {
        int[] nums = {4, 2, 2, 6, 4};
        int k = 6;

        XorSubarray xorSubarray = new XorSubarray();
        int resultBrute = xorSubarray.subarrayXorBrute(nums, k);
        int resultOptimal = xorSubarray.subarrayXorOptimal(nums, k);
        System.out.println("Brute Force Result: " + resultBrute);
        System.out.println("Optimal Result: " + resultOptimal);

    }
}
