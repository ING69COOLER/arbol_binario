package arbol_binario;

public class MainArbolBinario {
        
    public static void main(String[] args) {
        ArbolBinario<Integer> arbol = new ArbolBinario<Integer>();
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(10));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(4));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(2));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(5));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(3));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(4));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(15));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(16));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(12));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(13));
        arbol.insertar(arbol.getRaiz(), new Nodo<Integer>(11));

        //arbol.recorrerRecursivo(arbol.getRaiz());
        //arbol.recorrerPostOrden(arbol.getRaiz());
        //arbol.recorrerPreOrden(arbol.getRaiz());
        //arbol.recorrerInOrden(arbol.getRaiz());
        //System.out.println("El peso del arbol es: " + arbol.getPeso());
        arbol.dibujarArbol();
        System.out.println("La altura del arbol es: " + arbol.obtenerAltura());
        System.out.println("El valor 12 esta en el arbol: " + arbol.buscar(arbol.getRaiz(), 12));
        arbol.borrar(arbol.getRaiz(), 12);
        System.out.println("El valor 12 esta en el arbol: " + arbol.buscar(arbol.getRaiz(), 12));
        arbol.dibujarArbol();
        
    }
}
