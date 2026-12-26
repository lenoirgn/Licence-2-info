public class Avion extends Voyage{

    private String compagnie;
    private boolean wifi;

    public Avion(int id,String destination,String depart,double prix,int dispo,String compagnie,boolean wifi){
        super( id, destination, depart, prix, dispo);
        this.compagnie=compagnie;
        this.wifi=wifi;
    }

    public String toString(){
        return super.toString()+" "+this.compagnie;
    }

    public  double calculerPrixFinal(){
       
        if (!this.wifi){
            return this.prix-this.prix*0.05;
        }
        return this.prix;
    }
}