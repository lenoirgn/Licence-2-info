public class Appart extends Habitation{
    private int numeroEtage;

    public Appart(float surface, Adresse adresse, int nbPieces,int numeroEtage){
        super(surface,adresse,nbPieces);
        this.numeroEtage=numeroEtage;
    }
    
}