package arbol_binario;

public class Nodo<T> {
    private T valor;
    private Nodo<T> hijoIzquierdo;
    private Nodo<T> hijoDerecho;

    public Nodo(T valor) {
        this.valor = valor;
    }

    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }

    public Nodo<T> getHijoIzquierdo() {
        return hijoIzquierdo;
    }

    public void setHijoIzquierdo(Nodo<T> hijoIzquierdo) {
        this.hijoIzquierdo = hijoIzquierdo;
    }

    public Nodo<T> getHijoDerecho() {
        return hijoDerecho;
    }
    public void setHijoDerecho(Nodo<T> hijoDerecho) {
        this.hijoDerecho = hijoDerecho;
    }
    

}