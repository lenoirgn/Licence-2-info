public class Attack extends ActionAdapter{

    public Attack(){
        super("Attack");
    }

    public void act(){
        System.out.println(" attack Monster ");
    }

    public  boolean canAction(Room room){
        return room.monsters().size()>0;  
    }
}