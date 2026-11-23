public class Aqua extends Pokemon{
    protected int nbNageoires;

    public Aqua (String nom, double poids, int nbNageoires){
        super(nom, poids);
        this.nbNageoires = nbNageoires;
    }
    @Override
    public double vitesse(){
        return super.vitesse()*this.nbNageoires*(this.poids/25);
    }

    @Override
    public double energy(){
        return this.poids/2;
    }
}