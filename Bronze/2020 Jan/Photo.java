import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class Photo {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("photo.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("photo.out"));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        br.close();
        int [] bvals = new int [N-1];
        for (int i=0;i<N-1;i++) {
            bvals[i] = Integer.parseInt(st.nextToken());
        }
        ArrayList<Integer> used = new ArrayList<Integer>();
        for (int i=1;i<=N;i++) {
            boolean correct = true;
            int currVal = i;
            used.add(currVal);
            for (int j=0;j<N-1;j++) {
                currVal = bvals[j] - currVal;
                if (used.contains(currVal) || currVal>N || currVal<1) {correct = false;break;}
                else {used.add(currVal);}
            }
            if (correct) {break;}
            used.clear();
        }
        for (int i=0;i<N-1;i++) {
            pw.print(used.get(i) + " ");
        }
        pw.print(used.get(N-1));
        pw.close();
    }
}