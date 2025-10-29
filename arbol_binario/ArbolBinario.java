package arbol_binario;

public class ArbolBinario<T extends Comparable<T>> {
    private Nodo<T> raiz;
    private int peso;

    public ArbolBinario() {
        this.raiz = null;
        this.peso = 0;
    }

    public Nodo<T> getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo<T> raiz) {
        this.raiz = raiz;
    }

    public int getPeso() {
        return peso;
    }

    public void insertar(Nodo<T> nodo, Nodo<T> hijo) {
        if (nodo == null) {
            this.raiz = hijo;
            peso++;

        } else {
            if (nodo.getValor().compareTo(hijo.getValor()) == 0) {
                System.out.println("El valor " + hijo.getValor() + "ya existe en el arbol");
                return;
            }
            if (nodo.getValor().compareTo(hijo.getValor()) > 0) {
                if (nodo.getHijoIzquierdo() == null) {
                    System.out.println("Insertando en izquierdo");
                    peso++;
                    nodo.setHijoIzquierdo(hijo);
                } else {

                    insertar(nodo.getHijoIzquierdo(), hijo);
                }
            } else {
                if (nodo.getHijoDerecho() == null) {
                    System.out.println("Insertando en derecho");
                    peso++;
                    nodo.setHijoDerecho(hijo);
                } else {

                    insertar(nodo.getHijoDerecho(), hijo);
                }
            }

        }
    }

    public void recorrerRecursivo(Nodo<T> nodo) {
        if (nodo != null) {
            System.out.println(nodo.getValor());
            recorrerRecursivo(nodo.getHijoIzquierdo());
            recorrerRecursivo(nodo.getHijoDerecho());
        }
    }

    private void dibujarRec(Nodo<T> nodo, String pref, boolean isLeft) {
        if (nodo == null)
            return;
        String connector = (isLeft ? "|-- " : "\\-- ");
        String lado = isLeft ? " (izq)" : " (der)";
        System.out.println(pref + connector + nodo.getValor() + lado);
        String childPref = pref + (isLeft ? "|   " : "    ");
        dibujarRec(nodo.getHijoIzquierdo(), childPref, true);
        dibujarRec(nodo.getHijoDerecho(), childPref, false);
    }

    public void dibujarArbol() {
        if (raiz == null) {
            System.out.println("(árbol vacío)");
            return;
        }
        // imprimir la raíz sin prefijo y luego los hijos recursivamente
        System.out.println(raiz.getValor());
        dibujarRec(raiz.getHijoIzquierdo(), "", true);
        dibujarRec(raiz.getHijoDerecho(), "", false);
    }

    public void recorrerInOrden(Nodo<T> nodo) {
        if (nodo != null) {
            recorrerInOrden(nodo.getHijoIzquierdo());
            System.out.println(nodo.getValor());
            recorrerInOrden(nodo.getHijoDerecho());
        }
    }

    public void recorrerPreOrden(Nodo<T> nodo) {
        if (nodo != null) {
            System.out.println(nodo.getValor());
            recorrerPreOrden(nodo.getHijoIzquierdo());
            recorrerPreOrden(nodo.getHijoDerecho());
        }
    }

    public void recorrerPostOrden(Nodo<T> nodo) {
        if (nodo != null) {
            recorrerPostOrden(nodo.getHijoIzquierdo());
            recorrerPostOrden(nodo.getHijoDerecho());
            System.out.println(nodo.getValor());
        }
    }

    public int obtenerAltura() {
        return obtenerAlturaRec(raiz);
    }

    private int obtenerAlturaRec(Nodo<T> r) {

        if (r == null) {
            return 0;
        }
        int alturaIzq = obtenerAlturaRec(r.getHijoIzquierdo());
        int alturaDer = obtenerAlturaRec(r.getHijoDerecho());
        return Math.max(alturaIzq, alturaDer) + 1;
    }

    public boolean buscar(Nodo<T> nodo, T valor) {

        if (nodo == null) {
            return false;
        }
        if (nodo.getValor().compareTo(valor) == 0) {
            return true;
        }
        if (nodo.getValor().compareTo(valor) > 0) {
            return buscar(nodo.getHijoIzquierdo(), valor);
        } else {
            return buscar(nodo.getHijoDerecho(), valor);
        }
    }

    public void borrar(Nodo<T> nodo, T valor) {
        raiz = borrarRec(raiz, valor);
    }

    private Nodo<T> borrarRec(Nodo<T> nodo, T valor) {
        if (nodo == null) {
            return null;
        }

        int cmp = nodo.getValor().compareTo(valor);
        if (cmp > 0) {
            nodo.setHijoIzquierdo(borrarRec(nodo.getHijoIzquierdo(), valor));
        } else if (cmp < 0) {
            nodo.setHijoDerecho(borrarRec(nodo.getHijoDerecho(), valor));
        } else {
            // nodo encontrado: tres casos
            // caso 1: sin hijos
            if (nodo.getHijoIzquierdo() == null && nodo.getHijoDerecho() == null) {
                peso--;
                return null;
            }
            // caso 2: un solo hijo
            if (nodo.getHijoIzquierdo() == null) {
                peso--;
                return nodo.getHijoDerecho();
            } else if (nodo.getHijoDerecho() == null) {
                peso--;
                return nodo.getHijoIzquierdo();
            }
            // caso 3: dos hijos -> usar sucesor inorder (mínimo del subárbol derecho)
            Nodo<T> sucesor = encontrarMin(nodo.getHijoDerecho());
            // reemplazar valor del nodo por el sucesor
            nodo.setValor(sucesor.getValor());
            // borrar el sucesor en el subárbol derecho
            nodo.setHijoDerecho(borrarRec(nodo.getHijoDerecho(), sucesor.getValor()));
            // peso ya decrementado cuando se elimina el sucesor en la recursión
        }
        return nodo;
    }

    private Nodo<T> encontrarMin(Nodo<T> nodo) {
        Nodo<T> actual = nodo;
        while (actual.getHijoIzquierdo() != null) {
            actual = actual.getHijoIzquierdo();
        }
        return actual;
    }
}
