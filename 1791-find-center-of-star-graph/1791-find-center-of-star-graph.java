class Solution {
    public int findCenter(int[][] edges) {
        int u=edges[0][0];
        int v=edges[0][1];
        int res=0;
        for(int i=1;i<edges.length;i++){
                if(edges[i][0]==u){
                    res=u;
                    u=edges[i][0];
                }
                if(edges[i][1]==v){
                    res=v;
                    v=edges[i][1];
                }
                if(edges[i][0]==v){
                    res=v;
                    v=edges[i][0];
                }
                if(edges[i][1]==u){
                    res=u;
                    u=edges[i][1];
                }
        }
        return res;
    }
}