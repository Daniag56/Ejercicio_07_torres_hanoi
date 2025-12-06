public class FuncionesArrays {
    /**
     * 
     * @param n dimension del array
     * @return array con la division proporcionada
     */
    public static int[] crearArray(int n) {
        return new int[n];
    }

    /**
     * 
     * @param array array origen para copiar
     * @return nuevo array copiado
     */
    @SuppressWarnings("ManualArrayToCollectionCopy")
    public static int[] copiarArray(int[] array) {
        int[] nuevo = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            nuevo[i] = array[i];
        }
        return nuevo;
    }

    /**
     * 
     * @param array array para rellenar
     * @param min   valor minimo
     * @param max   valor maximo
     * @param copia Indica si se debe copiar el array antes de rellenarlo
     * @return Array con valores aleatorios
     */
    public static int[] rellenarArray(int[] array, int min, int max, boolean copia) {
        int[] nuevo = null;
        if (copia) {
            nuevo = copiarArray(array);
            array = nuevo;
        }
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * (max - min)) + min;
        }
        return array;
    }

    /**
     * 
     * @param arrayOrigen  array original
     * @param arrayDestino donde volcaremos la informacion una vez trabajada
     * @param posicion     la posicion en memoria a la que accederemos
     * @return
     */
    public static int[] volcarArray(int[] arrayOrigen, int[] arrayDestino, int posicion) {
        int elementosACopiar = Math.min(arrayOrigen.length, (arrayDestino.length - posicion));
        for (int i = 0; i < elementosACopiar; i++) {
            arrayDestino[posicion + i] = arrayOrigen[i];
        }
        return arrayDestino;
    }

    /**
     * 
     * @param array1
     * @param array2
     * @return nuevo array formado por los dos arrays
     */
    public static int[] unirArrays(int[] array1, int[] array2) {
        int[] nuevo = crearArray(array1.length + array2.length);
        volcarArray(array2, volcarArray(array1, nuevo, 0), array1.length);
        return nuevo;
    }

    /**
     * 
     * @param array
     * @param inicio
     * @param fin
     * @return
     */
    public static int[] subArray(int[] array, int inicio, int fin) {
        if (inicio < 0)
            inicio = 0;
        if (fin > array.length)
            fin = array.length;
        if (inicio > fin)
            inicio = fin;

        int[] nuevo = new int[fin - inicio];

        for (int i = inicio; i < fin; i++) {
            nuevo[i - inicio] = array[i];
        }

        return nuevo;
    }
}
