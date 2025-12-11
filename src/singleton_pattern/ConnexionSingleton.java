package singleton_pattern;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionSingleton {

    // 1. VARIABLE STATIQUE PRIVÉE : Elle contiendra l'unique instance de la classe.
    private static ConnexionSingleton instance;

    // Variable pour gérer la connexion SQL réelle
    private Connection connection;

    // Informations de connexion XAMPP par défaut
    private String url = "jdbc:mysql://localhost:3306/db_singleton";
    private String user = "root";
    private String pwd = ""; // Par défaut sur XAMPP, il n'y a pas de mot de passe

    // 2. CONSTRUCTEUR PRIVÉ : Empêche quiconque de faire "new ConnexionSingleton()"
    private ConnexionSingleton() {
        try {
            // Chargement du pilote (optionnel sur les versions récentes de Java mais conseillé)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Création de la connexion réelle
            this.connection = DriverManager.getConnection(url, user, pwd);
            System.out.println(">>> Connexion à la base de données RÉUSSIE !");

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(">>> Erreur de connexion : " + e.getMessage());
            // Pour le TP, si pas de driver, on ne plante pas tout, on affiche juste l'erreur
        }
    }

    // 3. MÉTHODE PUBLIQUE STATIQUE : Le point d'accès global
    public static ConnexionSingleton getInstance() {
        // Si l'instance n'existe pas encore, on la crée
        if (instance == null) {
            synchronized (ConnexionSingleton.class) { // Sécurité pour les threads (Bonus prof)
                if (instance == null) {
                    System.out.println("--> Création de la PREMIÈRE et UNIQUE instance du Singleton.");
                    instance = new ConnexionSingleton();
                }
            }
        } else {
            System.out.println("--> Retour de l'instance existante.");
        }
        // Si elle existe déjà, on retourne celle qui est là
        return instance;
    }

    // Méthode utilitaire pour récupérer l'objet Connection SQL si besoin ailleurs
    public Connection getConnection() {
        return connection;
    }
}