package Gestione;

public class MedicinaGenerale extends RepartoAb{
    private final int medici;

    public MedicinaGenerale(CodiceReparto codice, NomeReparto nome, CapacitaPazienti capacita, Superficie superficie, Criticita criticita, int medici){
        super(codice,nome,capacita,superficie,criticita);
        if(medici<1)
            throw new IllegalArgumentException();
        this.medici = medici;
    }

    @Override
    public int getMedici(){
        return this.medici;
    }
}
