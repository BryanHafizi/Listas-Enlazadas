package com.mycompany.listaenlazadajava;

/**
 * Implementación completa de Lista Doblemente Enlazada.
 * @author bryan
 */
public class ListaDoble {
    private int tamanio;
    private nodoD cabeza;
    private nodoD cola;

    // Constructor: inicializa ambos extremos en null
    public ListaDoble() {
        this.tamanio = 0;
        this.cabeza = null;
        this.cola = null;
    }

    // Verifica si la lista no tiene elementos
    public boolean estaVacia() {
        return cabeza == null;
    }

    // Devuelve la cantidad de elementos actuales
    public int getTamano() {
        return tamanio;
    }

    // Inserta un elemento al inicio y actualiza cabeza/cola
    public void insertarAlInicio(int dato) {
        nodoD nuevo = new nodoD(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }
        tamanio++;
    }

    // Inserta un elemento al final en O(1) usando el apuntador cola
    public void insertarAlFinal(int dato) {
        nodoD nuevo = new nodoD(dato);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        }
        tamanio++;
    }

    // 1. Inserta en una posición específica (0 <= pos <= tamanio)
    public void insertarEnPosicion(int pos, int dato) {
        if (pos < 0 || pos > tamanio) {
            throw new IndexOutOfBoundsException("Posición fuera de rango: " + pos);
        }
        if (pos == 0) {
            insertarAlInicio(dato);
        } else if (pos == tamanio) {
            insertarAlFinal(dato);
        } else {
            nodoD actual = obtenerNodo(pos);
            nodoD previo = actual.getAnterior();
            nodoD nuevo = new nodoD(dato, actual, previo);

            previo.setSiguiente(nuevo);
            actual.setAnterior(nuevo);
            tamanio++;
        }
    }

    // 2. Inserta manteniendo orden ascendente y actualizando cabeza, cola y dobles enlaces
    public void insertarOrdenado(int dato) {
        if (estaVacia() || cabeza.getDato() >= dato) {
            insertarAlInicio(dato);
        } else if (cola.getDato() <= dato) {
            insertarAlFinal(dato);
        } else {
            nodoD aux = cabeza;
            while (aux.getSiguiente() != null && aux.getSiguiente().getDato() < dato) {
                aux = aux.getSiguiente();
            }
            nodoD siguiente = aux.getSiguiente();
            nodoD nuevo = new nodoD(dato, siguiente, aux);

            aux.setSiguiente(nuevo);
            siguiente.setAnterior(nuevo);
            tamanio++;
        }
    }

    // Elimina el primer nodo y devuelve su valor
    public int eliminarInicio() {
        if (estaVacia()) {
            throw new IllegalStateException("La lista está vacía.");
        }
        int dato = cabeza.getDato();
        if (cabeza == cola) { // Solo había un nodo
            cabeza = null;
            cola = null;
        } else {
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);
        }
        tamanio--;
        return dato;
    }

    // 3. Elimina el último nodo usando cola y devuelve true si tuvo éxito
    public boolean eliminarUltimo() {
        if (estaVacia()) {
            return false;
        }
        if (cabeza == cola) { // Solo había un nodo
            cabeza = null;
            cola = null;
        } else {
            cola = cola.getAnterior();
            cola.setSiguiente(null);
        }
        tamanio--;
        return true;
    }

    // 4. Elimina el nodo en la posición indicada (0 <= pos < tamanio) y retorna su dato
    public int eliminarEnPosicion(int pos) {
        if (pos < 0 || pos >= tamanio) {
            throw new IndexOutOfBoundsException("Posición fuera de rango: " + pos);
        }
        if (pos == 0) {
            return eliminarInicio();
        }
        if (pos == tamanio - 1) {
            int dato = cola.getDato();
            eliminarUltimo();
            return dato;
        }

        nodoD objetivo = obtenerNodo(pos);
        int dato = objetivo.getDato();
        nodoD previo = objetivo.getAnterior();
        nodoD siguiente = objetivo.getSiguiente();

        previo.setSiguiente(siguiente);
        siguiente.setAnterior(previo);

        // Limpiar referencias del nodo eliminado
        objetivo.setAnterior(null);
        objetivo.setSiguiente(null);
        tamanio--;
        return dato;
    }

    // 5. Busca la primera ocurrencia de x y la elimina; retorna true si existía
    public boolean eliminarPorValor(int x) {
        if (estaVacia()) {
            return false;
        }
        nodoD aux = cabeza;
        while (aux != null && aux.getDato() != x) {
            aux = aux.getSiguiente();
        }
        if (aux == null) {
            return false; // No se encontró el valor
        }
        if (aux == cabeza) {
            eliminarInicio();
            return true;
        }
        if (aux == cola) {
            return eliminarUltimo();
        }

        // Nodo intermedio
        aux.getAnterior().setSiguiente(aux.getSiguiente());
        aux.getSiguiente().setAnterior(aux.getAnterior());
        aux.setAnterior(null);
        aux.setSiguiente(null);
        tamanio--;
        return true;
    }

    // Busca si existe un dato en la lista
    public boolean buscar(int dato) {
        nodoD aux = cabeza;
        while (aux != null) {
            if (aux.getDato() == dato) {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    // Obtiene el nodo en un índice válido (optimizado desde cabeza o cola)
    public nodoD obtenerNodo(int indice) {
        if (indice < 0 || indice >= tamanio) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
        nodoD aux;
        if (indice < tamanio / 2) {
            aux = cabeza;
            for (int i = 0; i < indice; i++) {
                aux = aux.getSiguiente();
            }
        } else {
            aux = cola;
            for (int i = tamanio - 1; i > indice; i--) {
                aux = aux.getAnterior();
            }
        }
        return aux;
    }

    // Actualiza el valor de un nodo existente
    public void actualizar(int pos, int dato) {
        nodoD referencia = obtenerNodo(pos);
        referencia.setDato(dato);
    }

    // Recorrido hacia adelante (cabeza -> cola)
    @Override
    public String toString() {
        StringBuilder res = new StringBuilder("null <- ");
        nodoD aux = cabeza;
        while (aux != null) {
            res.append(aux.getDato());
            if (aux.getSiguiente() != null) {
                res.append(" <-> ");
            }
            aux = aux.getSiguiente();
        }
        res.append(" -> null");
        return res.toString();
    }

    // Recorrido inverso (cola -> cabeza) para verificar enlaces anteriores
    public String toStringInverso() {
        StringBuilder res = new StringBuilder("null <- ");
        nodoD aux = cola;
        while (aux != null) {
            res.append(aux.getDato());
            if (aux.getAnterior() != null) {
                res.append(" <-> ");
            }
            aux = aux.getAnterior();
        }
        res.append(" -> null");
        return res.toString();
    }
}