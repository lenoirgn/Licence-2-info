public class Ecole extends BatPro {
    private int nbsalles;
    private NiveauScolaire niveau;

    public Ecole(float surface, Adresse adresse, int nbSalles, NiveauScolaire niveau){
        super(surface, adresse);
        this.nbsalles = nbSalles;
        this.niveau = niveau;
    }

    public float surfaceImpo(){
        return 0.0f;
    }
}