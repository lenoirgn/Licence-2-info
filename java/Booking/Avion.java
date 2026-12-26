public class Avion extends Voyage{

    private String compagnie;
    private boolean classeAffaire;

    public Avion(int id,String destination,String depart,double prix,int dispo,String compagnie,boolean classeAffaire){
        super( id, destination, depart, prix, dispo);
        this.compagnie=compagnie;
        this.classeAffaire=classeAffaire;
    }

    public String toString(){
        return super.toString()+" "+this.compagnie;
    }

    public  double calculerPrixFinal(){
       
        if (this.classeAffaire){
            return this.prix-this.prix*0.3;
        }
        return this.prix;
    }
}