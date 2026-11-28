/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
/*
import java.util.*;

public class Main {
    public static void main(String[] args) {
     int[][] edgeList = {{1,2},{2,3},{1,3},{3,5},{5,6}};
     int v = 6;
     int e = 5;
     int start = 1;
     int end = 6;
     List<List<Integer>> graph = new ArrayList<>();
     for(int i=0;i<=v;i++){
      graph.add(new ArrayList<>());
     }
     for(int[] edge : edgeList){
      graph.get(edge[0]).add(edge[1]);
      graph.get(edge[1]).add(edge[0]);
     }
     Queue<Integer> queue = new ArrayDeque<>();
     boolean[] visited = new boolean[v+1];
     int[] distance = new int[v+1];
     Arrays.fill(distance,-1);
     queue.add(start);
     visited[start]=true;
     distance[start]=0;
     int finalDistance = -1;
     while(!queue.isEmpty()){
      int top = queue.poll();
      if(top==end) finalDistance = distance[top]-1;
      for(int neigh : graph.get(top)){
        if(!visited[neigh]){
          visited[neigh]=true;
          distance[neigh]=distance[top]+1;
          queue.add(neigh);
        }
      }
     }
     System.out.printf("The number of vertices between %d and %d is %d",start,end,finalDistance);
    }
}
*/
class Solution {
    public int maxDepth(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        if(root!=null) q.offer(root);
        int level = 0;
        while(!q.isEmpty()){
            int s = q.size();
            for(int i=0; i<s; i++){
                TreeNode node = q.poll();
                if(node.left!=null){
                    q.add(node.left);
                }
                if(node.right!=null){
                    q.add(node.right);
                }
            }
            level++;
        }
        return level;
    }
}
