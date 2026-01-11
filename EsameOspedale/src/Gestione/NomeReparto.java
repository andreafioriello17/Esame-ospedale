package Gestione;

public record NomeReparto() {
    public NomeReparto(String nome){
        if(!nome.matches("^[A-Z]{1}\\w{3,49}"))
            throw new IllegalArgumentException();
    }
}
