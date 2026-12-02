class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer,Integer> freqMap=new HashMap<>();

        int max=0;

        for(int i=0;i<nums.length;i++){

            int num=nums[i];
            int freq=freqMap.getOrDefault(num,0);

            freqMap.put(num,freq+1);

            max=Math.max(max,freqMap.get(num));
        }
        
        // System.out.println(max);
        // System.out.println(freqMap);

        List<Integer> buckets[]=new List[max+1];

        for(Integer key:freqMap.keySet()){
            int value=freqMap.get(key);
            if(buckets[value]==null) buckets[value]=new ArrayList<>();
            buckets[value].add(key);
        }

        int result[]=new int[k];
        int count=0;

        for(int i=buckets.length-1;i>=0;i--){
            if(buckets[i]==null) continue;
            for(Integer num:buckets[i]){
                result[count]=num;
                count++;
            }
            if(count==k) break;
        }






        return result;
        
    }
}
