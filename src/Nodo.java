public class Nodo {
    int dato;
    Nodo izquierda;
    Nodo derecha;
    int x, y; // Para dibujo en pantalla

    public Nodo(int dato) {
        this.dato = dato;
        this.izquierda = null;
        this.derecha = null;
    }
}
