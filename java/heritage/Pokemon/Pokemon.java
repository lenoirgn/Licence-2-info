
public class Pokemon{
    private String nom;
    protected double poids;
    public Pokemon(String nom, double poids){
        this.nom=nom;
        this.poids=poids;
    }
    public double vitesse(){
        return PokemonWorld.energyLevel();
    }

    public double energy(){
        return 0;
    }
}