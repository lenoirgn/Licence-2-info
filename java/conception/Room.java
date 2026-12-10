public class Room{
    private List<Monster> monsters;
    private List<Thing> things;
    private Map<Direction, Room> exits;
    public Room(){
        monsters = new ArrayList<>();
        things = new ArrayList<>();
        exits = new HashMap<>();
    }

    public List<Monster> monsters(){
        return this.monsters();

    }

    public List<Thing> things(){
        return  this.things;
    }

    public void addThing(Thing t){
        this.things.add(t);
    }

    public void addMonster(Monster m){
        this.monsters.add(m);
    }

    public void addExit(Direction d,Room r){
        this.exits.put(d,r);
    }
    

}