public class FiltrePrix implements Filtrable{

    private double prix;

    public FiltrePrix(double prix){
        this.prix=prix;
    }

    public boolean accepter(Voyage voyage){
        return this.prix>voyage.getprix();
    }

    

}