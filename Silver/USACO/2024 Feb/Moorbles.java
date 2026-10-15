import java.util.*;
import java.io.*;

public class Moorbles {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            //int [] even = new int[M];
            ArrayList<Integer> evenarr = new ArrayList<>();
            //int [] odd = new int[M];
            ArrayList<Integer> oddarr = new ArrayList<>();
            int [] best = new int[M];
            for (int i=0;i<M;i++) {
                st = new StringTokenizer(br.readLine());
                int maxEven = 0;
                int minEven = 1002;
                int maxOdd = 0;
                int minOdd = 1001;
                for (int j=0;j<K;j++) {
                    int x = Integer.parseInt(st.nextToken());
                    if (x%2==0) {
                        maxEven = Math.max(maxEven, x);
                        minEven = Math.min(minEven, x);
                    }
                    else {
                        maxOdd = Math.max(maxOdd, x);
                        minOdd = Math.min(minOdd, x);
                    }
                }
                //even[i] = maxOdd==0 ? minEven : -maxOdd;
                evenarr.add(maxOdd==0 ? minEven : -maxOdd);
                //odd[i] = maxEven==0 ? minOdd : -maxEven;
                oddarr.add(maxEven==0 ? minOdd : -maxEven);
            }
            best[M-1] = 0;
            int ogbest = best[M-1];
            int max = best[M-1];
            for (int i=M-2;i>=0;i--) {
                //best[i] = ogbest + Math.max(even[i+1], odd[i+1]);
                best[i] = ogbest + Math.max(evenarr.get(i+1), oddarr.get(i+1));
                ogbest = best[i];
                best[i] -= max;
                max = Math.max(ogbest, max);
            }            
            /*for (int i=M-2;i>=0;i--) {
                int ogbest = best[i];
                best[i] -= max; 
                max = Math.max(ogbest, max);
            }*/
            long marbles = N;
            boolean works = true;
            StringBuilder ans = new StringBuilder("");
            for (int i=0;i<M;i++) {
                int eval = evenarr.get(i);
                int oval = oddarr.get(i);
                /*if (even[i]>odd[i] || marbles+even[i]+Math.min(0,best[i])>0) {
                    marbles+=even[i];
                    ans+="Even";
                } else {
                    marbles+=odd[i];
                    ans+="Odd";
                }*/
                if (eval>oval || marbles+eval+Math.min(0,best[i])>0) {
                    marbles+=eval;
                    ans.append("Even");
                } else {
                    marbles+=oval;
                    ans.append("Odd");
                }
                if (marbles<=0) {
                    works = false;
                    break;
                }
                if (i<M-1) ans.append(" ");
            }
            if (!works) { pw.println(-1); continue; }
            /*for (int i=0;i<choice.length-1;i++) { //M
                ans+= choice[i]==1 ? "Even " : "Odd ";
            }
            ans+= choice[M-1]==1 ? "Even" : "Odd";*/
            pw.println(ans);
        }
        pw.close();
        br.close();
    }
}