// Arquivo: ConjuntoDasPartes.java

public class main {

    /**
     * The function below will compute and return all subsets of a given set A.
     * * - Obtain the input set and validate if its size is within the limit of 4 elements.
     * - Initialize the main Set of subsets and add the empty set to it.
     * - Convert the input set into an array to access the elements.
     * - Iterate over the elements of the input array using a for-loop.
     * - Create a temporary Set to hold new combinations.
     * - Iterate over the subsets already present in the main Set.
     * - Create a copy of each existing subset and add the current element to it.
     * - Store these new combinations in the temporary Set.
     * - Merge the temporary Set into the main Set.
     * - Print the output (handled in the main execution) and return the final Set.
     */
    public static <T> InterfaceSet<InterfaceSet<T>> getSubSet(InterfaceSet<T> conjuntoOriginal) {

        if (conjuntoOriginal.size() > 4) {
            throw new IllegalArgumentException("Erro: O conjunto informado excede o limite máximo de 4 elementos.");
        }

        InterfaceSet<InterfaceSet<T>> todosSubconjuntos = new Set<>();
        todosSubconjuntos.add(new Set<>());
        Object[] elementos = conjuntoOriginal.toArray();

        for(int i = 0; i < elementos.length; i++) {
            
            T elementoAtual = (T) elementos[i];
            InterfaceSet<InterfaceSet<T>> novosSubconjuntos = new Set<>();
            Object[] subconjuntosExistentes = todosSubconjuntos.toArray();

            for(int j = 0; j < subconjuntosExistentes.length; j++) {
                

                InterfaceSet<T> subconjunto = (InterfaceSet<T>) subconjuntosExistentes[j];
                InterfaceSet<T> novaCombinacao = new Set<>();
                novaCombinacao.addAll(subconjunto);
                novaCombinacao.add(elementoAtual);
                novosSubconjuntos.add(novaCombinacao);
            }

            todosSubconjuntos.addAll(novosSubconjuntos);
        }

        return todosSubconjuntos;
    }

    public static void main(String[] args) {
        InterfaceSet<Integer> A = new Set<>();
        
        A.add(1);
        A.add(2);
        A.add(3);
        A.add(4);

        InterfaceSet<InterfaceSet<Integer>> resultado = getSubSet(A);

        System.out.println("Total de subconjuntos gerados: " + resultado.size());
        System.out.println("Subconjuntos gerados: " + resultado.toString());
    }
}