public class Practice {
    
}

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
