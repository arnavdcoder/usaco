import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        long [] bot, top;
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int g = Math.max(N, M);
            int l = Math.min(N, M);
            int kmax = 0;
            while (g>0 && l>0) {
                if (g==1 && l==1) break;
                if (l>g) {
                    l-=2;
                    g--;
                } else {
                    g-=2;
                    l--;
                }
                kmax++;
            }
            top = new long [N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                top[i] =Long.parseLong(st.nextToken());
            }
            bot = new long [M];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<M;i++) {
                bot[i] = Long.parseLong(st.nextToken());
            }
            long sum = 0;
            Arrays.sort(bot);
            Arrays.sort(top);
            int topl = N-1, topf = 0, topef = -1, topel = -1, topex = 0;
            int botl = M-1, botf = 0, botef = -1, botel = -1, botex = 0;
            pw.println(kmax);
            String S = "";
            for (int i=0;i<kmax;i++) {
                boolean condition = top[topl]-top[topf]==bot[botl]-bot[botf];
                if (top[topl]-top[topf]>bot[botl]-bot[botf] || (condition && topl-topf>botl-botf)) {
                    sum+=top[topl]-top[topf];
                    topl--;
                    topf++;
                    botex++;
                    botef = M/2 - botex/2;
                    botel = botef+botex-1;
                    if (botf<=botel && botf>=botef) botf = botel+1;
                    if (botl<=botel && botl>=botef) botl = botef-1;
                } else {
                    sum+=bot[botl]-bot[botf];
                    botl--;
                    botf++;
                    topex++;
                    topef = N/2 - topex/2;
                    topel = topef+topex-1;
                    if (topf<=topel && topf>=topef) topf = topel+1;
                    if (topl<=topel && topl>=topef) topl = topef-1;
                }
                S+=sum+" ";
            }
            pw.println(S);
        }
        pw.close();
    }
}