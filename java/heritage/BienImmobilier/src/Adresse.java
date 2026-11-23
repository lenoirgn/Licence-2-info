public class Adresse {

    private String rue;
    private String ville;
    private String codePostal;

    public Adresse(String rue, String ville, String codePostal) {
        this.rue = rue;
        this.ville = ville;
        this.codePostal = codePostal;
    }

    public String getRue() {
        return this.rue;
    }

    public String getVille() {
        return this.ville;
    }

    public String getCodePostal() {
        return codePostal;
    }

    @Override
    public String toString() {
        return rue + ", " + codePostal + " " + ville;
    }
}