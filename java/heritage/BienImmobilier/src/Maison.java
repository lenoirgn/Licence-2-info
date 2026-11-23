public class Maison extends Habitation{
    private float surfaceBatie;

    public Maison(float surface, Adresse adresse, int nbPieces,float surfaceBatie){
        super(surface,adresse,nbPieces);
        this.surfaceBatie=surfaceBatie;
    }
    
}