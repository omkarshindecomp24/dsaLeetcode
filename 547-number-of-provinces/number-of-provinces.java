class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[] visited =new boolean[isConnected.length];
        int count=0;
        for(int i=0;i<isConnected.length;i++){
              if(!visited[i]){
                count++;
                dfs(i,isConnected,visited);
              }
        }
        return count;
    }
    void bfs(int k,int[][] isConnected,boolean[] visited){
         Queue<Integer> q=new ArrayDeque<>();
         q.offer(k);
         visited[k]=true;
         while(!q.isEmpty()){
            int n=q.poll();
             for(int i=0;i<isConnected[0].length;i++){
                if(isConnected[n][i]==1 && !visited[i]){
                    visited[i]=true;
                    q.offer(i);
                   
                }
             }
         }

    }
    void dfs(int n,int[][] isConnected,boolean[] visited){
       
         visited[n]=true;
             for(int i=0;i<isConnected[0].length;i++){
                if(isConnected[n][i]==1 && !visited[i]){
                    visited[i]=true;
                     dfs(i,isConnected,visited);
                   
                }
             }
         }

    }