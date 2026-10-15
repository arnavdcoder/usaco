import java.util.*;
import java.io.*;

public class Arraydestruction {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        int [][] arr;
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            arr = new int[2][2*N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<2*N;i++) {
                int num = Integer.parseInt(st.nextToken());
                arr[0][i] = num;
            }
            Arrays.sort(arr[0]);
            for (int b=2*N-2;b>=0;b--) {
                StringBuilder ans = new StringBuilder();
                int X = arr[0][2*N-1]+arr[0][b];
                ans.append(X+"\n");
                ans.append(arr[0][2*N-1]+" "+arr[0][b]+"\n");
                int x = arr[0][2*N-1];
                boolean pos = true;
                arr[1][2*N-1] = arr[1][b] = 1;;
                int cur = 2*N-2;
                for (int i=0;i<N-1;i++) {
                    while (arr[1][cur]==1) cur--;
                    int des = x - arr[0][cur];
                    arr[1][cur] = 1;
                    int ind = binarySearch(arr, des, cur);
                    if (arr[0][ind]!=des || arr[1][ind]==1) {
                        pos = false;
                        break;
                    }
                    ans.append(arr[0][cur]+" "+arr[0][ind]+"\n");
                    arr[1][ind] = 1;
                    x = Math.max(arr[0][cur], arr[0][ind]);
                }
                if (pos) {
                    pw.println("YES");
                    pw.print(ans);
                    break;
                }
                if (b==0) {
                    pw.println("NO");
                    break;
                }
                Arrays.fill(arr[1], 0);
            }
        }
        pw.close();
        br.close();
    }
    public static int binarySearch(int [][] arr, int ele, int len) {
        int lo = 0;
        int hi = len-1;
        while (lo<hi) {
            int mid = (lo+hi)/2;
            if (arr[0][mid]>ele) {
                hi = mid-1;
            } else if (arr[0][mid]<ele || arr[1][mid]==1) {
                lo = mid+1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}