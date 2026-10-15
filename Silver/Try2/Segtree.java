import java.util.*;
import java.io.*;

public class Segtree {
    static class Tree {
        //odd = right child
        //even = left child
        int [] tree;
        public Tree(int [] arr) {
            tree = new int[arr.length*2];
            for (int i=arr.length;i<tree.length;i++) {
                tree[i] = arr[i-arr.length];
            }
            for (int i=arr.length-1;i>0;i--) {
                tree[i] = func(tree[2*i], tree[2*i+1]);
            }
        }
        public void update(int i, int val) {
            i+=tree.length/2;
            tree[i] = val;
            i/=2;
            while (i>0) {
                int upd = func(tree[2*i], tree[2*i+1]);
                if (upd!=tree[i])
                    tree[i] = upd;
                else return;
                i/=2;
            }
        }
        public int calc(int beg, int end) {
            //Exclusive end
            beg += tree.length/2;
            end += tree.length/2;
            int ans = Integer.MIN_VALUE;
            while (beg < end) {
                if ((beg&1)==1) {
                    ans = func(ans, tree[beg++]);
                }
                if ((end&1)==1) {
                    ans = func(ans, tree[end--]);
                }
                beg>>=1;
                end>>=1;
            }
            return ans;
        }
        public static int func(int a, int b) {
            return Math.min(a, b);
        }
    }
}