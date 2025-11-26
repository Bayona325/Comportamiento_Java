package com.adrian.chain_responsability;

public class Supervisor extends Aprovador {
    @Override
    public void aprobarDescuento(int porcentaje) {
        if(porcentaje <= 20) System.out.println("Aprovado por el supervisor");
        else if(siguiente != null) siguiente.aprobarDescuento(porcentaje);
        else System.out.println("No aprovado :'C");
    }
    
}
