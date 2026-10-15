import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int N, M, K;
        int [][] Arr;
        int [][] Bin;
        int [][] Pre;
        long dif;
        String S;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            K = Integer.parseInt(st.nextToken());
            Arr = new int[N][M];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                for (int j=0;j<M;j++) {
                    Arr[i][j] = Integer.parseInt(st.nextToken());
                }
            }
            dif = 0;
            Bin = new int[N][M];
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                S = st.nextToken();
                for (int j=0;j<M;j++) {
                    Bin[i][j] = S.charAt(j) - '0';
                    Bin[i][j]*=2;
                    Bin[i][j]-=1;
                    dif+=Arr[i][j]*Bin[i][j];
                }
            }
            dif=Math.abs(dif);
            Pre = new int[N+1][M+1];
            for (int i=0;i<N+1;i++) {Pre[i][0]=0;}
            for (int i=0;i<M+1;i++) {Pre[0][i]=0;}
            for (int i=1;i<N+1;i++) {
                for (int j=1;j<M+1;j++) {
                    Pre[i][j] = Pre[i-1][j] + Pre[i][j-1] - Pre[i-1][j-1] + Bin[i-1][j-1];
                }
            }
            TreeSet<Integer> Numbers = new TreeSet<Integer>();
            for (int i=K;i<N+1;i++) {
                for (int j=K;j<M+1;j++) {
                    Numbers.add(Math.abs(Pre[i][j] - Pre[i-K][j] - Pre[i][j-K] + Pre[i-K][j-K]));
                }
            }
            //pw.println(Numbers);
            //pw.println(dif);
            //pw.println();
            boolean donePrint = false;
            Numbers.remove(0);
            for (int x : Numbers) {if (dif%x==0) {pw.println("YES");donePrint=true;break;}}
            if (!donePrint && dif==0) {pw.println("YES");donePrint=true;}
            if (!donePrint && Numbers.size()>1) {
                int one = Numbers.first();Numbers.remove(Numbers.first());
                int two = Numbers.first();
                if (dif > (one*two - one - two) && dif%gcd(one, two)==0) {
                    pw.println("YES");
                    donePrint=true;
                }
            }
            if (!donePrint) {pw.println("NO");}
        }
        pw.close();
        br.close();
    }
    public static int gcd(int a, int b) {
        int i = Math.min(a, b);
        for (i=i;i>0;i--) {
            if (a%i==0 && b%i==0) return i;
        }
        return 1;
    }
}