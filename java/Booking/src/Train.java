public class Train extends Voyage{

    private String numeroTrain;
    private boolean premiereClasse;

    public Train(int id,String destination,String depart,double prix,int dispo,String num,boolean premiereclasse){
        super( id, destination, depart, prix, dispo);
        this.numeroTrain=num;
        this.premiereClasse=premiereclasse;
    }

    public String toString(){
        return super.toString()+" "+this.numeroTrain;
    }

    public  double calculerPrixFinal(){
       
        if (this.premiereClasse){
            return this.prix-this.prix*0.1;
        }
        return this.prix;
    }
}