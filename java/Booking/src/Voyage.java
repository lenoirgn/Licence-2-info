public abstract class Voyage implements Reservable{
    protected int id;
    protected String destination;
    protected String depart;
    protected double prix;
    protected int placeDispo;

    public Voyage(int id,String destination,String depart,double prix,int dispo){
        this.id=id;
        this.destination=destination;
        this.depart=depart;
        this.prix=prix;
        this.placeDispo=dispo;
    }
    public String getDesti(){
        return this.destination;
    }
    public String getDepart(){
        return this.depart;
    }
    public int getId(){
        return this.id;
    }
    public int getDispo(){
        return this.placeDispo;
    }
    public double getprix(){
        return this.prix;
    }
    public String toString(){
        return this.depart+"-"+this.destination;
    }
    public boolean equals(Object o){
        if (!(o instanceof Voyage)){
            return false;
        }
        Voyage other=(Voyage)o;
        return this.id==other.id;
    }
    public void reserverPlace(){
        this.placeDispo--;
    }
    public void libererPlace(){
        this.placeDispo++;
    }

    
    public abstract  double calculerPrixFinal();


    public boolean estDisponible(){
        return this.placeDispo==0;
    }

    public void reserver() throws NotPlacesException{
        if(this.estDisponible()){
            throw new NotPlacesException("Pas Places");
        }
        this.reserverPlace();
    }
}