import java.util.*;
public class ThreeSum{

    //^Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.
    //^Notice that the solution set must not contain duplicate triplets.

    public List<List<Integer>> threeSumBrute(int[] nums){
       
        HashSet<List<Integer>> set = new HashSet<>();

        int n = nums.length;

        for( int i=0; i<n; i++ ){
            for( int j=i+1; j<n; j++ ){
                for( int k=j+1; k<n; k++ ){
                    int sum = nums[i] + nums[j] + nums[k];

                    if( sum == 0 )
                        {
                            List<Integer> triplets = new ArrayList<>();
                            triplets.add(nums[i]);
                            triplets.add(nums[j]);
                            triplets.add(nums[k]);
                            Collections.sort(triplets);
                            set.add(triplets);
                        }
                }
            }
        }

         List<List<Integer>> result = new ArrayList<>(set);


        return result;
    }

    public List<List<Integer>> threeSumOptimal(int[] nums){
        
        Arrays.sort(nums); //& logn 
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        for( int i=0; i<n; i++ ){
            if( i != 0 && nums[i] == nums[i-1]) continue;

            int j = i+1;
            int k = n-1;

           

            while( j < k ){
                int sum = nums[i] + nums[j] + nums[k];
                
                if( sum == 0  ){
                    List<Integer> triplets = new ArrayList<>();
                    triplets.add(nums[i]);
                    triplets.add(nums[j]);
                    triplets.add(nums[k]);

                    while( j < k ){
                        j++;
                        if( nums[j] != nums[j-1]) break;
                    }

                    while( k > j ){
                        k--;
                        if( nums[k]  != nums[k+1])break;
                    }
                    result.add(triplets);
                   
                }else if( sum < 0){
                    j++;
                }else{
                   k--;
                }
            }
            

        }



        return result;
    }
    public static void main(String[] args) {
        int nums[] = {-1,0,1,2,-1,-4};
        ThreeSum sol = new ThreeSum();
        List<List<Integer>> result = sol.threeSumOptimal(nums);
        System.out.println(result);
    }
}

