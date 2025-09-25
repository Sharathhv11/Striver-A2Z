import java.util.*;
public class MajorityElementNBy3 {

    public List<Integer> majorityElementsBrute(int[] nums){
        List<Integer> result = new ArrayList<>();

        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for( int i=0; i<n; i++ ){
            int count = map.getOrDefault(nums[i],0);
            map.put(nums[i],count+1);

            if( count == (n/3))
                result.add(nums[i]);
        }


        return result;
    }

     public List<Integer> majorityElementKadans(int[] nums) {

        //^ this function canceal outs the majority element with other elements ex 1,1,1,1,2,2,2,2,3,3
        //^remaining nums after cancelation 1,1,2,2

        List<Integer> result = new ArrayList<>();

        int count1 = 0;
        int elem1 = 0;

        int count2 = 0;
        int elem2 = 0;

        for(int i=0; i<nums.length; i++){

            if(count1 == 0 && nums[i] != elem2){
                count1 = 1;
                elem1 = nums[i];
            }else if(count2 == 0 && nums[i] != elem1) {
                count2 = 1;
                elem2 = nums[i];
            }else if(nums[i] == elem1){
                count1++;
            }else if(nums[i] == elem2){
                count2++;
            }else{
                count1--;
                count2--;
            }
        }
        int n = nums.length;

        count1 = 0;
        count2 = 0;

        for( int i=0; i<n; i++ ){
            if( nums[i] == elem1 )
                count1++;
            else if( nums[i] == elem2 )
                count2++;
        }


        if(count1 > (n/3)){

            result.add(elem1);
        }
         if(count2 > (n/3)){

            result.add(elem2);
        }

        return result;
     }
}
