// ==========================================================
// 743. Network Delay Time
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 10 ms (Beats 87%)
// Memory     : 48.2 MB (Beats 83%)
// Link       : https://leetcode.com/problems/network-delay-time/
// ==========================================================

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
         int size=times.length;
         List<List<Pair>> adj= new ArrayList<>();
         for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
         }
         for(int i=0;i<size;i++){
            int u=times[i][0];
            int v=times[i][1];
            int w=times[i][2];
            adj.get(u).add(new Pair(v,w));
         }
         int dis[]=new int[n];
         Arrays.fill(dis,Integer.MAX_VALUE);
         dis[k-1]=0;
         PriorityQueue<Pair> q= new PriorityQueue<>((a,b)->a.we-b.we);
         q.add(new Pair(k,0));
         while(!q.isEmpty()){
            Pair p= q.poll();
            int node=p.ed;
            int w=p.we;
            if(dis[node-1]<w) continue;
            for(Pair i:adj.get(node)){
                int td=i.we+w;
                if(td<dis[i.ed-1]){
                    dis[i.ed-1]=td;
                    q.add(new Pair(i.ed,td));
                }
            }
         }
         int ans=0;
         for(int i=0;i<n;i++) ans=Math.max(ans,dis[i]);
         
         return ans==Integer.MAX_VALUE? -1:ans;
    }
}
class Pair{
    int ed;
    int we;
    Pair(int ed,int we){
        this.ed=ed;
        this.we=we;
    }
}