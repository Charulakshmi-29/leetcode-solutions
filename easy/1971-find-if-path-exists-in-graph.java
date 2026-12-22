// 1971. Find if Path Exists in Graph
// Difficulty: Easy
// Topics: Depth-First Search, Breadth-First Search, Union-Find, Graph Theory
// Problem: https://leetcode.com/problems/find-if-path-exists-in-graph/

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        return dfs(source , destination ,adj,visited);
    }
    public boolean dfs(int source ,int destination,List<List<Integer>> adj,boolean[] visited){
        if( source == destination){
            return true;
        }
        if(visited[source]){
            return false;
        }
        visited[source] = true;
        for(int neighbour : adj.get(source)){
            if(dfs(neighbour,destination , adj , visited)){
                return true;
            }
        }
        return false;
    }
}
