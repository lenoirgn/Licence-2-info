public class BienImmoMain {
    public static void main(String[] args) {

        // Création d'une adresse
        Adresse adresse = new Adresse("moi", "adresse", "code");

        // Test de BatPro
        BatPro bat = new BatPro(200.0f, adresse);

        System.out.println("=== BATIMENT PROFESSIONNEL ===");
        System.out.println("Surface imposable : " + bat.surfaceImpo());

        // Test de Commerce
        Commerce commerce = new Commerce(200.0f, adresse, 50.0f);

        System.out.println("\n=== COMMERCE ===");
        System.out.println("Surface imposable : " + commerce.surfaceImpo());

        // Test de Ecole
        Ecole ecole = new Ecole(500.0f, adresse, 15, NiveauScolaire.college);

        System.out.println("\n=== ECOLE ===");
        System.out.println("Surface imposable : " + ecole.surfaceImpo());
    }
}