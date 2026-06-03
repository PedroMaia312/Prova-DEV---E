import java.util.ArrayList;

public class Set<T> implements InterfaceSet<T> {
    
    private ArrayList<T> elementos;

    public Set() {
        this.elementos = new ArrayList<>();
    }

    @Override
    public boolean add(T e) {
        if(!this.contains(e)) {
            this.elementos.add(e);
            return true;
        }
        return false;
    }

    @Override
    public boolean addAll(InterfaceSet<T> s) {
        boolean modificado = false;
        Object[] arrayS = s.toArray();
        for(int i = 0; i < arrayS.length; i++) {
            @SuppressWarnings("unchecked")
            T elemento = (T) arrayS[i];
            if (this.add(elemento)) {
                modificado = true;
            }
        }
        return modificado;
    }

    @Override
    public boolean contains(T e) {
        for(int i = 0; i < this.elementos.size(); i++) {
            if (this.elementos.get(i).equals(e)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return this.elementos.size();
    }

    @Override
    public Object[] toArray() {
        return this.elementos.toArray();
    }

    @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            
            for (int i = 0; i < this.elementos.size(); i++) {
                sb.append(this.elementos.get(i).toString());
                if (i < this.elementos.size() - 1) {
                    sb.append(", ");
                }
            }
            
            sb.append("]");
            return sb.toString();
        }
}