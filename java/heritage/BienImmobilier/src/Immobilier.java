public class Immobilier{
    private float surface;
    private Adresse adresse;

    public Immobilier(float surface, Adresse adresse){
        this.surface=surface;
        this.adresse=adresse;
    }
    public float surfaceImpo(){
        return  this.surface;
    }

}