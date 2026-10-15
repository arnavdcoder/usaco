import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int [] a = new int[N];
            st = new StringTokenizer(br.readLine());
            long suma = 0, sumb = 0;
            PriorityQueue<Integer> q = new PriorityQueue<>();
            for (int i=0;i<N;i++) {
                a[i] = Integer.parseInt(st.nextToken());
                suma+=a[i];
            }
            Arrays.sort(a);
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<M;i++) {
                int x =-Integer.parseInt(st.nextToken());
                sumb-=x;
                q.add(x);
            }
            if(suma!=sumb) {
                pw.println("nO");
                continue;
            } if (suma==sumb && q.peek()==-1) {
                pw.println("yES");
                continue;
            }
            int ind = N-1;
            while (ind>=0 && q.peek()!=-1) {
                while (ind>=0 && a[ind]==-q.peek()) {
                    q.poll();
                    ind--;
                }
                if (q.size()==0) {break;}
                int x = -q.poll();
                int one = -(x/2);
                int two = -((x+1)/2);
                q.add(one);
                q.add(two);
            }
            pw.println(ind==-1 || a[ind]==1 ? "yEs" : "nO");
        }
        pw.close();
        br.close();
    }
}