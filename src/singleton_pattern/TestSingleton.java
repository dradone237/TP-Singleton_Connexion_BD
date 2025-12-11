package singleton_pattern;

public class TestSingleton {
    public static void main(String[] args) {
        System.out.println("--- DÉBUT DU TEST SINGLETON ---");

        // Essai 1 : Premier appel
        System.out.println("Appel 1 pour obtenir la connexion...");
        ConnexionSingleton s1 = ConnexionSingleton.getInstance();

        // Essai 2 : Deuxième appel
        System.out.println("Appel 2 pour obtenir la connexion...");
        ConnexionSingleton s2 = ConnexionSingleton.getInstance();

        // VERIFICATION : Est-ce que s1 et s2 sont le MÊME objet ?
        System.out.println("\n--- RÉSULTATS ---");
        if (s1 == s2) {
            System.out.println("SUCCÈS : s1 et s2 sont la même instance !");
            System.out.println("Le Singleton fonctionne : la BDD n'a été connectée qu'une seule fois.");
        } else {
            System.out.println("ÉCHEC : Ce sont deux objets différents.");
        }

        System.out.println("Objet 1 : " + s1);
        System.out.println("Objet 2 : " + s2);
    }
}