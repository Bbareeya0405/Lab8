import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Lab08 {

    public static void main(String[] args) {

        // 1.ทดสอบ Single-Element & Utility Methods
        //    size, isEmpty, contains, add, remove, clear, iterator
        System.out.println("=== 1. Test Single-Element Methods ===");
        Set<String> set = new MyHashSet<>();
        System.out.println("isEmpty() initial [true]: " + set.isEmpty());
        System.out.println("size() initial [0]: " + set.size());

        System.out.println("add('banana') [true]: " + set.add("banana"));
        System.out.println("add('apple') [true]: " + set.add("apple"));
        System.out.println("add('banana') dup [false]: " + set.add("banana"));
        System.out.println("isEmpty() after add [false]: " + set.isEmpty());
        System.out.println("size() after add [2]: " + set.size());

        System.out.println("contains('apple') [true]: " + set.contains("apple"));
        System.out.println("contains('mango') [false]: " + set.contains("mango"));

        System.out.print("iterator() traversal: ");
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        System.out.println("remove('apple') [true]: " + set.remove("apple"));
        System.out.println("remove('mango') [false]: " + set.remove("mango"));
        System.out.println("size() after remove [1]: " + set.size());

        set.clear();
        System.out.println("size() after clear [0]: " + set.size());
        System.out.println("isEmpty() after clear [true]: " + set.isEmpty());

        // 2.ทดสอบ Bulk Methods
        //addAll, containsAll, retainAll, removeAll
        System.out.println("\n=== 2. Test Bulk Methods ===");
        Set<String> bulkSet = new MyHashSet<>();
        System.out.println("addAll(['a', 'b', 'c', 'd']) [true]: "
                + bulkSet.addAll(Arrays.asList("a", "b", "c", "d")));
        System.out.println("addAll(['a', 'b']) dup [false]: "
                + bulkSet.addAll(Arrays.asList("a", "b")));

        System.out.println("containsAll(['a', 'c']) [true]: "
                + bulkSet.containsAll(Arrays.asList("a", "c")));
        System.out.println("containsAll(['a', 'z']) [false]: "
                + bulkSet.containsAll(Arrays.asList("a", "z")));

        System.out.println("retainAll(['a', 'b', 'c']) [true]: "
                + bulkSet.retainAll(Arrays.asList("a", "b", "c")));
        System.out.println("after retainAll: " + Arrays.toString(bulkSet.toArray()));

        System.out.println("removeAll(['b', 'z']) [true]: "
                + bulkSet.removeAll(Arrays.asList("b", "z")));
        System.out.println("after removeAll: " + Arrays.toString(bulkSet.toArray()));

        // 3.ทดสอบ toArray() & toArray(T[])
        System.out.println("\n=== 3. Test toArray() & toArray(T[]) ===");
        Set<String> mySet = new MyHashSet<>();
        Set<String> emptySet = new MyHashSet<>();
        mySet.addAll(Arrays.asList("banana", "apple", "kiwi"));

        System.out.println("empty toArray(): " + Arrays.toString(emptySet.toArray()));
        System.out.println("empty toArray(new String[0]): " + Arrays.toString(emptySet.toArray(new String[0])));
        System.out.println("toArray(): " + Arrays.toString(mySet.toArray()));

        String[] smallArr = new String[0];
        String[] resSmall = mySet.toArray(smallArr);
        System.out.println("toArray(size 0): " + Arrays.toString(resSmall) + " (same ref? " + (smallArr == resSmall) + ")");

        String[] exactArr = new String[3];
        String[] resExact = mySet.toArray(exactArr);
        System.out.println("toArray(size 3): " + Arrays.toString(resExact) + " (same ref? " + (exactArr == resExact) + ")");

        String[] bigArr = new String[]{"x1", "x2", "x3", "old4", "old5"};
        String[] resBig = mySet.toArray(bigArr);
        System.out.println("toArray(size 5): " + Arrays.toString(resBig) + " (index 3 is null? " + (resBig[3] == null) + ")");

        // 4.ทดสอบ equals() & Interoperability
        System.out.println("\n=== 4. Test equals() & Interoperability ===");
        Set<String> javaHashSet = new HashSet<>(Arrays.asList("kiwi", "banana", "apple"));
        Set<String> javaTreeSet = new TreeSet<>(Arrays.asList("apple", "kiwi", "banana"));
        Set<String> diffSizeSet = new HashSet<>(Arrays.asList("apple", "banana"));
        Set<String> diffElemSet = new HashSet<>(Arrays.asList("apple", "banana", "mango"));
        List<String> listWithSameElems = Arrays.asList("apple", "banana", "kiwi");

        System.out.println("reflexive (mySet.equals(mySet)) [true]: " + mySet.equals(mySet));
        System.out.println("null (mySet.equals(null)) [false]: " + mySet.equals(null));
        System.out.println("different type (mySet.equals(List)) [false]: " + mySet.equals(listWithSameElems));
        System.out.println("different size [false]: " + mySet.equals(diffSizeSet));
        System.out.println("same size, diff elem [false]: " + mySet.equals(diffElemSet));
        System.out.println("interop mySet.equals(HashSet) [true]: " + mySet.equals(javaHashSet));
        System.out.println("interop HashSet.equals(mySet) [true]: " + javaHashSet.equals(mySet));
        System.out.println("interop mySet.equals(TreeSet) [true]: " + mySet.equals(javaTreeSet));
        System.out.println("interop empty MyHashSet == empty HashSet [true]: " + emptySet.equals(new HashSet<>()));

        Set<String> myNullSet = new MyHashSet<>();
        myNullSet.add("a");
        myNullSet.add(null);
        Set<String> javaNullSet = new HashSet<>();
        javaNullSet.add(null);
        javaNullSet.add("a");
        System.out.println("interop with null element [true]: " + myNullSet.equals(javaNullSet));

        // 5.ทดสอบ hashCode() Challenge
        System.out.println("\n=== 5. Test hashCode() ===");
        System.out.println("empty hashCode [0]: " + emptySet.hashCode());
        System.out.println("mySet hashCode: " + mySet.hashCode());
        System.out.println("HashSet hashCode: " + javaHashSet.hashCode());
        System.out.println("TreeSet hashCode: " + javaTreeSet.hashCode());
        System.out.println("match HashSet? [true]: " + (mySet.hashCode() == javaHashSet.hashCode()));
        System.out.println("match TreeSet? [true]: " + (mySet.hashCode() == javaTreeSet.hashCode()));
        System.out.println("with null match? [true]: " + (myNullSet.hashCode() == javaNullSet.hashCode()));

        // 6.ทดสอบ shortlexComparator()
        System.out.println("\n=== 6. Test shortlexComparator() ===");
        Comparator<String> shortlex = SetComparators.shortlexComparator();
        System.out.println("compare('a', 'aa') [<0]: " + shortlex.compare("a", "aa"));
        System.out.println("compare('Z', 'aa') [<0]: " + shortlex.compare("Z", "aa"));
        System.out.println("compare('ab', 'AC') [<0]: " + shortlex.compare("ab", "AC"));
        System.out.println("compare('ab', 'AB') [0]: " + shortlex.compare("ab", "AB"));

        List<String> words = new ArrayList<>(Arrays.asList("apple", "B", "aa", "a", "Zebra", "cat", "AB", ""));
        words.sort(shortlex);
        System.out.println("Sorted words: " + words);

        // 7.ทดสอบ setComparator() & Collections.sort()
        System.out.println("\n=== 7. Test setComparator() & Collections.sort() ===");
        Comparator<Set<String>> setShortlexCmp = SetComparators.setComparator(shortlex);

        Set<String> sEmpty = new MyHashSet<>();
        Set<String> sPrefix = new MyHashSet<>();
        sPrefix.add("a");
        Set<String> sAB = new MyHashSet<>();
        sAB.addAll(Arrays.asList("a", "b"));
        Set<String> sAB_Java = new HashSet<>(Arrays.asList("b", "a"));
        Set<String> sACat = new MyHashSet<>();
        sACat.addAll(Arrays.asList("cat", "a"));
        Set<String> sApple = new MyHashSet<>();
        sApple.add("apple");

        System.out.println("same set diff impl [0]: " + setShortlexCmp.compare(sAB, sAB_Java));
        System.out.println("empty vs non-empty [<0]: " + setShortlexCmp.compare(sEmpty, sPrefix));
        System.out.println("prefix {'a'} vs {'a','b'} [<0]: " + setShortlexCmp.compare(sPrefix, sAB));
        System.out.println("{'a','b'} vs {'a','cat'} [<0]: " + setShortlexCmp.compare(sAB, sACat));

        List<Set<String>> listOfSets = new ArrayList<>(Arrays.asList(sACat, sAB, sApple, sEmpty, sPrefix, mySet));

        System.out.println("\n--- Sorted by Set Shortlex Order ---");
        Collections.sort(listOfSets, setShortlexCmp);
        for (Set<String> s : listOfSets) {
            System.out.println(Arrays.toString(s.toArray()));
        }

        System.out.println("\n--- Sorted by Set Reverse Natural Order ---");
        Collections.sort(listOfSets, SetComparators.setComparator(Comparator.<String>reverseOrder()));
        for (Set<String> s : listOfSets) {
            System.out.println(Arrays.toString(s.toArray()));
        }
    }
}