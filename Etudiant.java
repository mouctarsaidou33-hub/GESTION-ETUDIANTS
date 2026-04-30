import java.util.*;

class Etudiant {

    private final String matricule;
    private  String nom;
    private  String prenom;
    private final Filiere filiere;
    private final ArrayList<Cours> cours = new ArrayList<>();

    public Etudiant(final String matricule,  String nom,  String prenom, final Filiere filiere) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.filiere = filiere;
    }

    public String getMatricule() {
        return matricule;
    }

    public void ajouterCours(final Cours c) {
        cours.add(c);
    }

    public void modifier(String nom, String prenom){
        this.nom = nom;
        this.prenom = prenom;
    }

    public void afficher(final ArrayList<Cours>tousLesCours) {
        System.out.println("Matricule: " + matricule);
        System.out.println("Nom: " + nom + "Prénom " + prenom);
        System.out.println("Filière: " + filiere.getNom());

        System.out.println("Cours de la filière:");
        for (final Cours c : tousLesCours) {
            if (c.getFiliere() != null &&  c.getFiliere().getCode().equals(filiere.getCode())) {
                System.out.println("- " + c.getNom() + " (" + c.getDuree() + "h)");
            }
           
        }
    }
}