public class Studios extends Appart{
    public static final float coef =0.9f;

    public Studios(float surface, Adresse adresse,int numeroEtage){
        super(surface,adresse,1,numeroEtage);
    }

    @Override
    public float surfaceImpo(){
        return super.surfaceImpo()*coef;
    } 


}