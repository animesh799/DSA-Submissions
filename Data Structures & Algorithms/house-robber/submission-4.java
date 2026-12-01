class Solution {
    public int rob(int[] nums) {

        int len=nums.length;

        if(len==1) return nums[0];
        if(len==2) return Math.max(nums[0],nums[1]);

        int max_2=nums[0];
        int max_1=Math.max(nums[0],nums[1]);
        int max=0;
        for(int i=2;i<nums.length;i++){
            max=Math.max(max_2+nums[i],max_1);
            max_2=max_1;
            max_1=max;

            System.out.println(max_1+" "+max_2+" "+max);
        }

        return max;
        
    }
}
