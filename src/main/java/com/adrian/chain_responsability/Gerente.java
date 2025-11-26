package com.adrian.chain_responsability;

public class Gerente extends Aprovador {
    @Override
    public void aprobarDescuento(int porcentaje) {
        if(porcentaje <= 25) System.out.println("Aprovado por el Gerente");
        else if(siguiente != null) siguiente.aprobarDescuento(porcentaje);
        else System.out.println("No aprovado :'C");
    }
}
