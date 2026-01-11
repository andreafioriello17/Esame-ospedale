package Gestione;

public record CodiceReparto() {
    public CodiceReparto(String codice){
        if(!codice.matches("^[A-Z]{3}\\d{3}"))
            throw new IllegalArgumentException();
    }

}
