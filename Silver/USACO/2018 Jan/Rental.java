import java.util.*;
import java.io.*;

public class Rental {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("rental.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("rental.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M  = Integer.parseInt(st.nextToken());
        int R = Integer.parseInt(st.nextToken());
        ArrayList<Cow> Cs = new ArrayList<Cow>();
        for (int i=0;i<N;i++) {
            Cs.add(new Cow(Integer.parseInt(br.readLine())));
        }
        Collections.sort(Cs);
        ArrayList<Store> Stores = new ArrayList<Store>();
        for (int i=0;i<M;i++) {
            st = new StringTokenizer(br.readLine());
            Stores.add(new Store(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())));
        }
        Collections.sort(Stores);
        int [] Rent = new int[R];
        for (int i=0;i<R;i++) {
            Rent[i] = -Integer.parseInt(br.readLine());
        }
        Arrays.sort(Rent);
        for (int i=0;i<R;i++) {
            Rent[i]*=-1;
        }
        //pw.println(Arrays.toString(Rent));
        int store = 0;
        for (Cow C : Cs) {
            while (C.milk>0 && store<Stores.size()) {
                int min = Math.min(Stores.get(store).gal, C.milk);
                C.milk-=min;Stores.get(store).gal-=min;
                C.revenue+=min*Stores.get(store).price;
                if (Stores.get(store).gal<=0) store++; 
            }
        }
        int farmer = 0;
        for (int i=N-1;i>=0;i--) {
            //pw.println(Cs.get(i).revenue + " " + Rent[farmer]);
            if (Cs.get(i).revenue<=Rent[farmer]) {
                Cs.get(i).revenue=Rent[farmer];
                farmer++;
            }
        }
        long ans = 0;
        for (Cow C : Cs) {
            ans+=C.revenue;
            //pw.println(C.revenue);
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
}
final class Cow implements Comparable<Cow> {
    int milk;
    long revenue;
    public int compareTo(Cow o) {
        return Integer.compare(o.milk, milk);
    }
    public Cow(int a) {
        this.milk = a;
        this.revenue = 0;
    }
}
final class Store implements Comparable<Store> {
    int gal;
    int price;
    public int compareTo(Store o) {
        return Integer.compare(o.price, price);
    }
    public Store(int a, int b) {
        this.gal = a;
        this.price = b;
    }
}