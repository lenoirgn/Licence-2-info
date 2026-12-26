public class FiltrePlaces{

    private int nbPlaces;

    public FiltrePlaces(int place){
        this.nbPlaces=place;
    }

    public boolean accepter(Voyage voyage){
        return this.nbPlaces<=voyage.getDispo();
    }
}