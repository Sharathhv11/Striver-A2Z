

class DisJointSet{
    int[] parent;
    int[] rank;
    int[] size;
    public DisJointSet(int n){
        //^ 1 based index graph 
        this.rank = new int[n+1];
        this.parent = new int[n+1];
        this.size = new int[n+1];
        
        for( int i=1; i<=n; i++ ){
            parent[i] = i;
            size[i] = 1;
        }
    } 

    //^ this function performs finding the parent as well as the path compression
    public int findParent(int i){
        if( parent[i] == i )
            return i;
        
        int p = findParent(parent[i]);
        parent[i] = p;
        return p;
    }

    public void unionByRank(int i,int j){
        int parentOfi = findParent(i);
        int parentOfj = findParent(j);

        int rankOfi = rank[parentOfi];
        int rankOfj = rank[parentOfj];

        if( parentOfi == parentOfj ) return;

        if( rankOfi > rankOfj ){
            parent[parentOfj] = parentOfi;
        }else if( rankOfj > rankOfi ){
            parent[parentOfi] = parentOfj;
        }else{
            parent[parentOfj] = parentOfi;
            rank[parentOfi]++;
        }
    }

     public void unionBySize(int i,int j){
        int parentOfi = findParent(i);
        int parentOfj = findParent(j);

        int sizeOfi = size[parentOfi];
        int sizeOfj = size[parentOfj];

        if( parentOfi == parentOfj ) return;

        if( sizeOfi > sizeOfj ){
            parent[parentOfj] = parentOfi;
            size[parentOfi]+=size[parentOfj];
        }else{
            parent[parentOfi] = parentOfj;
            size[parentOfj] += size[parentOfi];
        }
    }

    public boolean sameComponent(int i,int j){
        return findParent(i) == findParent(j);
    }
}


class Provinces {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        DisJointSet dsu = new DisJointSet(n);
        for( int i=1; i<=n; i++ ){
            for( int j=1; j<=n; j++ ){
                if( isConnected[i-1][j-1] == 1 )
                dsu.unionByRank(i,j);
            }
        }

        int count = 0;
        for( int i=1; i<=n; i++ ){
            if( dsu.findParent(i) == i )
                count++;
        }

        return count;
    }
}