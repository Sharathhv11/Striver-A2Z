public class MinEdgesToConnectGraph {
    public static void main(String[] args) {
        int computers = 4;
        int[][] connections = {
            {0,1},
            {0,2},
            {1,2}
        };
    }
}

class Solution {
    public int makeConnected(int n, int[][] connections) {
        int k = connections.length; //length of edges 
        DisJointSet dsu = new DisJointSet(n);
        int extraEdges = 0;
        for( int i=0; i<k; i++ ){
            int[] connection = connections[i];
            extraEdges += dsu.unionByRank(connection[0],connection[1]);
        }
        int noOfCompo = 0 ;
        for( int i=0; i<n; i++ ){
            if( dsu.findParent(i) == i  )
                noOfCompo++;
        }

        if(extraEdges >= noOfCompo - 1)
            return noOfCompo-1;
        return -1;


    }
}