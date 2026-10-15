import java.util.*;

class FenwickTreeCustom<T> {
    private int[] fenwickTree;
    private int size;
    private Map<T, Integer> coordinateMap;
    private List<T> reverseMap;

    public FenwickTreeCustom(List<T> elements, Comparator<? super T> comparator) {
        Set<T> uniqueElements = new TreeSet<>(comparator);
        uniqueElements.addAll(elements);
        coordinateMap = new HashMap<>();
        reverseMap = new ArrayList<>(Collections.nCopies(uniqueElements.size() + 1, null));
        int index = 1;
        for (T element : uniqueElements) {
            coordinateMap.put(element, index);
            reverseMap.set(index, element);
            index++;
        }
        size = coordinateMap.size();
        fenwickTree = new int[size + 1];
        for (T element : elements) {
            add(element, 1);
        }
    }
    public void add(T value, int count) {
        Integer index = coordinateMap.get(value);
        for (int i = index; i <= size; i += i & -i) {
            fenwickTree[i] += count;
        }
    }
    public void remove(T value, int count) {
        add(value, -count);
    }
    private int prefixSum(int index) {
        int sum = 0;
        for (int i = index; i > 0; i -= i & -i) {
            sum += fenwickTree[i];
        }
        return sum;
    }
    public int countLessThan(T value) {
        Integer index = coordinateMap.get(value);
        if (index == null) {
            SortedSet<T> keys = new TreeSet<>(coordinateMap.keySet());
            T floorKey = ((TreeSet<T>) keys).floor(value);
            if (floorKey == null) {
                return 0;
            }
            index = coordinateMap.get(floorKey);
        }
        return prefixSum(index - 1)+this.countOf(value)-1;
    }
    public int countOf(T value) {
        Integer index = coordinateMap.get(value);
        if (index == null) return 0;
        return prefixSum(index) - prefixSum(index - 1);
    }
    public T floor(T value) {
        Integer index = coordinateMap.get(value);
        if (index == null) {
            SortedSet<T> keys = new TreeSet<>(coordinateMap.keySet());
            T floorKey = ((TreeSet<T>) keys).floor(value);
            return floorKey;
        }
        return reverseMap.get(index);
    }
    public T ceiling(T value) {
        Integer index = coordinateMap.get(value);
        if (index == null) {
            SortedSet<T> keys = new TreeSet<>(coordinateMap.keySet());
            T ceilingKey = ((TreeSet<T>) keys).ceiling(value);
            return ceilingKey;
        }
        return reverseMap.get(index);
    }
    public void printTree() {
        System.out.println("Fenwick Tree State:");
        for (int i = 1; i <= size; i++) {
            T element = reverseMap.get(i);
            int count = prefixSum(i) - prefixSum(i - 1);
            System.out.println("Element: " + element + ", Count: " + count);
        }
    }
}
public class Multiset {
    public static void main(String[] args) {
        Comparator<Double> natural = Comparator.naturalOrder();
        List<Double> l = Arrays.asList(3.0, 5.7, 2.3, 4.1, 1.2, 2.5, 3.7, 5.8, 5.7);
        FenwickTreeCustom<Double> s = new FenwickTreeCustom<>(l, natural);
        s.add((double)5, 1);
        s.printTree();
        System.out.println(s.countLessThan((double)5.7)); // Expected: 2 (1, 2)
    }
}