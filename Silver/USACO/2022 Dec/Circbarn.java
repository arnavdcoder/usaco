import java.util.*;
import java.io.*;

public class Circbarn {
    public static void main(String[] args) throws IOException {
        HashSet<Integer> Primes = new HashSet<Integer>();
        Primes.add(3);Primes.add(5);Primes.add(7);
        for (int i=11;i<(int)5e6;i+=2) {
            int sqrt = (int)Math.sqrt(i);
            boolean toAdd = true;
            for (int x : Primes) {
                if (x>sqrt) break;
                if (i%x==0) {
                    toAdd = false;
                    break;
                }
            }
            if (toAdd) Primes.add(i);
        }
        TreeSet<Integer> mod1 = new TreeSet<Integer>();
        TreeSet<Integer> mod3 = new TreeSet<Integer>();
        for (int x : Primes) {
            if (x%4==3) mod3.add(x);
            else if (x%4==1) mod1.add(x);
        }
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            int [] Arr = new int[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                Arr[i] = Integer.parseInt(st.nextToken());
            }
            boolean John = true;
            int minMoves = Integer.MAX_VALUE;
            for (int i=0;i<N;i++) {
                int num = Arr[i];
                if (num<4) {
                    minMoves = 1;
                    John = true;
                    break;
                }
                else if (num%4==0) {
                    int thisMoves = num/4;
                    thisMoves++;
                    if (thisMoves<minMoves) {
                        minMoves = thisMoves;
                        John = false;
                    }
                } else if (num%4==1) {
                    int floor = mod1.floor(num);
                    num-=(floor+2);
                    int thisMoves = 1;
                    if (num<0) {
                        minMoves = 1;
                        John = true;
                        break;
                    }
                    thisMoves+=num/4;
                    if (num%4!=0) thisMoves++;
                    if (thisMoves<minMoves) {
                        minMoves = thisMoves;
                        John = true;
                    }
                } else if (num%4==3) {
                    int floor = mod3.floor(num);
                    num-=(floor+2);
                    int thisMoves = 1;
                    if (num<0) {
                        minMoves = 1;
                        John = true;
                        break;
                    }
                    thisMoves+=num/4;
                    if (num%4!=0) thisMoves++;
                    if (thisMoves<minMoves) {
                        minMoves = thisMoves;
                        John = true;
                    }
                } else if (num%4==2) {
                    int thisMoves = num/4;
                    thisMoves++;
                    if (thisMoves<minMoves) {
                        minMoves = thisMoves;
                        John = true;
                    }
                }
            }
            pw.println(John ? "Farmer John" : "Farmer Nhoj");
        }
        pw.close();
        br.close();
    }
}