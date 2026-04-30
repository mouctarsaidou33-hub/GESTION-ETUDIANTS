class Filiere {
    private final String code;
    private String nom;
    private Departement departement;

    public Filiere(final String code, final String nom, final Departement departement) {
        this.code = code;
        this.nom = nom;
        this.departement = departement;
    }

    public String getNom() {
        return nom;
    }

    public String getCode() {
        return code;
    }

    public void afficher() {
        System.out.println(code + " - " + nom);
    }

    public void modifier(final String nom) {
        this.nom = nom;
    }
}