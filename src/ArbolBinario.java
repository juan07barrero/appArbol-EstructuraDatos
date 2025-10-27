import java.util.LinkedList;
import java.util.Queue;

public class ArbolBinario {
    Nodo raiz;

    public boolean estaVacio() {
        return raiz == null;
    }

    public void agregar(int dato) {
        raiz = agregarRec(raiz, dato);
    }

    private Nodo agregarRec(Nodo actual, int dato) {
        if (actual == null) return new Nodo(dato);
        if (dato < actual.dato) actual.izquierda = agregarRec(actual.izquierda, dato);
        else if (dato > actual.dato) actual.derecha = agregarRec(actual.derecha, dato);
        return actual;
    }

    public boolean existe(int dato) {
        return existeRec(raiz, dato);
    }

    private boolean existeRec(Nodo actual, int dato) {
        if (actual == null) return false;
        if (dato == actual.dato) return true;
        return dato < actual.dato
                ? existeRec(actual.izquierda, dato)
                : existeRec(actual.derecha, dato);
    }

    public void eliminar(int dato) {
        raiz = eliminarRec(raiz, dato);
    }

    private Nodo eliminarRec(Nodo actual, int dato) {
        if (actual == null) return null;

        if (dato < actual.dato) actual.izquierda = eliminarRec(actual.izquierda, dato);
        else if (dato > actual.dato) actual.derecha = eliminarRec(actual.derecha, dato);
        else {
            if (actual.izquierda == null) return actual.derecha;
            if (actual.derecha == null) return actual.izquierda;

            actual.dato = obtenerMenor(actual.derecha);
            actual.derecha = eliminarRec(actual.derecha, actual.dato);
        }
        return actual;
    }

    public void borrarArbol() {
        raiz = null;
    }

    public int obtenerMenor() {
        if (raiz == null) throw new IllegalStateException("Árbol vacío");
        return obtenerMenor(raiz);
    }

    private int obtenerMenor(Nodo nodo) {
        while (nodo.izquierda != null) nodo = nodo.izquierda;
        return nodo.dato;
    }

    public int obtenerMayor() {
        if (raiz == null) throw new IllegalStateException("Árbol vacío");
        Nodo actual = raiz;
        while (actual.derecha != null) actual = actual.derecha;
        return actual.dato;
    }

    public int obtenerAltura() {
        return alturaRec(raiz);
    }

    private int alturaRec(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + Math.max(alturaRec(nodo.izquierda), alturaRec(nodo.derecha));
    }

    public int obtenerPeso() {
        return contarNodos(raiz);
    }

    private int contarNodos(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contarNodos(nodo.izquierda) + contarNodos(nodo.derecha);
    }

    public int contarHojas() {
        return contarHojasRec(raiz);
    }

    private int contarHojasRec(Nodo nodo) {
        if (nodo == null) return 0;
        if (nodo.izquierda == null && nodo.derecha == null) return 1;
        return contarHojasRec(nodo.izquierda) + contarHojasRec(nodo.derecha);
    }

    public String inOrden() {
        StringBuilder sb = new StringBuilder();
        inOrdenRec(raiz, sb);
        return sb.toString();
    }

    private void inOrdenRec(Nodo nodo, StringBuilder sb) {
        if (nodo != null) {
            inOrdenRec(nodo.izquierda, sb);
            sb.append(nodo.dato).append(" ");
            inOrdenRec(nodo.derecha, sb);
        }
    }

    public String preOrden() {
        StringBuilder sb = new StringBuilder();
        preOrdenRec(raiz, sb);
        return sb.toString();
    }

    private void preOrdenRec(Nodo nodo, StringBuilder sb) {
        if (nodo != null) {
            sb.append(nodo.dato).append(" ");
            preOrdenRec(nodo.izquierda, sb);
            preOrdenRec(nodo.derecha, sb);
        }
    }

    public String postOrden() {
        StringBuilder sb = new StringBuilder();
        postOrdenRec(raiz, sb);
        return sb.toString();
    }

    private void postOrdenRec(Nodo nodo, StringBuilder sb) {
        if (nodo != null) {
            postOrdenRec(nodo.izquierda, sb);
            postOrdenRec(nodo.derecha, sb);
            sb.append(nodo.dato).append(" ");
        }
    }

    public String recorridoAmplitud() {
        if (raiz == null) return "";
        StringBuilder sb = new StringBuilder();
        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();
            sb.append(actual.dato).append(" ");
            if (actual.izquierda != null) cola.add(actual.izquierda);
            if (actual.derecha != null) cola.add(actual.derecha);
        }
        return sb.toString();
    }
}

