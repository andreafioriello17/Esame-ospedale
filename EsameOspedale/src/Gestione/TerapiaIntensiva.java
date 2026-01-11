package Gestione;

public class TerapiaIntensiva extends RepartoAb{
    private final int medici;
    private final Monitoraggio monitoraggio;

    public TerapiaIntensiva(CodiceReparto codice, NomeReparto nome, CapacitaPazienti capacita, Superficie superficie, Criticita criticita, int medici, Monitoraggio monitoraggio){
        super(codice,nome,capacita,superficie,criticita);
        if(medici<3)
            throw new IllegalArgumentException();
        this.medici = medici;
        this.monitoraggio = monitoraggio;
    }

    @Override
    public int getMedici(){
        return this.medici;
    }

    @Override
    public Monitoraggio getMonitoraggio(){
        return this.monitoraggio;
    }

}
