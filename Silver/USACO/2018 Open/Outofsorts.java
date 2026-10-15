import java.util.*;
import java.io.*;

public class Outofsorts {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br = new BufferedReader(new FileReader("sort.in"));
        PrintWriter pw = new PrintWriter(System.out);
        pw = new PrintWriter(new FileWriter("sort.out"));
        int N = Integer.parseInt(br.readLine());
        Num [] nums = new Num[N];
        for (int i=0;i<N;i++) {
            nums[i] = new Num(Integer.parseInt(br.readLine()));
            nums[i].ogInd = i;
        }
        br.close();
        Arrays.sort(nums);
        int max = 0;
        for (int i=0;i<N;i++) {
            nums[i].newInd = i;
            max = Math.max(max, nums[i].dif());
        }
        pw.println(max+1);
        pw.close();
    }
}
class Num implements Comparable<Num> {
    int num;
    int ogInd;
    int newInd;
    public Num(int n) {
        num = n;
    }
    public int dif() {
        return ogInd-newInd;
    }
    public int compareTo(Num m) {
        if (num!=m.num) return Integer.compare(num, m.num);
        else return Integer.compare(ogInd, m.ogInd);
    }
}