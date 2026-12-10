public class Move extends ActionAdapter{

    public Move(){
        super("Attack");
    }

    public void act(){
        System.out.println(" deplacer vers  ");
    }

    public  boolean canAction(Room room){
        return room.monsters().size()>0;  
    }
}