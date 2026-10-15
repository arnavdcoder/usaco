import java.util.*;
import java.io.*;

public class Walking {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int N, K, ans;
        char [][] Arr;
        boolean RF, DF;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            K = Integer.parseInt(st.nextToken());
            Arr = new char[N][N];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                String S = st.nextToken();
                for (int j=0;j<N;j++) {
                    Arr[i][j] = S.charAt(j);
                }
            }
            ans = 0;
            RF = true;DF=true;
            for (int i=1;i<N;i++) {
                if (Arr[0][i]=='H') {RF=false;}
                if (Arr[i][0]=='H') {DF=false;}
            } for (int i=1;i<N;i++) {
                if (Arr[i][N-1]=='H') {RF=false;}
                if (Arr[N-1][i]=='H') {DF=false;}
            }
            if (RF) {ans++;} if (DF) {ans++;}
            //pw.println(u+1 + " " + ans);
            if (K>1) {
                for (int i=1;i<N-1;i++) {
                    RF=true;DF=true;
                    for (int j=1;j<i;j++) {
                        if (Arr[0][j]=='H') {RF=false;}
                        if (Arr[j][0]=='H') {DF=false;}
                    } for (int j=0;j<N;j++) {
                        if (Arr[j][i]=='H') {RF=false;}
                        if (Arr[i][j]=='H') {DF=false;}
                    } for (int j=i+1;j<N;j++) {
                        if (Arr[N-1][j]=='H') {RF=false;}
                        if (Arr[j][N-1]=='H') {DF=false;}
                    } if (RF) {ans++;} if (DF) {ans++;}
                }
            }
            //pw.println((u+1) + " " + (ans-2)); 
            if (K==3) {
                for (int i=1;i<N-1;i++) {
                    for (int j=1;j<N-1;j++) {
                        RF=true;DF=true;
                        for (int k=1;k<i;k++) {
                            if (Arr[0][k]=='H') {RF=false;}
                            if (Arr[k][0]=='H') {DF=false;}
                        } for (int k=0;k<j;k++) {
                            if (Arr[k][i]=='H') {RF=false;}
                            if (Arr[i][k]=='H') {DF=false;}
                        } for (int k=i;k<N;k++) {
                            if (Arr[j][k]=='H') {RF=false;}
                            if (Arr[k][j]=='H') {DF=false;}
                        } for (int k=j+1;k<N;k++) {
                            if (Arr[k][N-1]=='H') {RF=false;}
                            if (Arr[N-1][k]=='H') {DF=false;}
                        } if (RF) {ans++;} if (DF) {ans++;}
                    }
                }
            }
            pw.println(ans);
        }
        br.close();
        pw.close();
    }
}