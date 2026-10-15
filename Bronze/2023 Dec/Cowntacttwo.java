import java.util.*;
import java.lang.*;
import java.io.*;

public class Cowntacttwo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        String S = st.nextToken();
        if (S.contains("0") && S.contains("1")) {
            String S2 = S;
            if (S.charAt(N-1)=='0') {
                S2 = S.substring(S.indexOf('0'));
            }
            else {S2 = S.substring(S.indexOf('0'), S.lastIndexOf('0'));}
            int maxNights = Integer.MAX_VALUE;
            ArrayList<Integer> onecounts = new ArrayList<Integer>();
            int i = 0;
            int oneCount = 0;
            while (i<S.length() && S.charAt(i)=='1') {
                    oneCount++;
                    i++;
            }
            //System.out.println(oneCount);
            if (oneCount>0) onecounts.add(oneCount);
            if (oneCount>0) maxNights = Math.min(maxNights, oneCount-1);
            for (i=0;i<S2.length();i++) {
                if (S2.charAt(i)=='0') {continue;}
                oneCount = 0;
                while (i<S2.length() && S2.charAt(i)=='1') {
                    oneCount++;
                    //System.out.println("hii");
                    i++;
                }
                //System.out.println(oneCount);
                onecounts.add(oneCount);
                int thisMaxNights = Math.floorDiv(oneCount-1, 2);
                maxNights = Math.min(maxNights, thisMaxNights); 
            }
            oneCount = 0;
            i = N-1;
            oneCount = 0;
            while (i>=0 && S.charAt(i)=='1') {
                    oneCount++;
                    i--;
            }
            //System.out.println(oneCount);
            if (oneCount>0) maxNights = Math.min(maxNights, oneCount-1);
            if (oneCount>0) onecounts.add(oneCount);
            int ans = 0;
            //pw.println(maxNights);
            int maxCowsMaxNights = 2*maxNights + 1;
            for (int count : onecounts) {
                //pw.print(count + " ");
                ans+=Math.ceil((double)count/(double)maxCowsMaxNights);
            }
            pw.println(ans);
        } else {
            if (!S.contains("1")) {pw.println(0);}
            else {pw.println(1);}
        }
        pw.close();
    }
}