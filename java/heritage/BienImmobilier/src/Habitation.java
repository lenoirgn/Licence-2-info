public class Habitation extends Immobilier{

    private int nbPieces;

    public Habitation(float surface, Adresse adresse, int nbPieces){
        super(surface,adresse);
        this.nbPieces=nbPieces;
    }


    
}