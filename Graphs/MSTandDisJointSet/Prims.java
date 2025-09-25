
import java.util.*;
public class Prims {
    
    public int findMST(int n,int[][] edges){
        
        List<List<Pair>> graph = new ArrayList<>();
        
        for( int i=0; i<n; i++ )
            graph.add(new ArrayList<>());

        for( int edge[] : edges ){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            graph.get(u).add(new Pair(v, wt));
            graph.get(v).add(new Pair(u, wt));
        }

        Comparator<Pair> comp = (p1,p2) -> p1.weight - p2.weight;
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(comp);
        minHeap.add(new Pair(0, 0));
        int mst = 0;

        boolean[] visited = new boolean[n];

        while( !minHeap.isEmpty() ){
            Pair cnode = minHeap.poll();
            int node = cnode.node;
            int weight = cnode.weight;

            if( visited[node] )continue;
            visited[node] = true;

            mst += weight;

            for( Pair adj : graph.get(node) ){
                if( !visited[adj.node] )
                    minHeap.add(adj);
            }

        }

        return mst;
    }


    public static void main(String[] args) {
        int[][] edges = {
            {0,1,2},
            {0,3,6},
            {1,3,8},
            {1,2,3},
            {1,4,5},
            {2,4,7}
        };

        Prims sol = new Prims();
        int result = sol.findMST(5,edges);
        System.out.println(result);
    }
}


