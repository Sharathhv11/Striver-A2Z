import java.util.*;
public class PascalTriangle{
    public static void main(String argu[]){
        int numRows = 5;

        Solution pascal = new Solution();
    
    }
}
/*

1) print the pascalTriangle for numRows rows 
2) print nth row of the pascal Triangle
3) printi,j th element of the pascal triangle

 */

class Solution{

    //^ type one problem ex: i,jth element can be find using (i-1)C(j-1)
    public long pascalElementAt(int row,int col){
        //^ time complexity will o(col)
        long result = 1;
        for( int i=0; i<col; i++ ){
            result *= ( row-i );
            result /= (i+1);
        }
        return result;
    }

    //^ type 2 problem ith row : solution nth row will have the n elements
    //^ formual for generating the ith row is ans*((row-col)/col)
    public List<Integer> pascalRow(int n){
        //^ time complexity is o(n)
        List<Integer> res = new ArrayList<>();
        res.add(1);
        int ans = 1;
        for( int i=1; i<n; i++ ){
            ans*= (n-i);
            ans/=(i);
            res.add(ans);
        }

        return res;
    }


    public List<List<Integer>> pascalTriangleBrute(int numRows){
        //^this function generatess the pascal triangle in brute force manner
        //^ time complexity = o(n*n)

        List<List<Integer>> triangle = new ArrayList<>();

        for( int i=0; i<numRows; i++ ){
            List<Integer> ithRow = new ArrayList<>();
            for( int j=0; j<=i; j++  ){
                if( j == 0 || j == i ){
                    ithRow.add(1);
                }else{
                    List<Integer> prevRow = triangle.get(i-1);
                    int x = prevRow.get(j-1) ;
                    int y = prevRow.get(j);
                    ithRow.add(x+y);
                }
            }
            triangle.add(ithRow);
        }


        return triangle;

    }
    
}