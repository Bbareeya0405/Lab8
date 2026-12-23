import java.util.HashMap;
import java.util.Set;
import java.util.Iterator;
import java.util.Collection;
import java.lang.reflect.Array;

public class MyHashSet<E> implements Set<E> {
    private static final Object PRESENT = new Object();
    private final HashMap<E, Object> map;

    public MyHashSet() {
        this.map = new HashMap<>();
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return map.containsKey(o);
    }

    @Override
    public boolean add(E e) {
        return map.put(e, PRESENT) == null;
    }

    @Override
    public boolean remove(Object o) {
        return map.remove(o) != null;
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c) {
            if (!contains(o)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c) {
            if (add(e)) {
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        for (Object o : c) {
            if (remove(o)) {
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size()];
        int i = 0;
        for (E e : this) {
            result[i++] = e;
        }
        return result;
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T[] toArray(T[] a) {
        int sz = size();
        T[] result = a.length >= sz ? a
                : (T[]) Array.newInstance(a.getClass().getComponentType(), sz);
        int i = 0;
        for (E e : this) {
            result[i++] = (T) e;
        }
        if (result.length > sz) {
            result[sz] = null;
        }
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Set<?> other)) return false;
        if (this.size() != other.size()) return false;
        return this.containsAll(other);
    }

    @Override
    public int hashCode() {
        int hash = 0;
        for (E e : this) {
            if (e != null) {
                hash += e.hashCode();
            }
        }
        return hash;
    }
}