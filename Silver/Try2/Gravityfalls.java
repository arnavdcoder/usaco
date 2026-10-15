import java.util.*;
import java.io.*;

public class Gravityfalls {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            ArrayList<int[]> ragged = new ArrayList<>();
            int maxlength = 0;
            for (int i=0;i<N;i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                ragged.add(new int[Integer.parseInt(st.nextToken())]);
                maxlength = Math.max(maxlength, ragged.get(i).length);
                for (int j=0;j<ragged.get(i).length;j++) {
                    ragged.get(i)[j] = Integer.parseInt(st.nextToken());
                }
            }
            int [] answer = new int[maxlength];
            int ind = 0;
            while (ind<maxlength) {
                Collections.sort(ragged, new Two());
                int ogind = ind;
                for (int i=0;i<ragged.get(0).length;) {
                    answer[ind++] = ragged.get(0)[i++];
                }
                int ograggedsize = ragged.size();
                for (int i=0;i<ograggedsize;i++) {
                    int [] arr = ragged.remove(0);
                    int arrsize = arr.length-(ind-ogind);
                    if (arrsize<=0)
                        continue;
                    int [] arrmod = new int[arrsize];
                    for (int j=0;j<arrmod.length;j++) {
                        arrmod[j] = arr[j+ind-ogind];
                    }
                    ragged.add(arrmod);
                }
            }
            StringBuilder ans = new StringBuilder();
            ans.append(answer[0]);
            for (int i=1;i<answer.length;i++) {
                ans.append(" "+answer[i]);
            }
            pw.println(ans);
        }
        pw.close();
    }
}
class Two implements Comparator<int[]> {
    public int compare(int[] one, int[] two) {
        return Arrays.compare(one, two);
    }
}
