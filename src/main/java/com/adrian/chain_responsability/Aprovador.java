package com.adrian.chain_responsability;

public abstract class Aprovador {
    protected Aprovador siguiente;
    public void setSiguiente(Aprovador siguiente) {
        this.siguiente = siguiente;
    }
    public abstract void aprobarDescuento(int porcentaje);
}
