package com.itm.sistemabancario.structures;

public class NodoArbol<T> {
    private T dato;
    private NodoArbol<T> izquierdo;
    private NodoArbol<T> derecho;

    public NodoArbol(T dato) {
        this.dato = dato;
        this.izquierdo = null; // sin hijo izquierdo todavia
        this.derecho = null; // sin hijo derecho todavia
    }

    public T getDato() {
        return dato;
    }

    public NodoArbol<T> getIzquierdo() {
        return izquierdo;
    }

    public NodoArbol<T> getDerecho() {
        return derecho;
    }

    public NodoArbol<T> insertarIzquierdo(T dato) {
        if (izquierdo != null) {
            throw new IllegalStateException("El lado izquierdo de " + this.dato + " ya esta ocupado");
        }
        izquierdo = new NodoArbol<>(dato);
        return izquierdo;
    }

    public NodoArbol<T> insertarDerecho(T dato) {
        if (derecho != null) {
            throw new IllegalStateException("El lado derecho de " + this.dato + " ya esta ocupado");
        }
        derecho = new NodoArbol<>(dato);
        return derecho;
    }
}