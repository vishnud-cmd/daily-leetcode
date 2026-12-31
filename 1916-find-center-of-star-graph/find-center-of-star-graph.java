class Solution {
    public int findCenter(int[][] edges) {
        int m=edges.length;
        int n=edges[0].length;
        int max=0;
        for(int[] x:edges){
            max=Math.max(max,x[0]);
            max=Math.max(max,x[1]);
        }
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=max;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] x:edges){
            int u=x[0];
            int v=x[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int res=0;
        for(int i=0;i<=max;i++){
            if(adj.get(i).size()==max-1){
                res=i;
            }
        }
        return res;
    }
}