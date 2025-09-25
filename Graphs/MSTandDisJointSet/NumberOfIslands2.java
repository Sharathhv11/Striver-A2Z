import java.util.*;

class DSU{
    int[] rank;
    int[] parent;
    public DSU(int n){
        this.rank = new int[n];
        this.parent = new int[n];

        for( int i=0; i<n; i++ ){
            parent[i] = i;
        }
    }

    public int findParent(int u){
        if( parent[u] == u )
            return u;
        parent[u] = findParent(parent[u]);
        return parent[u];
    }

    public int unionByRank(int u,int v){
        int upu = findParent(u);
        int upv = findParent(v);

        if( upu == upv ) return 1;

        int ranku = rank[upu];
        int rankv = rank[upv];

        if( ranku > rankv ){
            parent[upv] = upu;
        }else if( ranku < rankv ){
            parent[upu] = upv;
        }else{
             parent[upu] = upv;
             rank[upu]++;
        }

        return 0;
    }

    public boolean sameComponent(int u,int v){
        return findParent(u) == findParent(v);
    }
}

public class NumberOfIslands2 {
    public static void main(String[] args) {
        // Test Case 1
        int m1 = 3, n1 = 3;
        int[][] pos1 = {{0,0},{0,1},{1,2},{2,1}};
        System.out.println("Test Case 1: " + numIslands2(m1, n1, pos1)); // [1,1,2,3]

        // Test Case 2
        int m2 = 3, n2 = 3;
        int[][] pos2 = {{0,0},{0,1},{1,2},{2,1},{1,1}};
        System.out.println("Test Case 2: " + numIslands2(m2, n2, pos2)); // [1,1,2,3,1]

        // Test Case 3
        int m3 = 1, n3 = 1;
        int[][] pos3 = {{0,0}};
        System.out.println("Test Case 3: " + numIslands2(m3, n3, pos3)); // [1]

        // Test Case 4
        int m4 = 3, n4 = 3;
        int[][] pos4 = {{0,0},{0,0},{1,1},{1,1},{2,2}};
        System.out.println("Test Case 4: " + numIslands2(m4, n4, pos4)); // [1,1,2,2,3]

        // Test Case 5
        int m5 = 3, n5 = 3;
        int[][] pos5 = {{0,0},{0,1},{1,1},{2,1},{2,2}};
        System.out.println("Test Case 5: " + numIslands2(m5, n5, pos5)); // [1,1,1,1,1]
    }

    // Stub for numIslands2 (replace with your actual implementation)
    public static List<Integer> numIslands2(int m, int n, int[][] positions) {
        List<Integer> result = new ArrayList<>();

        DSU dsu = new DSU(m*n);
        int count = 0;
        HashSet<Integer> set = new HashSet<>();

        int[][] directions = {{0,-1},{-1,0},{0,1},{1,0}};

        for( int[]position : positions ){
            int row = position[0];
            int col = position[1];

            int node = n*row + col;
            if (set.contains(node)) {
                result.add(count);
                continue;
            }
            count++;

            for( int[] direction : directions ){
                int nRow  = row + direction[0];
                int nCol = col + direction[1];

                int nNode = n*nRow+nCol;
                if( nRow >=0 && nRow < m && nCol >=0 && nCol <n   &&  set.contains(nNode) ){
                    if( dsu.findParent(node) != dsu.findParent(nNode)){
                        dsu.unionByRank(node, nNode);
                        count--;
                    }
                }

            }
            result.add(count);
            set.add(node);
            
        }


        return result;
    }
}
