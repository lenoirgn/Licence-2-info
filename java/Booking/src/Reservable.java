public interface Reservable {
    boolean estDisponible();
    void reserver() throws Exception;
}