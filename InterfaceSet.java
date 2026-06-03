public interface InterfaceSet<T> {
    boolean add(T e);
    boolean addAll(InterfaceSet<T> s);
    boolean contains(T e);
    int size();
    Object[] toArray(); 
}