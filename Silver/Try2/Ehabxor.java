import java.io.*;

public class Ehabxor {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        long c = 0; long d = 0;
        pw.println("? "+c+" "+d);
        pw.flush();
        int o = Integer.parseInt(br.readLine());
        long pow2 = 1; int b = 29;
        for (int i=0;i<b;i++) pow2*=2;
        for (int i=b;i>=0;i--) {
            pw.println("? "+(c^pow2)+" "+d);
            pw.flush();
            int o1 = Integer.parseInt(br.readLine());
            pw.println("? "+c+" "+(d^pow2));
            pw.flush();
            int o2 = Integer.parseInt(br.readLine());
            if (o1==o2) {
                if (o==1) c+=pow2;
                else d+=pow2;
                o = o2;
            } else {
                c+=o2==1?pow2:0;
                d+=o2==1?pow2:0;
            }
            pow2/=2;
        }
        pw.println("! "+c+" "+d);
        pw.close();
        br.close();
    }
}