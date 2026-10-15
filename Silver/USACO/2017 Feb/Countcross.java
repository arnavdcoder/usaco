import java.util.*;
import java.io.*;

public class Countcross {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //br = new BufferedReader(new FileReader("countcross.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //pw = new PrintWriter(new FileWriter("countcross.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = nextInt(st);
        int K = nextInt(st);
        int R = nextInt(st);
        char [][] Arr = new char[(2*N)-1][(2*N)-1];
        //for (char [] A : Arr) {Arrays.fill(A, '.');}
        int [][] Cs = new int [K][2];
        for (int i=0;i<R;i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = convert(nextInt(st));
            int y1 = convert(nextInt(st));
            int x2 = convert(nextInt(st));
            int y2 = convert(nextInt(st));
            if (y1==y2) {
                Arr[(x1+x2)/2][y1] = '#';
            } else {
                Arr[x1][(y1+y2)/2] = '#';
            }
        }
        for (int i=0;i<K;i++) {
            st = new StringTokenizer(br.readLine());
            Cs[i][0] = convert(nextInt(st));
            Cs[i][1] = convert(nextInt(st));
        }
        int ans = 0;
        for (int i=0;i<K-1;i++) {
            for (int j=i+1;j<K;j++) {
                boolean [][] visited = new boolean[(2*N)-1][(2*N)-1];
                if (!floodFill(Cs[i][0], Cs[i][1], Cs[j][0], Cs[j][1], Arr, visited, N)) {
                    System.out.println(Cs[i][0] + " " + Cs[i][1]+ " " + Cs[j][0]+" "+Cs[j][1]);
                    ans++;
                    
                }
            }
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
    public static int nextInt(StringTokenizer st) {
        return Integer.parseInt(st.nextToken());
    }
    public static int convert(int a) {
        return 2*(a-1);
    }
    public static boolean floodFill(int sx, int sy, int dx, int dy, char [][] Arr, boolean [][] visited, int N) {
        if (sx==dx && sy==dy) {
            System.out.println("hi");
            return true;
        }
        visited[sx][sy] = true;
        boolean a = false, b = false, c = false, d = false;
        if (sx>1 && !visited[sx-2][sy] && Arr[sx-1][sy]!='#') {System.out.println("a");a = floodFill(sx-2, sy, dx, dy, Arr, visited, N);}
        if (sx<2*(N-3) && !visited[sx+2][sy] && Arr[sx+1][sy]!='#') {System.out.println("b");b = floodFill(sx+2, sy, dx, dy, Arr, visited, N);}
        if (sy>1 && !visited[sx][sy-1] && Arr[sx][sy-1]!='#') {System.out.println("c");c = floodFill(sx, sy-2, dx, dy, Arr, visited, N);}
        if (sy<2*(N-3) && !visited[sx][sy+1] && Arr[sx][sy+1]!='#') {System.out.println("d");d = floodFill(sx, sy+2, dx, dy, Arr, visited, N);}
        System.out.println(a+" "+b+" "+c+" "+d);
        return a||b||c||d;
    }
}