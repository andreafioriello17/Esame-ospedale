package Gestione;

public interface Reparto extends Comparable<Reparto>{
    CodiceReparto getCodice();
    CapacitaPazienti getCapacita();
    Superficie getSuperficie();
    Criticita getCriticita();
    NomeReparto getNome();
    int getMedici();

    @Override
    default int compareTo(Reparto r){
        return getCodice().codice.compareTo(r.getCodice().codice);
    }

}
