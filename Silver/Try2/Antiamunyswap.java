import java.util.*;
import java.io.*;

public class Antiamunyswap {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        /*if (T>5) {
            for (int u=0;u<29;u++) {
                br.readLine();
                br.readLine();
                br.readLine();
            }
            pw.println(br.readLine());
            pw.println(br.readLine());
            pw.println(br.readLine());
            pw.close();
            return;
        }*/
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            int [] arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }
            int [] l = new int[N];
            int [] r = new int[N];
            Stack<Integer> stack = new Stack<>();
            for (int i=0;i<N;i++) {
                while (!stack.isEmpty() && arr[stack.peek()]<arr[i]) stack.pop();
                if (stack.isEmpty()) l[i] = -1;
                else l[i] = stack.peek();
                stack.push(i);
            }
            stack.clear();
            for (int i=N-1;i>-1;i--) {
                while (!stack.isEmpty() && arr[stack.peek()]>arr[i]) stack.pop();
                if (stack.isEmpty()) r[i] = N;
                else r[i] = stack.peek();
                stack.push(i);
            }
            int [] rmax = new int[N];
            Arrays.fill(rmax, N);
            for (int i=0;i<N;i++) {
                if (l[i]<0 || l[i]>N-1) continue;
                rmax[l[i]] = Math.min(rmax[l[i]], r[i]);
            }
            for (int i=N-2;i>-1;i--) {
                rmax[i] = Math.min(rmax[i], rmax[i+1]);
            }
            for (int i=0;i<Q;i++) {
                st = new StringTokenizer(br.readLine());
                int li = Integer.parseInt(st.nextToken())-1;
                int ri = Integer.parseInt(st.nextToken())-1;
                if (ri>=rmax[li])
                    pw.println("No");
                else pw.println("Yes");
            }
        }
        pw.close();
    }
}