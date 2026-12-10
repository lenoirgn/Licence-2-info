public abstract class ActionAdapter implements Action{
    protected String label;

    public ActionAdapter(String label){
        this.label=label;
    }

    public abstract void act(){

    }
    public abstract boolean canAction(){

    }

    public String  getLabel(){
        this.label;
    }


}