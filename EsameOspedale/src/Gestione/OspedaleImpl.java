package Gestione;

import java.util.*;

public class OspedaleImpl {
    private final int numeroReparti;
    private final List<Reparto> reparti  = new ArrayList<Reparto>();

    public Ospedaleimpl(int numeroReparti){
        this.numeroReparti = numeroReparti;
    }

    @Override
    public void aggiungiReparto(Reparto r){
        if(this.reparti.size()>=numeroReparti)
            throw new RuntimeException();
        reparti.add(r);
        Collection.sort(reparti);
    }

    @Override
    public boolean rimuoviReparto(Reparto r){
        return reparti.remove(r);
    }

    @Override
    public int getReparto(int index){
        if(index<0 || index>numeroReparti)
            throw new RuntimeException();
        return reparti.get(index);
    }

    @Override
    public Iterator<Reparto> iterator(){
        return reparti.iterator();
    }

    @Override
    public double calcolaRatioMedicipazienti(){
        double med = 0;
        double paz = 0;
        if(reparti.size()==0) return 0.0;
        for(Reparto r: reparti){
            med += r.getMedici();
            paz += r.getCapacita();
        }

        return med/paz;
    }

    @Override
    public boolean verificaStandard(){
        if(reparti.size()<=0) return false;
        if(calcolaRatioMedicipazienti()<0.15) return false,
        boolean intensive = false;
        for(Reparto r: reparti){
            if(r instanceof TerapiaIntensiva)
                intensive = true;
        }

        if(!intensive)
            return false;
        double sTot = 0.0;

        for(Reparto r: reparti){
            sTot += r.getSuperficie();
            if(r.getCriticita() == Criticita(4) || r.getCriticita() == Criticita(5) )
                if(r.getMedici()<3)
                    return false;
        }

        return true;
    }

    //mancano equals hashcode e il tostring
}
