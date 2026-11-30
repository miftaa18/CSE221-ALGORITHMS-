//
import java.io.*;
import java.util.*;
public class taskA{
    public static void main (String[]args)throws Exception{
        BufferedReader br = new BufferedReader ( new InputStreamReader(System.in));
        PrintWriter pw= new PrintWriter (System.out);
        StringTokenizer st= new StringTokenizer (br.readLine());
        int n= Integer.parseInt (st.nextToken());
        int m= Integer.parseInt(st.nextToken());
        ArrayList<Integer>[]adj= new ArrayList [n+1];
 
        for (int i=1;i<=n;i++){
            adj[i]= new ArrayList<>();
        }
        for (int i=0;i<m;i++){
            st= new StringTokenizer (br.readLine());
            int u= Integer.parseInt(st.nextToken());
            int v= Integer.parseInt(st.nextToken());
            adj[u] .add(v);
            adj[v].add(u);
        }
        boolean [] visited= new boolean [n+1];
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        visited [1]= true;
        while (!q.isEmpty()){
            int u= q.poll();
 
            pw.print(u+" ");
            for (int v:adj[u]){
                if (!visited[v]){
                    visited [v]= true;
                    q.add(v);
                }
            }
        }
        pw.println();
        pw.flush();
    }
    }

import java.io.*;
import java.util.*;
public class taskB{
    static ArrayList<Integer>[]adj;
    static boolean visited[];
    static ArrayList<Integer>result;

    public static void dfs(int node){
        visited[node]= true;
        result.add(node);

        for (int i=0;i<adj[node].size(); i++){
            int next= adj[node].get(i);
            if(!visited[next]){
                dfs(next);
                    
                }
            }
        
    }
    public static void main (String[]args)throws Exception{
        BufferedReader br = new BufferedReader ( new InputStreamReader(System.in));
        PrintWriter pw= new PrintWriter (System.out);
        StringTokenizer st= new StringTokenizer (br.readLine());
        int n= Integer.parseInt (st.nextToken());

       int m= Integer.parseInt(st.nextToken());
     
      adj = new ArrayList[n+1];
      

        for (int i=1;i<=n;i++){
            adj[i]= new ArrayList<>();
        }

        int[] u= new int[m];
            int[] v= new int[m];
             st= new StringTokenizer (br.readLine());
        for (int i=0;i<m;i++){
u[i] = Integer.parseInt (st.nextToken());
        }
       st= new StringTokenizer (br.readLine());
        for (int i=0;i<m;i++){
            v[i]= Integer.parseInt(st.nextToken());
        }

        for(int i=0;i<m;i++){
            adj[u[i]].add(v[i]);
            adj[v[i]].add(u[i]);
       
                
            }
    visited = new boolean[n + 1];
     result = new ArrayList<>();

    dfs(1);

        for (int i = 0; i < result.size(); i++) {
            pw.print(result.get(i));

            if (i < result.size() - 1) {
                pw.print(" ");
            }
            
        }
      
        pw.flush();
    }
    }





//


import java.io.*;
import java.util.*;
public class taskC{
    static ArrayList<Integer>[]adj;
    static boolean visited[];
   static int[]parent;
   static int[] distance;


    public static void bfs(int source ){
      Queue<Integer>q= new LinkedList<>();
      visited[source]= true;
      distance[source]= 0;
      q.add(source);


      while (!q.isEmpty ()){
        int node = q.poll();
      

        for (int i=0;i<adj[node].size(); i++){
            int next= adj[node].get(i);
            if(!visited[next]){
               visited[next]= true;
               parent[next]= node;
               distance [next] = distance [node ]+1;
               q.add (next);
                    
                }
            }
    }

}
    public static void main (String[]args)throws Exception{
        BufferedReader br = new BufferedReader ( new InputStreamReader(System.in));
        PrintWriter pw= new PrintWriter (System.out);
        StringTokenizer st= new StringTokenizer (br.readLine());
        int n= Integer.parseInt (st.nextToken());

       int m= Integer.parseInt(st.nextToken());

       int s =Integer.parseInt(st.nextToken());

       int d= Integer.parseInt(st.nextToken());

     
      adj = new ArrayList[n+1];
      

        for (int i=1;i<=n;i++){
            adj[i]= new ArrayList<>();
        }

        int[] u= new int[m];
            int[] v= new int[m];
             st= new StringTokenizer (br.readLine());
        for (int i=0;i<m;i++){
u[i] = Integer.parseInt (st.nextToken());
        }
       st= new StringTokenizer (br.readLine());
        for (int i=0;i<m;i++){
            v[i]= Integer.parseInt(st.nextToken());
        }

        for(int i=0;i<m;i++){
            adj[u[i]].add(v[i]);
            adj[v[i]].add(u[i]);
       
            }

for (int i = 1; i <= n ;i++) {
            Collections.sort(adj[i]);
        }

        visited = new boolean[n + 1];
        parent = new int[n + 1];
        distance = new int[n + 1];

        Arrays.fill(parent, -1);
        Arrays.fill(distance, -1);

        bfs(s);

        if (!visited[d]) {
            pw.println(-1);
        } else {
            pw.println(distance[d]);
            ArrayList<Integer> path = new ArrayList<>();

            int current = d;

            while (current != -1) {
                path.add(current);
                current = parent[current];
            }

Collections.reverse(path);

            for (int i = 0; i < path.size(); i++) {
                pw.print(path.get(i));

         if (i < path.size() - 1) {
                    pw.print(" ");
        
        
                }
            }

            pw.println();
        }

pw.flush();
    }

}



















































//

import java.io.*;
import java.util.*;
public class taskG{
    static ArrayList<Integer>[]adj;
    static boolean visited[];
    static boolean path[];
    public static boolean dfs(int node){
        visited[node]= true;
        path[node] = true;
        for (int i=0;i<adj[node].size();i++){
            int next = adj[node].get(i);
            if (path[next]){
                return true;
            }
            if (!visited[next]){
                if(dfs(next)){
                    return true;
                }
            }
        }
        path[node] = false;
        return false;
    }
    public static void main (String[]args)throws Exception{
        BufferedReader br = new BufferedReader ( new InputStreamReader(System.in));
        PrintWriter pw= new PrintWriter (System.out);
        StringTokenizer st= new StringTokenizer (br.readLine());
        int n= Integer.parseInt (st.nextToken());
        int m= Integer.parseInt(st.nextToken());
      adj = new ArrayList[n+1];
        for (int i=1;i<=n;i++){
            adj[i]= new ArrayList<>();
        }
        for (int i=0;i<m;i++){
            st= new StringTokenizer (br.readLine());
            int u= Integer.parseInt(st.nextToken());
            int v= Integer.parseInt(st.nextToken());
            adj[u] .add(v);
          
        }
      visited= new boolean [n+1];
       path = new boolean[n+1];
       boolean cycle = false;
       for (int i=1; i<=n;i++){
        if (!visited[i]){
            if (dfs(i)){
                cycle= true;
                break;
                }
            }
        }
        if (cycle){
            pw.println("YES");
 
        }
        else{
            pw.println("NO");
        }
      
        pw.flush();
    }
    }
 


















































//
import java.io.*;
import java.util.*;
public class taskF{
    static ArrayList<Integer>[]adj;
    static boolean visited[];
    static int comp[];
    public static void dfs(int node,int id){
        visited[node]= true;
        comp[node] = id;
        for (int i=0;i<adj[node].size();i++){
            int next = adj[node].get(i);
        
            if (!visited[next]){
                dfs(next,id );
                    
                }
            }
        
    }
    public static void main (String[]args)throws Exception{
        BufferedReader br = new BufferedReader ( new InputStreamReader(System.in));
        PrintWriter pw= new PrintWriter (System.out);
        StringTokenizer st= new StringTokenizer (br.readLine());
        int n= Integer.parseInt (st.nextToken());
        int m= Integer.parseInt(st.nextToken());
        int p= Integer.parseInt(st.nextToken());
      adj = new ArrayList[n+1];
      visited= new boolean[n+1];
      comp= new int[n+1];

        for (int i=1;i<=n;i++){
            adj[i]= new ArrayList<>();
        }
        for (int i=0;i<m;i++){
            st= new StringTokenizer (br.readLine());
            int u= Integer.parseInt(st.nextToken());
            int v= Integer.parseInt(st.nextToken());
            adj[u] .add(v);
            adj[v].add(u);
          
        }
      int id=0;

       for (int i=1; i<=n;i++){
        if (!visited[i]){
          id++;
          dfs(i,id);
                
            }
       
        }
        for (int i=0;i<p;i++){
            st= new StringTokenizer(br.readLine());
            int x= Integer.parseInt(st.nextToken());
            int y= Integer.parseInt(st.nextToken());
            if(comp[x]==comp[y]){
                pw.println("YES");
            }
            else{
                pw.println("NO");
            }
        }
      
        pw.flush();
    }
    }

