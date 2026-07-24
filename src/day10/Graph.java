package day10;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Graph {
    ArrayList<ArrayList<Integer>> adj;
    Graph(int V) {
        adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }
    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    void printGraph() {
        for (int i = 0; i < adj.size(); i++) {
            System.out.print(i + "->");
            for (int neighbor : adj.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }
        void bfs(int start,int V){
            Queue<Integer>q=new LinkedList<>();
            boolean visted[]=new boolean[V];
            q.offer(start);
            visted[start]=true;
            while (!q.isEmpty()){
                int node=q.poll();
                System.out.println(node);
                for(int negh:adj.get(node)){
                    if(!visted[negh]){
                        q.offer(negh);
                        visted[negh]=true;
                    }
                }
            }
    }

    public static void main(String[] args){
        Graph g=new Graph(4);
        g.addEdge(0,1);
        g.addEdge(0,2);
        g.addEdge(1,3);
        g.addEdge(2,3);
        g.printGraph();
        System.out.println("BFS Traversal:");
        g.bfs(0,4);
    }
}