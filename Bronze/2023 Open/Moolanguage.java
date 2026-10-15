import java.io.*;
import java.util.*;

public class Moolanguage {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //BufferedReader br = new BufferedReader(new FileReader("Ml4.in"));
        PrintWriter pw = new PrintWriter(System.out);
        //PrintWriter pw = new PrintWriter(new FileWriter("Ml.out"));
        int T = Integer.parseInt(br.readLine());
        int N, C, P;
        StringTokenizer st;
        ArrayList<Word> Ns, TVs, ITVs, Cs;
        ArrayList<ArrayList<String>> ITVSent, TVSent;
        Ns = new ArrayList<Word>();
        TVs = new ArrayList<Word>();
        ITVs = new ArrayList<Word>();
        Cs = new ArrayList<Word>();
        TVSent = new ArrayList<ArrayList<String>>();
        ITVSent = new ArrayList<ArrayList<String>>();
        int Ncnt, Conjcnt, Ccnt;
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            C = Integer.parseInt(st.nextToken());
            P = Integer.parseInt(st.nextToken());
            Ns.clear();
            TVs.clear();
            ITVs.clear();
            Cs.clear();
            TVSent.clear();
            ITVSent.clear();
            //int wordCount = 0;
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                String w = st.nextToken();
                String t = st.nextToken();
                if (t.equals("noun")) {Ns.add(new Word(t, w));}
                else if (t.equals("transitive-verb")) {TVs.add(new Word(t, w));}
                else if (t.equals("intransitive-verb")) {ITVs.add(new Word(t, w));}
                else {Cs.add(new Word(t, w));}
            }
            Ncnt = 0; Conjcnt = 0; Ccnt = 0;
            for (int i=0;i<ITVs.size();i++) {
                if (Ncnt>=Ns.size()) {break;}
                ArrayList<String> sent = new ArrayList<String>();
                sent.add(Ns.get(Ncnt).word);
                sent.add(ITVs.get(i).word);
                ITVSent.add(sent);                
                Ncnt++;
                //ITVs.remove(ITVs.get(i));
                //wordCount+=2;
            } for (int i=0;i<TVs.size();i++) {
                if (Ns.size()-Ncnt<2) {break;}
                TVSent.add(new ArrayList<String>());
                TVSent.get(i).add(Ns.get(Ncnt).word);Ncnt++;
                TVSent.get(i).add(TVs.get(i).word);
                TVSent.get(i).add(Ns.get(Ncnt).word);Ncnt++;
                //wordCount+=3;
            }
            while (Ncnt<Ns.size() && Ccnt<C && TVSent.size()>0) {
                TVSent.get(TVSent.size()-1).add(Ns.get(Ncnt).word);Ncnt++;Ccnt++;
            }
            int TS;
            if (P < Cs.size()) {TS = (2*P);}
            else {TS = P+Cs.size();}
            //System.out.println(ITVSent.size() + " " + TVSent.size() + " " + TS + " " + Cs.size() + " " + P);
            if (ITVSent.size() + TVSent.size() > TS) {
                while (ITVSent.size() + TVSent.size()>TS && ITVSent.size()>0) {
                    if (Ccnt < C && TVSent.size()>0) {
                        TVSent.get(TVSent.size()-1).add(ITVSent.get(0).get(0));Ccnt++;
                    } else if (ITVSent.size()>=2 && TVs.size()>=1) {
                        TVSent.add(new ArrayList<String>());
                        TVSent.get(0).add(ITVSent.get(0).get(0));
                        TVSent.get(0).add(TVs.get(0).word);
                        ITVSent.remove(ITVSent.get(0));
                        TVSent.get(0).add(ITVSent.get(0).get(0));
                        TVs.remove(TVs.get(0));
                    }
                    ITVSent.remove(ITVSent.get(0));
                    //wordCount-=2;
                } while (TVSent.size() > TS) {
                    if (Ccnt < C && TVSent.size()>0) {
                        TVSent.get(TVSent.size()-1).add(TVSent.get(0).get(0));Ccnt++;
                    } 
                    if (Ccnt < C && TVSent.size()>0) {
                        TVSent.get(TVSent.size()-1).add(TVSent.get(0).get(2));Ccnt++;
                    }
                    TVSent.remove(TVSent.get(0));
                    //wordCount-=3;
                }
            }
            for (ArrayList<String> element : TVSent) {ITVSent.add(element);}
            boolean useConj = false;
            String toPrint = "";
            int wc = 0;
            for (int i=0;i<ITVSent.size();i++) {
                toPrint+=ITVSent.get(i).get(0);
                wc++;
                for (int j=1;j<ITVSent.get(i).size();j++) {
                    if (j>2) {toPrint+=",";}
                    toPrint+=" " + ITVSent.get(i).get(j);wc++;
                }
                if (!useConj && ITVSent.size()-i>1 && Conjcnt<Cs.size()) {
                    toPrint+=" " + Cs.get(Conjcnt).word;Conjcnt++;wc++;
                    useConj = true;
                } else {
                    toPrint+=".";useConj = false;
                }
                if (i+1!=ITVSent.size()) {toPrint+=" ";}
            }
            //pw.println(wordCount);
            pw.println(wc);
            pw.println(toPrint);
        }
        br.close();
        pw.close();
    }
}
final class Word {
    String type;
    String word;
    public Word(String _type, String _word) {
        this.type = _type;
        this.word = _word;
    }
}