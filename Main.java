import java.util.*;

class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Etudiant> etudiants = new ArrayList<>();
    static ArrayList<Departement> departements = new ArrayList<>();
    static ArrayList<Filiere> filieres = new ArrayList<>();
    static ArrayList<Cours> cours = new ArrayList<>();

    public static void main(String[] args) {

        int choix;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Gérer Étudiants");
            System.out.println("2. Gérer Départements");
            System.out.println("3. Gérer Filières");
            System.out.println("4. Gérer Cours");
            System.out.println("0. Quitter");
            System.out.println("\n=====+++++++++++++++++=====");

            choix = sc.nextInt(); sc.nextLine();

            switch (choix) {
                case 1: menuEtudiant(); break;
                case 2: menuDepartement(); break;
                case 3: menuFiliere(); break;
                case 4: menuCours(); break;
            }

        } while (choix != 0);
    }

    // ================= ETUDIANT =================
    static void menuEtudiant() {
        int c;
        do {
            System.out.println("\n=====++++++++++++++++++++=====");
            System.out.println("\n--- Étudiants ---");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Afficher");
            System.out.println("5. Rechercher");
            System.out.println("0. Retour");
            System.out.println("\n=====+++++++++++++++++++=====");

            c = sc.nextInt(); sc.nextLine();

            switch (c) {

                case 1:
                    System.out.print("Matricule: ");
                    String m = sc.nextLine();

                    System.out.print("Nom: ");
                    String n = sc.nextLine();

                    System.out.print("Prénom: ");
                    String p = sc.nextLine();

                    if (filieres.isEmpty()) {
                        System.out.println("Aucune filière !");
                        return;
                    }

                    System.out.println("Choisir filière:");
                    for (Filiere f : filieres) f.afficher();

                    String codeF = sc.nextLine();

                    Filiere fil = filieres.stream()
                            .filter(f -> f.getCode().equals(codeF))
                            .findFirst().orElse(null);

                    etudiants.add(new Etudiant(m, n, p, fil));
                    break;

                case 2:
                    System.out.print("Matricule: ");
                    String mat = sc.nextLine();

                    for (Etudiant e : etudiants) {
                        if (e.getMatricule().equals(mat)) {
                            System.out.print("Nouveau nom: ");
                            String nn = sc.nextLine();

                            System.out.print("Nouveau prénom: ");
                            String np = sc.nextLine();

                            e.modifier(nn, np);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Matricule: ");
                    String sup = sc.nextLine();
                    etudiants.removeIf(e -> e.getMatricule().equals(sup));
                    break;

                case 4:
                    for (Etudiant e : etudiants) {
                        System.out.println("-----");
                        e.afficher(cours);
                    }
                    break;

                case 5:
                    System.out.print("Matricule: ");
                    String rech = sc.nextLine();

                    for (Etudiant e : etudiants) {
                        if (e.getMatricule().equals(rech)) {
                            e.afficher(cours);
                        }
                    }
                    break;
            }

        } while (c != 0);
    }

    // ================= DEPARTEMENT =================
    static void menuDepartement() {
        int c;
        do {
            System.out.println("\n=====++++++++++++++++=====");
            System.out.println("\n--- Départements ---");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Afficher");
            System.out.println("0. Retour");
            System.out.println("\n=====+++++++++++++++++=====");

            c = sc.nextInt(); sc.nextLine();

            switch (c) {
                case 1:
                    System.out.print("Code: ");
                    String code = sc.nextLine();
                    System.out.print("Nom: ");
                    String nom = sc.nextLine();
                    departements.add(new Departement(code, nom));
                    break;

                case 2:
                    System.out.print("Code: ");
                    String cde = sc.nextLine();
                    for (Departement d : departements) {
                        if (d.getCode().equals(cde)) {
                            System.out.print("Nouveau nom: ");
                            d.modifier(sc.nextLine());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Code: ");
                    String sup = sc.nextLine();
                    departements.removeIf(d -> d.getCode().equals(sup));
                    break;

                case 4:
                    for (Departement d : departements) d.afficher();
                    break;
            }

        } while (c != 0);
    }

    // ================= FILIERE =================
    static void menuFiliere() {
        int c;
        do {
            System.out.println("\n=====+++++++++++++++=====");
            System.out.println("\n--- Filières ---");
            System.out.println("1. Ajouter");
            System.out.println("2. Modifier");
            System.out.println("3. Supprimer");
            System.out.println("4. Afficher");
            System.out.println("0. Retour");
            System.out.println("\n=====+++++++++++++++=====");

            c = sc.nextInt(); sc.nextLine();

            switch (c) {
                case 1:
                    if (departements.isEmpty()) {
                        System.out.println("Ajoute un département d'abord !");
                        return;
                    }

                    System.out.print("Code: ");
                    String code = sc.nextLine();

                    System.out.print("Nom: ");
                    String nom = sc.nextLine();

                    System.out.println("Choisir département:");
                    for (Departement d : departements) d.afficher();

                    String cdep = sc.nextLine();

                    Departement dep = departements.stream()
                            .filter(d -> d.getCode().equals(cdep))
                            .findFirst().orElse(null);

                    filieres.add(new Filiere(code, nom, dep));
                    break;

                case 2:
                    System.out.print("Code: ");
                    String cde = sc.nextLine();
                    for (Filiere f : filieres) {
                        if (f.getCode().equals(cde)) {
                            System.out.print("Nouveau nom: ");
                            f.modifier(sc.nextLine());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Code: ");
                    String sup = sc.nextLine();
                    filieres.removeIf(d -> d.getCode().equals(sup));
                    break;    

                case 4:
                    for (Filiere f : filieres) f.afficher();
                    break;
            }

        } while (c != 0);
    }

    // ================= COURS =================
    static void menuCours() {
        int c;
        do {
            System.out.println("\n=====+++++++++++++++=====");
            System.out.println("\n--- Cours ---");
            System.out.println("1. Ajouter");
            System.out.println("2. Afficher");
            System.out.println("3. Afficher par filière");
            System.out.println("0. Retour");
            System.out.println("\n=====+++++++++++++++=====");

            c = sc.nextInt(); sc.nextLine();

            switch (c) {
                case 1:
                if (departements.isEmpty() || filieres.isEmpty()) {
                    System.out.println("Ajoute d'abord département et filière !");
                    break;
                }
    
                    System.out.println("Choisir une filière:");
                        for (Filiere f : filieres) f.afficher();
            
                            String codeF = sc.nextLine();
            
                            Filiere fil = filieres.stream()
                                    .filter(f -> f.getCode().equals(codeF))
                                    .findFirst().orElse(null);

                                    if (fil == null) {
                                        System.out.println("Filière non trouvée !");
                                        break;
                                    }

                                    System.out.print("Nom du cours: ");
                    String nom = sc.nextLine();
                    System.out.print("Durée: ");
                    int d = sc.nextInt(); sc.nextLine();

                    cours.add(new Cours(nom, d, fil));
                    System.out.print("Cours ajouté !");
                    break;

                case 2:
                    for (Cours co : cours) {
                        System.out.println(co.getNom() + " - " + co.getDuree() + "h");
                    }
                    break;
                case 3:
                    afficherCoursParFiliere();
                    break;    
            }

        } while (c != 0);
    }

    
    // =================AFFICHER COURS PAR FILIERE=================

        static void afficherCoursParFiliere(){

            if (filieres.isEmpty()) {
                System.out.println("Aucune filière !");
                    return;
            }

            for(Filiere f : filieres){

                System.out.println("\nFilière: " + f.getNom());

                System.out.println("\n-----------------------");

                    boolean trouve = false;

                    for (Cours c : cours) {
                        if(c.getFiliere() == f) 
                            System.out.println("- " + c.getNom() + " (" + c.getDuree() + "h");

                               trouve = true;

                    
            }
            if (trouve != true) {
                    System.out.println("Aucun cours.");
                }
            }
        }
}