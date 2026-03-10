public class HouseRobber {
    static public int rob(int[] nums){//nums length=4 such[3,7,9,2]
        if(nums.length==1)
            return nums[0];
        if(nums.length==2)
            return Math.max(nums[0],nums[1]);
        int dp[]=new int[nums.length];//dp length 4 
        dp[0]=nums[0];
        dp[1]= Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++){
            dp[i]=Math.max(nums[i]+dp[i-2],dp[i-1]);
        }
        return dp[nums.length-1];//returning dp array stored values index[0,1,2,3]
    }
    public static void main(String args[]){
        int num[]={3,7,9,2};
        System.out.println(rob(num));
    }
}
