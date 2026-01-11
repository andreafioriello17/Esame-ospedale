package Gestione;

public interface Ospedale extends Iterable<Reparto>{
    void aggiungiReparto(Reparto r);
    boolean rimuoviReparto(Reparto r);
    Reparto getReparto(int index);
    double calcolaRatioMediciPazienti();
    boolean verificaStandard();
}
