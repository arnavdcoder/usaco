import java.util.*;
import java.io.*;

public class Robins {
    static class Com {
        long dx;
        long dy;
        public Com(long a, long b) {
            dx = a;
            dy = b;
        }
    }
    static class Ins implements Comparable<Ins> {
        long x;
        long y;
        int num;
        int count;
        public Ins(long xp, long yp, int inscnt) {
            x = xp;
            y = yp;
            num = inscnt;
            count = 1;
        }
        public boolean equals(Ins i) {
            return x==i.x && y==i.y && num==i.num;
        }
        public boolean condense(Ins i) {
            if (equals(i)) {
                count+=i.count;
                return true;
            } else return false;
        }
        public int compareTo(Ins i) {
            if (num!=i.num) return Integer.compare(num, i.num);
            else if (x!=i.x) return Long.compare(x, i.x);
            else if (y!=i.y) return Long.compare(y, i.y);
            else return Integer.compare(i.count, count);
        }
    }
    public static void main(String[] args) throws IOException {
        /*Ins test1 = new Ins(1, 0, 0);
        Ins test2 = new Ins(0, 0, 0);
        System.out.println(test1.compareTo(test2));*/
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        ArrayList<Com> in1 = new ArrayList<>();
        ArrayList<Com> in2 = new ArrayList<>();
        StringTokenizer st = new StringTokenizer(br.readLine());
        long destX = Long.parseLong(st.nextToken());
        long destY = Long.parseLong(st.nextToken());
        for (int i=0;i<N;i++) {
            st= new StringTokenizer(br.readLine());
            if (in1.size()<N/2) {
                in1.add(new Com(Long.parseLong(st.nextToken()), Long.parseLong(st.nextToken())));
            } else {
                in2.add(new Com(Long.parseLong(st.nextToken()), Long.parseLong(st.nextToken())));
            }
        }
        long [] ans = new long[N+1];
        ArrayList<Ins> one = reachable(in1);
        ArrayList<Ins> two = reachable(in2);
        for (Ins I : one) {
            if (I.x==destX && I.y==destY) ans[I.num]+=I.count;
            for (int i=N-I.num;i>0;i--) {
                Ins looking = new Ins(destX-I.x, destY-I.y, i);
                int lo = 0;
                int hi = two.size()-1;
                while (lo<=hi) {
                    int mid = (lo+hi)/2;
                    if (looking.equals(two.get(mid))) {
                        ans[I.num+i]+=(long)I.count*two.get(mid).count;
                        break;
                    } else if (looking.compareTo(two.get(mid))>0) {
                        lo = mid+1;
                    } else hi= mid-1;
                }
            }
        }
        for (Ins I : two) {
            if (I.x==destX && I.y==destY) ans[I.num]+=I.count;
        }
        for (int i=1;i<=N;i++) pw.println(ans[i]);
        pw.close();
        br.close();
    }
    public static ArrayList<Ins> reachable(ArrayList<Com> instructions) {
        int N =instructions.size();
        ArrayList<Ins> result = new ArrayList<>();
        for (int i=1;i<pow2(N);i++) {
            //String binary = Integer.toBinaryString(i);
            //String binary = String.format("%" + N + "s", Integer.toBinaryString(i)).replace(' ', '0');
            int icopy = i;
            int instructionsused = 0;
            long xfinal = 0;
            long yfinal = 0;
            for (Com I : instructions) {
                if (icopy%2==1) {
                    instructionsused++;
                    xfinal+=I.dx;
                    yfinal+=I.dy;
                }
                icopy>>=1;
            }
            result.add(new Ins(xfinal, yfinal, instructionsused));
        }
        Collections.sort(result);
        ArrayList<Ins> toReturn = new ArrayList<>();
        for (int i=0;i<result.size();) {
            Ins toAdd = result.get(i++);
            while (i<result.size() && toAdd.equals(result.get(i))) {
                toAdd.condense(result.get(i++));
            }
            toReturn.add(toAdd);
        }
        Collections.sort(toReturn);
        return toReturn;
    }
    public static int pow2(int pow) {
        int res = 1;
        while (pow-->0) res<<=1;
        return res;
    }
}