import java.util.*;
import java.io.*;

public class Icy {
    public static int [] f(int startX, int startY, Node [][] Arr, int N) {
        int [] toReturn = new int[2]; int Area = 1;int Perimeter = 0;int toAddP = 4;
        Arr[startX][startY].visited = true;
        if (startX!=0 && Arr[startX-1][startY].isNode) {
            toAddP--;
            if (!Arr[startX-1][startY].visited) {
                int [] Use = f(startX-1, startY, Arr, N).clone();
                Area+=Use[0];
                Perimeter+=Use[1];
            }
        }
        if (startX!=N-1 && Arr[startX+1][startY].isNode) {
            toAddP--;
            if (!Arr[startX+1][startY].visited) {
                int [] Use = f(startX+1, startY, Arr, N).clone();
                Area+=Use[0];
                Perimeter+=Use[1];
            }
        }
        if (startY!=N-1 && Arr[startX][startY+1].isNode) {
            toAddP--;
            if (!Arr[startX][startY+1].visited) {
                int [] Use = f(startX, startY+1, Arr, N).clone();
                Area+=Use[0];
                Perimeter+=Use[1];
            }
        }
        if (startY!=0 && Arr[startX][startY-1].isNode) {
            toAddP--;
            if (!Arr[startX][startY-1].visited) {
                int [] Use = f(startX, startY-1, Arr, N).clone();
                Area+=Use[0];
                Perimeter+=Use[1];
            }
        }
        Perimeter+=toAddP;
        toReturn[0] = Area;
        toReturn[1] = Perimeter;
        return toReturn;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("perimeter.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("perimeter.out"));
        StringTokenizer st;
        int N = Integer.parseInt(br.readLine());
        Node [][] Arr = new Node[N][N];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int j=0;j<N;j++) {
                Arr[i][j] = new Node(S.charAt(j));
            }
        }
        int a = 0;
        int p = Integer.MAX_VALUE;
        for (int i=0;i<N;i++) {
            for (int j=0;j<N;j++) {
                if (Arr[i][j].isNode && !Arr[i][j].visited) {
                    int [] Ans = f(i, j, Arr, N).clone();
                    if (Ans[0]>a) {
                        a = Ans[0];
                        p = Ans[1];
                    } else if (Ans[0]==a) {
                        p = Math.min(p, Ans[1]);
                    }
                }
            }
        }
        pw.println(a + " " + p);
        pw.close();
        br.close();
    }
}
final class Node {
    boolean isNode;
    boolean visited;
    public Node(char c) {
        if (c=='#') this.isNode=true;
        else isNode = false;
        this.visited = false;
    }
}