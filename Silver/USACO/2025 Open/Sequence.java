import java.util.*;
import java.io.*;

public class Sequence {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long M = Long.parseLong(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            ArrayList<Long> numbers = new ArrayList<>();
            int kcop = K;
            long mcopy = M;
            int num1s = 0;
            while (mcopy>0) {
                if (mcopy%2==1) {                
                    num1s++;
                }
                mcopy>>=1;
            }
            if (K==num1s) {
                pw.println(1);
                pw.println(M);
                continue;
            }
            int pow = 0;
            long minM = 0;
            while (kcop>0) {
                if (kcop%2==1) {
                    long num = pow2(pow2(pow))-1;
                    minM+=num;
                    numbers.add(num);
                }
                kcop>>=1;
                pow++;
            }
            int initsize = numbers.size();
            if (M<minM) {
                pw.println(-1);
                continue;
            }
            long rem = M-minM;
            pow = 0;
            int numBits = 0;
            while (rem>0) {
                if (rem%2==1) {
                    numbers.add(pow2(pow));
                    numBits++;
                }
                rem>>=1;
                pow++;
            }
            if (numBits%2==0) {
                pw.println(numbers.size());
                StringBuilder ans = new StringBuilder();
                ans.append(numbers.get(0));
                for (int i=1;i<numbers.size();i++) {
                    ans.append(" "+numbers.get(i));
                }
                pw.println(ans);
            } else {
                ArrayList<Long> allowed = new ArrayList<>();
                for (int i=0;i<initsize;i++) allowed.add(numbers.get(i));
                if (initsize==1)
                    numbers = one(allowed, M, 0);
                else if (initsize==2)
                    numbers = two(allowed, M, 0);
                if (numbers.size()==0)
                    pw.println(-1);
                else {
                    pw.println(numbers.size());
                    StringBuilder ans = new StringBuilder();
                    ans.append(numbers.get(0));
                    for (int i=1;i<numbers.size();i++) {
                        ans.append(" "+numbers.get(i));
                    }
                    pw.println(ans);
                }
            }
        }
        pw.close();
    }
    public static long pow2(long pow) {
        long res = 1;
        res<<=pow;
        return res;
    }
    public static ArrayList<Long> one(ArrayList<Long> numbers, long dest, long toAdd) {
        long num1 = numbers.get(0);
        long sum = toAdd;
        while (sum<dest) {
            num1<<=1;
            sum = num1;
        }
        ArrayList<Long> toReturn = new ArrayList<>();
        if (sum==dest) {
            toReturn.add(num1);
        }
        return toReturn;
    }
    public static ArrayList<Long> two(ArrayList<Long> numbers, long dest, long toAdd) {
        ArrayList<Long> toReturn = new ArrayList<>();
        for (int i=0;i<30;i++) {
            long num1 = numbers.get(0)<<i;
            if (num1>dest) break;
            for (int j=0;j<30;j++) {
                long num2 = numbers.get(1)<<j;
                if (num1+num2==dest) {
                    toReturn.add(num1);
                    toReturn.add(num2);
                    return toReturn;
                } else if (num1+num2>dest) break;
            }
        }
        return toReturn;
    }
    public static ArrayList<Long> three(ArrayList<Long> numbers, long dest, long toAdd) {
        ArrayList<Long> toReturn = new ArrayList<>();
        for (int i=0;i<30;i++) {
            long num1 = numbers.get(0)<<i;
            if (num1>dest) break;
            for (int j=0;j<30;j++) {
                long num2 = numbers.get(1)<<j;
                if (num1+num2>dest) break;
                for (int k=0;k<30;k++) {
                    long num3 = numbers.get(2)<<k;
                    if (num1+num2+num3==dest) {
                        toReturn.add(num1);
                        toReturn.add(num2);
                        return toReturn;
                    } else if (num1+num2+num3>dest) break;
                }
            }
        }
        return toReturn;
    }
}