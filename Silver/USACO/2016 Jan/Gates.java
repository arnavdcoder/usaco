import java.util.*;
import java.io.*;

public class Gates {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("gates.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("gates.out"));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        String S = st.nextToken();
        char [][] Arr = new char [4*N+1][4*N+1];
        int posX = 2*N;
        int posY = 2*N;
        //for (char [] A : Arr) {Arrays.fill(A, '.');}
        Arr[posX][posY] = '#';
        for (char C : S.toCharArray()) {
            if (C=='N') {
                Arr[posX][posY+1]='#';
                Arr[posX][posY+2]='#';
                posY+=2;
            } else if (C=='S') {
                Arr[posX][posY-1]='#';
                Arr[posX][posY-2]='#';
                posY-=2;
            } else if (C=='E') {
                Arr[posX+1][posY]='#';
                Arr[posX+2][posY]='#';
                posX+=2;
            } else {
                Arr[posX-1][posY]='#';
                Arr[posX-2][posY]='#';
                posX-=2;
            }
        }
        //for (char [] x : Arr) {pw.println(Arrays.toString(x));}
        boolean [][] visited = new boolean[Arr.length][Arr.length];
        //for (boolean [] v : visited) {Arrays.fill(v, false);}
        int ans = 0;
        for (int i=0;i<Arr.length;i++) {
            for (int j=0;j<Arr.length;j++) {
                if (!visited[i][j] && Arr[i][j]=='\u0000') {
                    ans++;
                    floodFill(Arr, visited, i, j);
                }
            }
        }
        ans--;
        pw.println(ans);
        pw.close();
    }
    public static void floodFill(char [][] Arr, boolean [][] visited, int x, int y) {
        visited[x][y] = true;
        if (x>0 && !visited[x-1][y] && Arr[x-1][y]=='\u0000') {floodFill(Arr, visited, x-1, y);}
        if (y>0 && !visited[x][y-1] && Arr[x][y-1]=='\u0000') {floodFill(Arr, visited, x, y-1);}
        if (x<Arr.length-1 && !visited[x+1][y] && Arr[x+1][y]=='\u0000') {floodFill(Arr, visited, x+1, y);}
        if (y<Arr.length-1 && !visited[x][y+1] && Arr[x][y+1]=='\u0000') {floodFill(Arr, visited, x, y+1);}
    }
}