class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int maxOne=0;
        int idx=0;
        for(int i=0;i<mat.length;i++){
            int c=0;
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==1){
                    c++;
                }
            }
            if(c>maxOne){
            maxOne=c;
            idx=i;
            }
           
        }
        int[] ans = new int[2];
        ans[0]=idx;
        ans[1]=maxOne;

        return ans;
        
    }
}