public class Aqualents extends Aqua implements Telepathe{

    public Aqualents(String nom, double poids, int nbNageoires){
        super(nom, poids, nbNageoires);
    }

    @Override
    public double vitesse(){
        return super.vitesse()/2;
    }

    @Override
    public void telepathy() {
        System.out.println("Je communique par télépathie !");
    }
}