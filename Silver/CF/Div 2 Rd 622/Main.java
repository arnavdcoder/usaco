import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int N = Integer.parseInt(br.readLine());
        int[] a = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; ++i) {
            a[i] = Integer.parseInt(st.nextToken());
        }

        int[] less = new int[N], more = new int[N];
        Stack<Integer> s = new Stack<>();

        // Calculate less array
        for (int i = 0; i < N; ++i) {
            while (!s.isEmpty() && a[s.peek()] >= a[i]) s.pop();
            less[i] = s.isEmpty() ? -1 : s.peek();
            s.push(i);
        }

        long[] l = new long[N];
        for (int i = 0; i < N; ++i) {
            if (less[i] == -1) {
                l[i] = (long) (i + 1) * a[i];
            } else {
                l[i] = l[less[i]] + (long) (i - less[i]) * a[i];
            }
        }

        // Clear the stack for reuse
        s.clear();

        // Calculate more array
        for (int i = N - 1; i >= 0; --i) {
            while (!s.isEmpty() && a[s.peek()] >= a[i]) s.pop();
            more[i] = s.isEmpty() ? N : s.peek();
            s.push(i);
        }

        long[] r = new long[N];
        for (int i = N - 1; i >= 0; --i) {
            if (more[i] == N) {
                r[i] = (long) (N - i) * a[i];
            } else {
                r[i] = r[more[i]] + (long) (more[i] - i) * a[i];
            }
        }

        // Find the optimal index
        int bi = 0;
        for (int i = 0; i < N; ++i) {
            if (l[i] + r[i] - a[i] > l[bi] + r[bi] - a[bi]) bi = i;
        }

        // Construct the result array
        int[] ans = new int[N];
        int ind = bi;

        while (ind >= 0) {
            for (int i = less[ind] + 1; i <= ind; ++i) {
                ans[i] = a[ind];
            }
            ind = less[ind];
        }

        ind = bi;
        while (ind < N) {
            for (int i = more[ind] - 1; i >= ind; --i) {
                ans[i] = a[ind];
            }
            ind = more[ind];
        }

        // Output the result
        for (int i = 0; i < N; ++i) {
            pw.print(ans[i]);
            if (i < N - 1) pw.print(" ");
        }
        pw.println();

        pw.close();
    }
}
