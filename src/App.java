import com.itm.sistemabancario.structures.NodoArbol;
// import com.itm.sistemabancario.view.MenuView;

public class App {
    public static void main(String[] args) throws Exception {
        // new MenuView().iniciar();
        NodoArbol<String> a = new NodoArbol<>("A");
        NodoArbol<String> b = a.insertarIzquierdo("B");
        NodoArbol<String> c = a.insertarDerecho("C");
        b.insertarIzquierdo("D");
        NodoArbol<String> e = b.insertarDerecho("E");
        e.insertarIzquierdo("G");
        c.insertarDerecho("F");

        postOrden(a);
    }

    static <T> void preOrden(NodoArbol<T> nodo) {
        if (nodo == null) { // caso base: arbol vacio
            return;
        }
        System.out.print(nodo.getDato() + " "); // visitar: al llegar
        preOrden(nodo.getIzquierdo()); // recorrer el subarbol izquierdo
        preOrden(nodo.getDerecho()); // recorrer el subarbol derecho
    }

    static <T> void inOrden(NodoArbol<T> nodo) {
        if (nodo == null) {
            return;
        }
        inOrden(nodo.getIzquierdo());
        System.out.print(nodo.getDato() + " "); // visitar: entre los dos subarboles
        inOrden(nodo.getDerecho());
    }

    static <T> void postOrden(NodoArbol<T> nodo) {
        if (nodo == null) {
            return;
        }
        postOrden(nodo.getIzquierdo());
        postOrden(nodo.getDerecho());
        System.out.print(nodo.getDato() + " "); // visitar: al salir
    }

}
