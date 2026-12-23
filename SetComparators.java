import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class SetComparators {

    //Shortlex order สำหรับ String (สั้นกว่ามาก่อน, ยาวเท่ากันเทียบแบบไม่สนพิมพ์เล็ก-ใหญ่)
    public static Comparator<String> shortlexComparator() {
        return (s1, s2) -> {
            int lenDiff = Integer.compare(s1.length(), s2.length());
            if (lenDiff != 0) {
                return lenDiff;
            }
            return s1.compareToIgnoreCase(s2);
        };
    }

    public static <E> Comparator<Set<E>> setComparator(Comparator<E> cmp) {
        return (s1, s2) -> {
            List<E> list1 = new ArrayList<>(s1);
            List<E> list2 = new ArrayList<>(s2);
            list1.sort(cmp);
            list2.sort(cmp);

            int minSize = Math.min(list1.size(), list2.size());
            for (int i = 0; i < minSize; i++) {
                int diff = cmp.compare(list1.get(i), list2.get(i));
                if (diff != 0) {
                    return diff;
                }
            }
            return Integer.compare(list1.size(), list2.size());
        };
    }

}
