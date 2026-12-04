class Solution {
         public int subMatSum(int pre[][], int r1,int c1,int r2,int c2){
            int t1=(r1-1>=0)?pre[r1-1][c2]:0;            
            int l1=(c1-1>=0)?pre[r2][c1-1]:0;            
            int cr1=(r1-1>=0 && c1-1>=0)?pre[r1-1][c1-1]:0;
            return pre[r2][c2]-t1-l1+cr1;            
         }
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int R=mat.length;
        int C=mat[0].length;
        int pre[][]=new int[R][C];
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
               int top=(i-1>=0)?pre[i-1][j]:0;
               int left=(j-1>=0)?pre[i][j-1]:0;
               int cor=(i-1>=0 && j-1>=0)?pre[i-1][j-1]:0;
                pre[i][j]=mat[i][j]+top+left-cor;
            }
        }
         int ans[][]=new int[R][C];
         for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                int r1=(i-k>=0)?i-k:0;
                int c1=(j-k>=0)?j-k:0;
                int r2=(i+k<R)?i+k:R-1;
                int c2=(j+k<C)?j+k:C-1;
                ans[i][j]=subMatSum(pre,r1,c1,r2,c2);
            }
         }
         return ans;
    }
}