class Solution {
    public int[][] updateMatrix(int[][] mat) {
        Queue<int[]> q=new LinkedList<>();
        int m=mat.length;
        int n=mat[0].length;
        int[][] res=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j]==0){
                    q.add(new int[]{i,j});
                    res[i][j]=0;
                }
                else{
                    res[i][j]=-1;
                }
            }
        }

        int[][] dir={{0,1},{1,0},{-1,0},{0,-1}};

        while(!q.isEmpty()){
            int[] curr=q.poll();
            int r=curr[0];
            int c=curr[1];
            for(int[] nei:dir){
                int new_r=r+nei[0];
                int new_c=c+nei[1];
                if(new_r>=0 && new_r<m && new_c>=0 && new_c<n && res[new_r][new_c]==-1){
                    res[new_r][new_c]=res[r][c]+1;
                    q.add(new int[]{new_r,new_c});
                }
            }
        }
        return res;

    }
}