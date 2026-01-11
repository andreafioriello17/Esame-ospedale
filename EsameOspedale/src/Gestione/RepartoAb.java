package Gestione;

import static java.util.Objects.*;

public abstract class RepartoAb implements Reparto{
    private final CodiceReparto codice;
    private final NomeReparto nome;
    private final CapacitaPazienti capacita;
    private final Superficie superficie;
    private final Criticita criticita;

    public RepartoAb(CodiceReparto codice, NomeReparto nome, CapacitaPazienti capacita, Superficie superficie, Criticita criticita){
        this.codice = codice;
        this.nome = nome;
        this.capacita = capacita;
        this.superficie = superficie;
        this.criticita = criticita;
    }


    @Override
    public CodiceReparto getCodice(){
        return this.codice;
    }
    @Override
    public NomeReparto getNome(){
        return this.nome;
    }
    @Override
    public CapacitaPazienti getCapacita(){
        return this.capacita;
    }
    @Override
    public Superficie getSuperficie(){
        return this.superficie;
    }
    @Override
    public Criticita getCriticita(){
        return this.criticita;
    }



    @Override
    public String toString(){
        return "Reparto: " + getCodice() + "di nome: " + getNome();
    }

    @Override
    public int hashCode(Object r){
        return hash(codice,nome,capacita,superficie,criticita);
    }

    @Override
    public boolean equals(Object o){
        if(o == null) return false;
        if(!(o instanceof RepartoAb r)) return false;

        return Object.equals(nome,r.nome) &&
                Object.equals(codice, r.codice)&&
                Object.equals(capacita, r.capacita)&&
                Object.equals(superficie, r.superficie)&&
                Object.equals(criticita, r.criticita);
    }

}

