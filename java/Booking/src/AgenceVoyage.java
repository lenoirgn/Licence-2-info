import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AgenceVoyage{
    private List<Voyage> voyages;
    private Map<Integer, Client> clients;
    private Map<Integer, Reservation> reservations;

    public AgenceVoyage(){
        this.voyages= new ArrayList<>();
        this.clients=new HashMap<>();
        this.reservations=new HashMap<>();
    }
    
    public void addVoyage(Voyage v){
        if(! this.voyages.contains(v)){
            this.voyages.add(v);
        }
        
    }

    public void removeVoyage(int id){
        for (Voyage v: this.voyages){
            if(v.getId()==id){
                this.voyages.remove(id);
            }
        }
    }

    public void addClient(Client c){
        if (!this.clients.containsKey(c.getId())){
            this.clients.put(c.getId(), c);
        }
    }

    public Voyage rechercherVoyage(int id)throws NotVoyageException{
        for(Voyage v: this.voyages){
            if(v.getId()==id){
                return v;
            }
        }
        throw new NotVoyageException("Pas voyage a cet Id");
    }

    public List<Voyage> rechercherVoyages(Filtrable f){
        List<Voyage> liste=new ArrayList<>();
        for(Voyage v:this.voyages){
            if(f.accepter(v)){
                liste.add(v);
            }
        }
        return liste;
    }

    public List<Voyage> VoyagesDisponibles(){
        List<Voyage> liste=new ArrayList<>();
        for(Voyage v:this.voyages){
            if(v.estDisponible()){
                liste.add(v);
            }
        }
        return liste;


    }



}