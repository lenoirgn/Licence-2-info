public class Terre extends Pokemon{
    protected double taille;
    protected int nbPattes;

    public Terre(String nom, double poids, double taille, int nbPattes){
        super(nom, poids);
        this.taille = taille;
        this.nbPattes = nbPattes;
    }
    @Override
    public double vitesse(){
        return super.vitesse()*this.nbPattes * ((this.poids + 1)/10) * 2;
    }
}