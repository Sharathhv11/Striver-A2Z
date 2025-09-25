import java.util.ArrayList;

public class MergeArrays{

    public void mergeBrute(int[] nums1, int m, int[] nums2, int n) {
        //^ time complexity = o(m+n)
        //^ space comepexity = o(m+n)
        ArrayList<Integer> list = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                list.add(nums1[i]);
                i++;
            } else {
                list.add(nums2[j]);
                j++;

            }
        }

        while (j < n) {
            list.add(nums2[j]);
            j++;
        }

        while (i < m) {
            list.add(nums1[i]);
            i++;
        }

        for (int x = 0; x < nums1.length; x++) {
            nums1[x] = list.get(x);
        }
    }

     public void mergeOptimal(int[] nums1, int m, int[] nums2, int n) {
         //^ time complexity = o(m+n)
        //^ space comepexity = o(1)
        int k = nums1.length-1;
        int i = m-1;
        int j = n-1;

        while( i>=0 && j>=0 ){
            if( nums1[i] >= nums2[j] ){
                nums1[k--] = nums1[i--];
            }else{
                nums1[k--] = nums2[j--];
            }
        }

        while( j>=0 ){
            nums1[k--] = nums2[j--];
        }
    }
}