import java.util.*;
class DSU {
    int[] rank;
    int[] parent;
    int[] size;

    public DSU(int n) {
        this.rank = new int[n];
        this.parent = new int[n];
        this.size = new int[n];
        Arrays.fill(size, 1);

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    public int findParent(int u) {
        if (parent[u] == u)
            return u;
        parent[u] = findParent(parent[u]);
        return parent[u];
    }

    public int unionByRank(int u, int v) {
        int upu = findParent(u);
        int upv = findParent(v);

        if (upu == upv)
            return 1;

        int ranku = rank[upu];
        int rankv = rank[upv];

        if (ranku > rankv) {
            parent[upv] = upu;
        } else if (ranku < rankv) {
            parent[upu] = upv;
        } else {
            parent[upu] = upv;
            rank[upu]++;
        }

        return 0;
    }

    public void unionBySize(int node1, int node2) {
        int upNode1 = findParent(node1);
        int upNode2 = findParent(node2);

        if (upNode1 == upNode2)
            return;

        int size1 = size[upNode1];
        int size2 = size[upNode2];

        if (size1 < size2) {
            parent[upNode1] = upNode2;
            size[upNode2] += size1;
        } else {
            parent[upNode2] = upNode1;
            size[upNode1] += size2;
        }
    }

    public boolean sameComponent(int u, int v) {
        return findParent(u) == findParent(v);
    }
}

class Solution {
    public int largestIsland(int[][] grid) {

        int largest = 0;

        int n = grid.length;
        DSU dsu = new DSU(n * n);

        int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 } };
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int node = n * i + j;
                        for (int[] direction : directions) {
                            int nRow = i + direction[0];
                            int nCol = i + direction[1];

                            if (nRow >= 0 && nRow < n && nCol >= 0 && nCol < n && grid[nRow][nCol] == 1) {
                                int nNode = n * nRow + nCol;
                                if (dsu.findParent(node) != dsu.findParent(nNode))
                                    dsu.unionBySize(node, nNode);
                            }
                        }
                    
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                
                int node = n*i + j;
                int parent = dsu.findParent(node);
                int latesti = 0;
                if( grid[i][j] == 1) {
                    latesti = dsu.size[parent];
                    // System.out.println(latesti);
                }else{

                    HashSet<Integer> set = new HashSet<>();
                    for (int[] direction : directions) {
                            int nRow = i + direction[0];
                            int nCol = i + direction[1];

                            if (nRow >= 0 && nRow < n && nCol >= 0 && nCol < n && grid[nRow][nCol] == 1) {
                                int nNode = n * nRow + nCol;
                                System.out.println(nNode);
                                int nParent = dsu.findParent(nNode); 
                                if( !set.contains(nParent) ){
                                    latesti += dsu.size[nParent];
                                    set.add(nParent);
                                }
                            }
                        }
                    latesti++;
                    // System.out.println(latesti);
                    
                }

                largest = Math.max(largest,latesti);
            }
        }

        return largest;

    }
}


class Practice{
    public static void main(String argu[]){
        int[][] test = {{1,0},{0,1}};
        Solution sol = new Solution();
        int result = sol.largestIsland(test);
        System.out.println(result);
    }
}