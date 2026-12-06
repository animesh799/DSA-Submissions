class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int m=matrix.length;
        int n=matrix[0].length;

        int len=m*n-1;

        int start=0,end=len;

        while(start<=end){
            int mid=(start+end)/2;



            int row=mid/n;
            int col=mid%n;

            int num=matrix[row][col];

       //     System.out.println(num);


            if(num==target){
                return true;
            }else if(num<target){
                start=mid+1;
            }else{
                end=mid-1;
            }

        //    System.out.println(start+" "+end+" "+mid+" "+num);



        }

        return false;
        
    }
}
