import java.util.*;
import java.io.*;

public class Cowfrisbee {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        int [] arr = new int[N];
        long ans = 0;
        Stack<Integer> stack = new Stack<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        for (int i=0;i<N;i++) {
            while (!stack.isEmpty() && arr[stack.peek()]<arr[i]) {
                int ind = stack.pop();
                ans+=(i-ind+1);
            }
            stack.push(i);
        }
        stack.clear();
        for (int i=N-1;i>=0;i--) {
            while (!stack.isEmpty() && arr[stack.peek()]<arr[i]) {
                int ind = stack.pop();
                ans+=(ind-i+1);
            }
            stack.push(i);
        }
        pw.println(ans);
        pw.close();
    }
}
