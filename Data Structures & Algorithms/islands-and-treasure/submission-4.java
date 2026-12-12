class Solution {
    public void islandsAndTreasure(int[][] grid) {

        int n=grid.length;
        int m=grid[0].length;

        Deque<Pair> queue=new ArrayDeque<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==0){
                  queue.offerLast(new Pair(i,j));
                }
                
            }
        }
        int dist=0;

        while(!queue.isEmpty()){
            int size=queue.size();
            dist++;

        //    printQueue(queue);



            for(int i=0;i<size;i++){
                Pair pair=queue.pollFirst();
                int x[]=new int[]{0,0,-1,1};
                int y[]=new int[]{-1,1,0,0};

                for(int j=0;j<4;j++){
                    int newRow=pair.x+x[j];
                    int newCol=pair.y+y[j];

                    if(newRow<0||newCol<0||newCol>=m||newRow>=n||grid[newRow][newCol]==-1||grid[newRow][newCol]!=Integer.MAX_VALUE) continue;
                    grid[newRow][newCol]=dist;
                    queue.offerLast(new Pair(newRow,newCol));

                }
            }

        }
        
    }

    class Pair{

        private int x,y;

        Pair(int x,int y){
            this.x=x;
            this.y=y;
        }
        
    }

    private void printQueue(Deque<Pair> queue) {
    System.out.print("Queue: [");

    for (Pair p : queue) {
        System.out.print("(" + p.x + "," + p.y + ") ");
    }

    System.out.println("]");
}
}
