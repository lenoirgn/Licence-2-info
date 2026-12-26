public class FiltreDestination implements Filtrable{

    private String destination;

    public FiltreDestination(String destination){
        this.destination=destination;
    }

    public boolean accepter(Voyage voyage){
        return this.destination.equals(voyage.getDesti());
    }

    

}