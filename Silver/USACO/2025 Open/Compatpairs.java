import java.util.*;
import java.io.*;

public class Compatpairs {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        TreeMap<Long, Long> cows = new TreeMap<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long A = Integer.parseInt(st.nextToken());
        long B = Integer.parseInt(st.nextToken());
        boolean checkA = true;
        boolean checkB = true;
        long ans = 0;
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            long num = Long.parseLong(st.nextToken());
            long id = Long.parseLong(st.nextToken());
            cows.put(id, num);
        }
        long key = -1;
        while ((checkA || checkB) && cows.higherKey(key)!=null) {
            key = cows.higherKey(key);
            boolean hasKey = true;
            if (checkB && hasKey) {
                /*if (B-key<key) {
                    checkB = false;
                } else*/ if (B-key==key) {
                    long num = cows.get(key);
                    ans+=num/2;
                    if (num%2==1) {
                        cows.put(num, 1L);
                    } else hasKey = false;
                } else if (cows.containsKey(B-key)) {
                    long val = cows.get(key);
                    long Bval = cows.get(B-key);
                    long toAdd = Math.min(val, Bval);
                    ans+=toAdd;
                    if (toAdd==val && val==Bval) {
                        cows.remove(key);
                        hasKey = false;
                        cows.remove(B-key);
                    } else if (toAdd==val) {
                        cows.remove(key);
                        hasKey = false;
                    } else cows.remove(B-key);
                }
            }
            if (checkA && hasKey) {
                /*if (A-key<key) {
                    checkA = false;
                } else*/ if (A-key==key) {
                    long num = cows.get(key);
                    ans+=num/2;
                    cows.put(num, (num & 1));
                } else if (cows.containsKey(A-key)) {
                    long val = cows.get(key);
                    long Aval = cows.get(A-key);
                    long toAdd = Math.min(val, Aval);
                    ans+=toAdd;
                    if (toAdd==val && val==Aval) {
                        cows.remove(key);
                        cows.remove(A-key);
                        hasKey = false;
                    } else if (toAdd==val) {
                        cows.remove(key);
                        hasKey = false;
                    } else cows.remove(A-key);
                }
            }
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}