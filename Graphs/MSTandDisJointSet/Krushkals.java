import java.util.Arrays;

public class Krushkals {
     public int kruskalsMST(int V, int[][] edges) {
        //^ MlogM
        Arrays.sort(edges,(e1,e2) -> e1[2]-e2[2]);
        
        //! import DSU implementation 
        DisJointSet dsu = new DisJointSet(V);
        int mst = 0;
        
        //^ O(M*4Alpha)
        for( int i=0; i<edges.length; i++ ){
            int[] edge = edges[i];
            
            if( !dsu.sameComponent(edge[0],edge[1])){
                mst += edge[2];
            }
            dsu.unionByRank(edge[0],edge[1]);
        }
        
        return mst;
        
    }

    public static void main(String[] args) {
        int[][] edges = {
    {5, 3, 3},
    {1, 0, 15},
    {1, 3, 16},
    {4, 0, 6},
    {4, 5, 18},
    {5, 0, 16},
    {3, 0, 20},
    {3, 2, 16}
};
    
    Krushkals sol = new Krushkals();
    System.out.println(sol.kruskalsMST(6, edges));
    }
}
