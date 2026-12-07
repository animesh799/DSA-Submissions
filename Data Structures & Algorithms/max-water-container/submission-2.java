class Solution {
    public int maxArea(int[] heights) {
        int p1=0,p2=heights.length-1;
        int result=0;

        while(p1<p2){
            result=Math.max(result,(p2-p1)*Math.min(heights[p1],heights[p2]));

            if(heights[p1]<heights[p2]){
                p1++;
            }else if(heights[p2]<heights[p1]){
                p2--;
            }else{
                p1++;
                p2--;
            }

        }

        return result;
        
    }
}
