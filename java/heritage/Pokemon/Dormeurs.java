public class Dormeurs extends Terre implements Telepathe{

    private int repos;
    public Dormeurs(String nom, double poids, double taille, int nbPattes, int repos){
        super(nom, poids, taille, nbPattes);
        this.repos = repos;
    }
    @Override
    public double energy(){
        return (this.taille*this.taille)-(this.repos*2);
    }

    @Override
    public void telepathy() {
        System.out.println("Je communique par télépathie !");
    }
}