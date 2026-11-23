public class Terratifs extends Terre{

    private int coeffVit;
    public Terratifs(String nom, double poids, double taille, int nbPattes, int coeffVit){
        super(nom, poids, taille, nbPattes);
        this.coeffVit = coeffVit;
    }
    @Override
    public double energy(){
        return this.coeffVit * (this.taille*this.taille)* 100;
    }
}