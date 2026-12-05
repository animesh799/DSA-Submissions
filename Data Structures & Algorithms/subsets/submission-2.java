class Solution {
    private List<List<Integer>> result;
    public List<List<Integer>> subsets(int[] nums) {
        result=new ArrayList<>();

        find(0,nums,new HashSet<>());
        return result;

        
    }

    private void find(int idx,int[] nums,Set<Integer> set){
        if(idx==nums.length){
            List<Integer> newList=new ArrayList<>();
            newList.addAll(set);
            result.add(newList);
            return;
        }

        int num=nums[idx];
        set.add(num);
        find(idx+1,nums,set);
        set.remove(num);
        find(idx+1,nums,set);
    }
}
