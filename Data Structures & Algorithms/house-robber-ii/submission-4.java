class Solution {
    public int rob(int[] nums) {

        if(nums.length==1) return nums[0];


        int dp[]=new int[nums.length];
        int result=0;
        for(int i=0;i<nums.length-1;i++){
            if(i==0){
                dp[i]=nums[i];
            }else{
                int prev=0;
                if(i-2>=0){
                    prev=dp[i-2];
                }
                dp[i]=Math.max(dp[i-1],nums[i]+prev);
                
            }
            result=Math.max(result,dp[i]);

        }

    //    for(int i=0;i<nums.length;i++){
    //      System.out.print(dp[i]+" ");

    //      System.out.println("");
    //    }




        for(int i=1;i<nums.length;i++){
            if(i==1){
                dp[i]=nums[i];
            }else{
                int prev=0;
                if(i-2>=1){
                    prev=dp[i-2];
                }
                dp[i]=Math.max(dp[i-1],nums[i]+prev);
                
            }
            result=Math.max(result,dp[i]);

        }

        return result;

        
        
    }
}
