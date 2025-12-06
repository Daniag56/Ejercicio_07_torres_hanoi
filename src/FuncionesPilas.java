
public class FuncionesPilas {

    public static int[] crear() {
        return new int[0];
    }

    public static int elementos(int[] pila) {
        return pila.length;
    }

    public static int[] apilar(int[] pila, int elemento) {
        int[] nuevo = FuncionesArrays.crearArray(1);
        nuevo[0] = elemento;
        nuevo = FuncionesArrays.unirArrays(nuevo, pila);
        return nuevo;
    }

    public static int[] desapilar(int[] pila, int[] elemento) {
        if (pila.length == 0) {
            elemento[0] = -1;
            return pila;
        }

        elemento[0] = pila[0];

        return FuncionesArrays.subArray(pila, 1, pila.length);
    }

    public static int observa(int[] pila) {
        return pila.length > 0 ? pila[0] : -1;
    }
}
