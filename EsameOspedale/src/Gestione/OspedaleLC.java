package Gestione;

import java.util.NoSuchElementException;

public class OspedaleLC implements Ospedale{

    private class Nodo{
        Reparto info;
        Nodo next;
        Nodo(Reparto info, Nodo next){
            this.info = info;
            this.next = next;
        }
    }

    private Nodo head;
    private int size = 0;
    private final int numeroReparti;

    OspedaleLC(int numeroReparti){
        this.head = null;
        this.size = 0;
        this.numeroReparti = numeroReparti;
    }

    @Override
    void aggiungiReparto(Reparto r){
        if(size > = numeroReparti)
            throw new RuntimeException();
        Nodo nuovo = new Nodo(r, null);

        if(head == null || r.compareTo(head.info)<0){
            nuovo.next = head;
            head = nuovo;
        }
        else{
            Nodo corrente = head;
            while(corrente.next != null && r.compareTo(corrente.next.info)>0){
                corrente = corrente.next;}
            nuovo.next = corrente.next;
            corrente.next = nuovo;
        }
        size++;
    }

    @Override
    public boolean rimuoviReparto(Reparto r){
        if(head == null) return false;
        if(head.info.equals(r)){
            head = head.next;
            size--;
        }
        Nodo corrente = head;
        while(corrente.next != null){
            if(corrente.next.info.equals(r)){
                corrente.next = corrente.next.next;
                size--;
                return true;
            }
            corrente = corrente.next;
        }
        return false;
    }

    @Override
    public Iterator <Reparto> iterator(){
        return new Iterator<Reparto>(){
            private Nodo corrente = head;

            @Override
            public boolean hasNext(){
                return corrente != null;
            }

            @Override
            public Reparto next(){
                if(!hasNext) throw new NoSuchElementException();
                Reparto dato = corrente.info;
                corrente = corrente.next;
                return dato;
            }
        }
    }

    @Override
    Reparto getreparto(int index){
        if(head == null)
            throw new NoSuchElementException();
        if(size<index || index > numeroReparti)
            throw new NoSuchElementException();
        if(index == 0){
            return head.info;}
        else{
            Nodo corrente = head;
            int conto = 0;
            while(conto!=index){
                corrente = corrente.next;
                conto++;
            }
            return corrente.info;
        }
    }

    @Override
    double calcolaRatioMediciPazienti(){
        if (head == null) return 0;

        double med = 0.0;
        double paz = 0.0;

        Nodo corrente = head;
        while(corrente!= null){
            med += corrente.info.getMedici();
            paz += corrente.info.getCapacita();
        }
        return med/paz;
    }

    @Override
    boolean verificaStandard(){
        if(head == null) return false;
        if(calcolaRatioMediciPazienti()<0.15) return false;
        boolean intensive = false;
        double sTot = 0.0;
        Nodo corrente = head;
        while(corrente!=null){
            if(corrente.info instanceof TerapiaIntensiva){
                intensive = true;
            }
            sTot = corrente.info.getSuperficie();
            if(corrente.info.getCriticita() == Criticita(4) || corrente.info.getCriticita() == Criticita(5)){
                if(corrente.info.getMedici() < 3){
                    return false;
                }

            }
        }
        if(!intensive) return false;
        if(sTot<5000.0) return false;

        return true;
    }

}
