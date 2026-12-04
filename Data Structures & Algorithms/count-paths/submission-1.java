class Solution {
    public int uniquePaths(int m, int n) {

        int arr[]=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=1;
        }

        for(int i=1;i<m;i++){
            int prev=1;
          for(int j=1;j<n;j++){
             int curr=prev+arr[j];
             arr[j]=curr;
             prev=curr;
          }
        }

        return arr[n-1];
        
    }
}
