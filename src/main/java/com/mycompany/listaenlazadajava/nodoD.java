package com.mycompany.listaenlazadajava;

/**
 * Nodo para lista doblemente enlazada.
 * @author bryan
 */
public class nodoD {
    private int dato;
    private nodoD siguiente;
    private nodoD anterior;

    // Constructor para nodo aislado
    public nodoD(int x) {
        this.dato = x;
        this.siguiente = null;
        this.anterior = null;
    }

    // Constructor con referencias explícitas
    public nodoD(int x, nodoD sig, nodoD ant) {
        this.dato = x;
        this.siguiente = sig;
        this.anterior = ant;
    }

    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public nodoD getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(nodoD siguiente) {
        this.siguiente = siguiente;
    }

    public nodoD getAnterior() {
        return anterior;
    }

    public void setAnterior(nodoD anterior) {
        this.anterior = anterior;
    }
}