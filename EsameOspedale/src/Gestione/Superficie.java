package Gestione;

public record Superficie() {
    public Superficie(double metriQuadri){
        if(metriQuadri < 20.0 || metriQuadri > 2000.0)
            throw new IllegalArgumentException();
    }
}
