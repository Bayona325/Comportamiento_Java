package com.adrian.chain_responsability;

public class Cajero extends Aprovador {
    @Override
    public void aprobarDescuento(int porcentaje) {
        if(porcentaje <= 10) System.out.println("Aprovado por el Gerente");
        else if(siguiente != null) siguiente.aprobarDescuento(porcentaje);
        else System.out.println("No aprovado :'C");
    }
}
