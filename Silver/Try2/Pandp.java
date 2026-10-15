import java.util.*;
import java.io.*;

public class Pandp {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[N];

        TreeSet<Integer> elements = new TreeSet<>();
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            elements.add(arr[i]);
        }

        // Coordinate compression using map
        Map<Integer, Integer> compress = new HashMap<>();
        int idx = 0;
        for (int x : elements) compress.put(x, idx++);

        for (int i = 0; i < N; i++) arr[i] = compress.get(arr[i]);

        // Compute left and right counts
        int[] le = new int[N];
        int[] ri = new int[N];
        int[] cnt = new int[elements.size()];

        for (int i = 0; i < N; i++) le[i] = ++cnt[arr[i]];

        Arrays.fill(cnt, 0);
        for (int i = N - 1; i >= 0; i--) ri[i] = ++cnt[arr[i]];

        OST<Integer> ost = new OST<>();
        long ans = 0;

        for (int i = N - 2; i > 0; i--) { // i = 1 .. N-2
            ost.insert(ri[i + 1]);
            ans += ost.orderOfKey(le[i]);
        }

        pw.println(ans);
        pw.close();
    }
}

// Generic Order-Statistic Tree using AVL + subtree sizes
class OST<T extends Comparable<T>> {
    private class Node {
        T val;
        int height, size;
        Node left, right;
        int count;

        Node(T val) {
            this.val = val;
            height = size = count = 1;
        }
    }

    private Node root;

    private int height(Node node) { return node == null ? 0 : node.height; }
    private int size(Node node) { return node == null ? 0 : node.size; }

    private void update(Node node) {
        if (node != null) {
            node.height = 1 + Math.max(height(node.left), height(node.right));
            node.size = size(node.left) + size(node.right) + node.count;
        }
    }

    private int balanceFactor(Node node) { return node == null ? 0 : height(node.left) - height(node.right); }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        update(y);
        update(x);
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        update(x);
        update(y);
        return y;
    }

    private Node balance(Node node) {
        update(node);
        int bf = balanceFactor(node);
        if (bf > 1) {
            if (balanceFactor(node.left) < 0) node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (bf < -1) {
            if (balanceFactor(node.right) > 0) node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    // Insert value
    public void insert(T val) { root = insert(root, val); }

    private Node insert(Node node, T val) {
        if (node == null) return new Node(val);
        int cmp = val.compareTo(node.val);
        if (cmp == 0) node.count++;
        else if (cmp < 0) node.left = insert(node.left, val);
        else node.right = insert(node.right, val);
        return balance(node);
    }

    // Erase value
    public void erase(T val) { root = erase(root, val); }

    private Node erase(Node node, T val) {
        if (node == null) return null;
        int cmp = val.compareTo(node.val);
        if (cmp == 0) {
            if (node.count > 1) node.count--;
            else {
                if (node.left == null) return node.right;
                else if (node.right == null) return node.left;
                else {
                    Node successor = minValueNode(node.right);
                    node.val = successor.val;
                    node.count = successor.count;
                    successor.count = 1;
                    node.right = erase(node.right, successor.val);
                }
            }
        } else if (cmp < 0) node.left = erase(node.left, val);
        else node.right = erase(node.right, val);
        return balance(node);
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) current = current.left;
        return current;
    }

    // k-th smallest element (0-indexed)
    public T findByOrder(int k) {
        if (k < 0 || k >= size(root)) throw new IndexOutOfBoundsException();
        return findByOrder(root, k);
    }

    private T findByOrder(Node node, int k) {
        int leftSize = size(node.left);
        if (k < leftSize) return findByOrder(node.left, k);
        else if (k < leftSize + node.count) return node.val;
        else return findByOrder(node.right, k - leftSize - node.count);
    }

    // Number of elements strictly less than val
    public int orderOfKey(T val) { return orderOfKey(root, val); }

    private int orderOfKey(Node node, T val) {
        if (node == null) return 0;
        int cmp = val.compareTo(node.val);
        if (cmp < 0) return orderOfKey(node.left, val);
        else if (cmp == 0) return size(node.left);
        else return size(node.left) + node.count + orderOfKey(node.right, val);
    }

    public int size() { return size(root); }
}
