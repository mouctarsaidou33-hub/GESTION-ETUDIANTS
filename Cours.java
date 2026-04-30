class Cours {
    private String nom;
    private int duree;
    private Filiere filiere;

    public Cours(String nom, int duree, Filiere filiere) {
        this.nom = nom;
        this.duree = duree;
        this.filiere = filiere;
    }


    public String getNom() {
        return nom;
    }

    public int getDuree() {
        return duree;
    }
    public Filiere getFiliere() {
        return filiere;
    }
    public void afficher() {
        System.out.println(nom + " - " + duree + "h (Filière: " + filiere + ")");
    }


}