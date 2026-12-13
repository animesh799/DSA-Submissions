class Solution {
    public int findDuplicate(int[] nums) {

        int len=nums.length;

        for(int i=0;i<len;i++){

         //   if(nums[i]<0) continue;
            int num=Math.abs(nums[i])-1;
            if(nums[num]<0) return num+1;
            nums[num]=nums[num]*-1;
        //    System.out.println(num+" "+nums[i]);

        }

        return -1;
        
    }
}
