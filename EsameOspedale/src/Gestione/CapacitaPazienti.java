package Gestione;

public record CapacitaPazienti() {
    public CapacitaPazienti(int capacita){
        if(capacita<2 || capacita > 120)
            throw new IllegalArgumentException();
    }
}
