public class SubsetSum{
    static boolean subsetSum(int[] nums,int t){//nums={3,1,2},t:3
        int n=nums.length;//n=3
        boolean[][] dp=new boolean[n+1][t+1];//dp[3][3]
        for(int i=0;i<=n;i++)
            dp[i][0]=true;//dp[0][0],dp[1][0],dp[2][0],dp[3][0]==0
        for(int i=1;i<=n;i++){//n=3
            for(int j=1;j<=t;j++){//t=3
                if(nums[i-1]<=j)//nums[1-1]<=1 --> nums[0]<=1 -->3<=1 condition false
                //in case i=1,j=3
                    dp[i][j]=dp[i-1][j]||dp[i-1][j-nums[i-1]];//dp[1][3]=dp[0][3]||dp[0][3-nums[1-1]]
                    //dp[1][3]=dp[0][3]||dp[0][3-nums[0]]-->dp[1][3]=false||dp[0][3-nums[0]]
                    //dp[1][3]=false||dp[0][3-3]-->dp[1][3]=false||false
                else
                    dp[i][j]=dp[i-1][j];//dp[1][1]=dp[1-1][1]-->dp[1][1]=dp[0][1]
            }
        }
        return dp[n][t];
    }
    public static void main(String args[]){
        int[] nums={3,1,2};
        boolean ans=subsetSum(nums,3);
        System.out.println(ans);
    }
}