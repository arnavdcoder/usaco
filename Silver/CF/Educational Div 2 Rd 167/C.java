import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st1;
        StringTokenizer st2; 
        int T = Integer.parseInt(br.readLine());
        ArrayList<Person> ppl = new ArrayList<Person>();
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st1 = new StringTokenizer(br.readLine());
            st2 = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                ppl.add(new Person(Integer.parseInt(st1.nextToken()), Integer.parseInt(st2.nextToken())));
            }
            Collections.sort(ppl);
            int rat1 = 0;
            int rat2 = 0;
            //int index = 0;
            for (int i=0;i<N;i++) {
                Person P = ppl.get(i);
                if (P.r1>P.r2) {rat1+=P.r1;}
                else if (P.r2>P.r1) {rat2+=P.r2;}
                else if (P.r1==-1) {
                    if (rat1>rat2) {rat1+=P.r1;}
                    else {rat2+=P.r2;}
                } else if (P.r1==1) {
                    if (rat1<rat2) {rat1+=P.r1;}
                    else {rat2+=P.r2;}
                }
            }
            //pw.println(rat1 + " " + rat2);
            pw.println(Math.min(rat1, rat2));
            ppl.clear();
        }
        pw.close();
        br.close();
    }
}
final class Person implements Comparable<Person> {
    int r1;
    int r2;
    int dif;
    public Person(int a, int b) {
        this.r1 = a;
        this.r2 = b;
        this.dif = Math.abs(a - b);
    }
    public int compareTo(Person p) {return Integer.compare(p.dif, dif);}
}