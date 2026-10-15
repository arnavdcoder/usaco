import java.util.*;
import java.io.*;

public class Where {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        char [][] Arr = new char[N][N];
        for (int i=0;i<N;i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String S = st.nextToken();
            for (int j=0;j<N;j++) {
                Arr[i][j] = S.charAt(j);
            }
        }
        HashSet<Character> Chars = new HashSet<Character>();
        ArrayList<Rect> Rects = new ArrayList<Rect>();
        for (int x1=0;x1<N;x1++) {
            for (int x2=x1+1;x2<N+1;x2++) {
                for (int y1=0;y1<N;y1++) {
                    for (int y2=y1+1;y2<N+1;y2++) {
                        Chars.clear(); boolean c1d=false;
                        char c1='0', c2='0';
                        int c1x=0, c1y=0, c2x=0, c2y=0;
                        for (int i=x1;i<x2;i++) {
                            for (int j=x1;j<x2;j++) {
                                if (!Chars.contains(Arr[i][j])) {
                                    if (!c1d) {
                                        c1d = true;
                                        c1 = Arr[i][j];
                                        Chars.add(c1);
                                        c1x = i;
                                        c1y = j;
                                    } else {
                                        c2 = Arr[i][j];
                                        Chars.add(c2);
                                        c2x = i;
                                        c2y = j;
                                    }
                                }
                                Chars.add(Arr[i][j]);
                            }
                        }
                        if (Chars.size()==2) {
                            boolean [][] visited = new boolean[N][N];
                            floodFill(Arr, c1x, c1y, c1, x1, x2, y1, y2, visited);
                            floodFill(Arr, c2x, c2y, c2, x1, x2, y1, y2, visited);
                            boolean a = check(Arr, c2, visited, x1, x2, y1, y2);
                            boolean b = check(Arr, c1, visited, x1, x2, y1, y2);
                            if ((a && !b)||(!a && b)) {
                                Rect r = new Rect(x1, x2, y1, y2);
                                Rects.add(r);
                                System.out.println(r.x1 + " " + r.x2 + " " + r.y1 + " " + r.y2);
                                System.out.println(a + "  " + b + " " + c1 + " " + c2);
                            }
                        }
                    }
                }
            }
            //int toSub = 0;
            for (int i=0;i<Rects.size()-1;i++) {
                for (int j=i+1;j<Rects.size();j++) {
                    if (Rects.get(i).x1>=Rects.get(j).x1 && Rects.get(i).x2<=Rects.get(j).x2 && Rects.get(i).y1>=Rects.get(j).y1 && Rects.get(i).y2<=Rects.get(j).y2) {
                        Rects.remove(Rects.get(i));
                    }
                    if (Rects.get(j).x1>=Rects.get(i).x1 && Rects.get(j).x2<=Rects.get(i).x2 && Rects.get(j).y1>=Rects.get(i).y1 && Rects.get(j).y2<=Rects.get(i).y2) {
                        Rects.remove(Rects.get(j));
                    }
                }
            }
            for (int i=0;i<Rects.size()-1;i++) {
                for (int j=i+1;j<Rects.size();j++) {
                    if (Rects.get(i).x1>=Rects.get(j).x1 && Rects.get(i).x2<=Rects.get(j).x2 && Rects.get(i).y1>=Rects.get(j).y1 && Rects.get(i).y2<=Rects.get(j).y2) {
                        Rects.remove(Rects.get(i));
                    }
                    if (Rects.get(j).x1>=Rects.get(i).x1 && Rects.get(j).x2<=Rects.get(i).x2 && Rects.get(j).y1>=Rects.get(i).y1 && Rects.get(j).y2<=Rects.get(i).y2) {
                        Rects.remove(Rects.get(j));
                    }
                }
            }
            pw.println(Rects.size());
            for (Rect r : Rects) {System.out.println(r.x1 + " " + r.x2 + " " + r.y1 + " " + r.y2);}
            pw.close();
        }
    }
    public static void floodFill(char [][] Arr, int startX, int startY, char color, int x1, int x2, int y1, int y2, boolean [][] visited) {
        if (Arr[startX][startY]!=color || visited[startX][startY]) {return;}
        visited[startX][startY] = true;
        if (startX>x1) {floodFill(Arr, startX-1, startY, color, x1, x2, y1, y2, visited);}
        if (startX<x2-1) {floodFill(Arr, startX+1, startY, color, x1, x2, y1, y2, visited);}
        if (startY>y1) {floodFill(Arr, startX, startY-1, color, x1, x2, y1, y2, visited);}
        if (startY<y2-1) {floodFill(Arr, startX, startY+1, color, x1, x2, y1, y2, visited);}
        return;
    }
    public static boolean check(char [][] Arr, char color, boolean [][] visited, int x1, int x2, int y1, int y2) {
        for (int i=x1;i<x2;i++) {
            for (int j=y1;j<y2;j++) {
                if (Arr[i][j]==color && !visited[i][j]) {return false;}
            }
        }
        return true;
    }
}
final class Rect {
    int x1, x2, y1, y2;
    public Rect(int a, int b, int c, int d) {
        this.x1 = a;
        this.x2 = b;
        this.y1 = c;
        this.y2 = d;
    }
}