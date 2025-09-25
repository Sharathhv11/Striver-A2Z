import java.util.*;

public class MergeIntervals {
     public int[][] mergeBrute(int[][] intervals) {
        
        Arrays.sort(intervals,(a, b) -> Integer.compare(a[0], b[0]));
        List<List<Integer>> mergedInterval = new ArrayList<>();

        int n = intervals.length;

        for( int i=0; i<n; i++ ){
            

            int startingi = intervals[i][0];
            int endingi = intervals[i][1];

            if( mergedInterval.size() > 0 && mergedInterval.get(mergedInterval.size()-1).get(1) >= endingi) continue;
            

            for( int j=i+1; j<n; j++ ){
                int startingj = intervals[j][0];
                int endingj = intervals[j][1];

                if( endingi >= startingj ){
                    endingi = Math.max(endingi,endingj);
                }else{
                    break;
                }

            }
            List<Integer> newInterval = new ArrayList<>();
            newInterval.add(startingi);
            newInterval.add(endingi);
            mergedInterval.add( newInterval);
        }


        int[][] result = new int[mergedInterval.size()][2];

        for( int i=0; i<mergedInterval.size(); i++ ){
            int interval[] = new int[2];

            List<Integer> storedInterval = mergedInterval.get(i);
            interval[0] = storedInterval.get(0);
            interval[1] = storedInterval.get(1);

            result[i] = interval;
        }
        return result;
      
    }

    public int[][] mergeOptimal(int[][] intervals){
        int n = intervals.length;

        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0], b[0]));
        List<List<Integer>> mergedIntervals = new ArrayList<>();

        for( int i=0; i<n; i++ ){
            int startingi = intervals[i][0];
            int endingi = intervals[i][1];

             List<Integer> subInterval = new ArrayList<>();
                subInterval.add(startingi);
                subInterval.add(endingi);

            if( mergedIntervals.size() == 0 ){
               
                mergedIntervals.add(subInterval);
            }else{
                List<Integer> prevInterval = mergedIntervals.remove(mergedIntervals.size()-1);

                if(prevInterval.get(1) >= startingi){
                    int prevEnding = prevInterval.remove(1);
                    prevInterval.add(Math.max(prevEnding,endingi));
                    mergedIntervals.add(prevInterval);
                }else{
                    mergedIntervals.add(prevInterval);

                    mergedIntervals.add(subInterval);
                }
            }
        }

        int[][] result = new int[mergedIntervals.size()][2];

        for( int i=0; i<mergedIntervals.size(); i++ ){
            int interval[] = new int[2];

            List<Integer> storedInterval = mergedIntervals.get(i);
            interval[0] = storedInterval.get(0);
            interval[1] = storedInterval.get(1);

            result[i] = interval;
        }
        return result;

    }

    public static void main(String[] args) {
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}}; 
        MergeIntervals merger = new MergeIntervals();
        int[][] mergedIntervals = merger.mergeOptimal(intervals);
        for (int[] interval : mergedIntervals) {
            System.out.println("[" + interval[0] + ", " + interval[1] + "]");
        }  
    }
}
