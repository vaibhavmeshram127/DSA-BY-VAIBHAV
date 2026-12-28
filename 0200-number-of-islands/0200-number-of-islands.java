class Solution {
    public int numIslands(char[][] grid) {
        int row=grid.length;
        int column=grid[0].length;
        int[][] visited=new int[row][column];
        int count=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                if(visited[i][j]==0 && grid[i][j]=='1'){
                    bfs(i,j,visited,grid);
                    count++;
                }
            }
        }
        return count;

        
    }
    public void bfs(int row,int column,int[][] visited,char[][] grid){
        Queue<int[]> queue=new LinkedList<>();
        visited[row][column]=1;
        queue.add(new int[]{row,column});
        int m=grid.length;
        int n=grid[0].length;

        while(!queue.isEmpty()){
            int[] curr=queue.poll();
            int crow=curr[0];
            int ccolumn=curr[1];
            if(ccolumn-1>=0 && grid[crow][ccolumn-1]=='1' && visited[crow][ccolumn-1]==0){
                queue.add(new int[]{crow,ccolumn-1});
                visited[crow][ccolumn-1]=1;
            } 

            if(ccolumn+1<n && grid[crow][ccolumn+1]=='1' && visited[crow][ccolumn+1]==0){
                queue.add(new int[]{crow,ccolumn+1});
                visited[crow][ccolumn+1]=1;
            }
            if(crow-1>=0 && grid[crow-1][ccolumn]=='1' && visited[crow-1][ccolumn]==0){
                queue.add(new int[]{crow-1,ccolumn});
                visited[crow-1][ccolumn]=1;
            }  
            if(crow+1<m && grid[crow+1][ccolumn]=='1' && visited[crow+1][ccolumn]==0){
                queue.add(new int[]{crow+1,ccolumn});
                visited[crow+1][ccolumn]=1;
            } 



        }

    }
}