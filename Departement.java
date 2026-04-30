class Departement {
    private String code;
    private String nom;

    public Departement(String code, String nom) {
        this.code = code;
        this.nom = nom;
    }

    public String getCode() { return code; }

    public void afficher() {
        System.out.println(code + " - " + nom);
    }

    public void modifier(String nom) {
        this.nom = nom;
    }
}