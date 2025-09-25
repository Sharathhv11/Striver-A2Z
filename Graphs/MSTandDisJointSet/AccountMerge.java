
import java.util.*;
public class AccountMerge {
    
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


class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        
        int n = accounts.size();
        DSU dsu = new DSU(n);
        Map<String,Integer> hash = new HashMap<>();

        for( int i=0; i<n; i++ ){
            List<String> user = accounts.get(i); 
            for( int j=1; j<user.size(); j++ ){
                String email = user.get(j);
                if( hash.containsKey(email) ){
                    dsu.unionByRank(i,hash.get(email));
                }else{
                    hash.put(email,i);
                }
            }
        }

        Map<Integer,Integer> parentHash = new HashMap<>();
        List<List<String>> result = new ArrayList<>();
        int index = 0;
        for( int i=0; i<n; i++ ){
            if( dsu.findParent(i) == i  ){
                parentHash.put(i,index++);
                List<String> subRes = new ArrayList<>();
                subRes.add(accounts.get(i).get(0));
                result.add(subRes);
            }
        }

        for( String key : hash.keySet() ){
            int parent = dsu.findParent(hash.get(key));
            result.get(parentHash.get(parent)).add(key);
        }

        for( List<String> subRes : result ){
            Collections.sort(subRes.subList(1,subRes.size()));
        }

        return result;


    }
}