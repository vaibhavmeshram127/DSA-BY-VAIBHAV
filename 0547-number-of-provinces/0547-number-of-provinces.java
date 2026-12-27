class Solution {
    public int findCircleNum(int[][] isConnected) {
        int len=isconnected.length;
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<len;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<len;i++){
            for(int j=0;j<len;j++){
                if(isconnecte[i][j]==1 && i=!j){
                    add.get(i).add(j);
                }
            }
        }
        boolean[] visited=new booelan[len];
        int count=0;
        for(int i=0;i<len;i++){
            if(visited[i]==false)){
                bfs(i,adj,visited);
                count++;
            }

        }

        
    }
    public void bfs(int node ,List<List<Integer>> adj,boolean[] visisted){
        Queue<Integer> queue=new LinkedList<>();
        visited[node]=True;
        queue.add(node);
        while(!queue.isEmpty()){
            int current=queue.poll();
            for(int side:adj.get(node)){
                visited[side]==True;
                queue.add(side);
            }
        }
    }
}