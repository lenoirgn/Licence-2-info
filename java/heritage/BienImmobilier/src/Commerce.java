public class Commerce extends BatPro {
    private float surfaceEntrepo;

    public Commerce(float surface, Adresse adresse,float surfaceEntrepo){
        super(surface, adresse);
        this.surfaceEntrepo=surfaceEntrepo;

    }
    
    @Override
    public float surfaceImpo(){
        return super.surfaceImpo()-this.surfaceEntrepo;
    }


}