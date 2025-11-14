import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class Program {

    public static void main(String[] args) {
        int[] array = { 3, 2, 5, 4, 7, 6, 9, 8, 10, 1, 0 };
        List<Integer> list = new ArrayList<>(Arrays.asList(3, 2, 5, 4, 7, 6, 9, 8, 10, 1, 0));

        System.out.println("BUBBLE SORT:");
        bubbleSort(array);
        System.out.println(Arrays.toString(array));

        System.out.println("QUICK SORT");
        System.out.println(quickSort(list));

        System.out.println("SELECTION SORT");
        System.out.println(selectionSort(list));
    }

    public static void bubbleSort(int[] array) {
        int tamanhoArray = array.length;
        for(int i = 0; i < tamanhoArray; i++){
            for(int j = 0; j < tamanhoArray - 1; j++) {
                boolean deveTrocar = array[j] > array[j + 1];
                if(deveTrocar) {
                    int aux = array[j];
                    array[j] = array[j+1];
                    array[j+1] = aux;
                }
            }
        }
    }

    public static List<Integer> quickSort(List<Integer> array) {
        if (array.size() < 2) {
            return array;
        }
        Integer pivo = array.get(0);
        List<Integer> menoresQuePivo = array.stream().skip(1).filter(el -> el <= pivo).toList();
        List<Integer> maioresQuePivo = array.stream().skip(1).filter(el -> el > pivo).toList();
        return Stream.of(
                        quickSort(menoresQuePivo).stream(),
                        Stream.of(pivo),
                        quickSort(maioresQuePivo).stream())
                .flatMap(Function.identity()).toList();
    }

    public static List<Integer> selectionSort(List<Integer> array) {
        List<Integer> listaOrdenada = new ArrayList<>();
        while (!array.isEmpty()) {
            int menorIndex = buscaMenor(array);
            int menor = array.get(menorIndex);
            listaOrdenada.add(menor);
            array.remove(menorIndex);
        }
        return listaOrdenada;
    }

    public static int buscaMenor(List<Integer> array) {
        int menor = array.get(0);
        int menorIndex = 0;
        for (int i = 1; i < array.size(); i++) {
            int number = array.get(i);
            if (number < menor) {
                menor = number;
                menorIndex = i;
            }
        }
        return menorIndex;
    }

}
