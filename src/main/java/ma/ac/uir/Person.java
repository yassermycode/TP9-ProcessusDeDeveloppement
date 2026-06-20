package ma.ac.uir;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Représente une personne physique avec un nom, un prénom et une date de naissance.
 * Cette classe permet de gérer l'affichage formaté et le calcul de l'âge.
 * * @author Nour
 * @version 0.9
 */
public class Person {
    /** Le prénom de la personne */
    private final String givenName;
    /** Le nom de famille de la personne */
    private final String surname;
    /** La date de naissance de la personne (peut être nulle) */
    private final LocalDate dateOfBirth;

    /**
     * Constructeur complet pour créer une personne avec sa date de naissance.
     * * @param givenName   Le prénom de la personne.
     * @param surname     Le nom de famille de la personne.
     * @param dateOfBirth La date de naissance de la personne.
     */
    public Person(String givenName, String surname, LocalDate dateOfBirth) {
        this.givenName = givenName;
        this.surname = surname;
        this.dateOfBirth = dateOfBirth;
    }
    /**
     * Constructeur secondaire pour créer une personne sans date de naissance.
     * La date de naissance sera initialisée à null.
     * * @param givenName Le prénom de la personne.
     * @param surname   Le nom de famille de la personne.
     */
    public Person(String givenName, String surname) {
        this(givenName, surname, null);
    }
    /**
     * Retourne le nom complet formaté de la personne.
     * Exemple de format : "Nom, Prénom"
     * * @return Une chaîne de caractères représentant le nom formaté.
     */
    public String getDisplayName() {
        return surname + ", " + givenName;
    }
    /**
     * Calcule et retourne l'âge de la personne en années à partir de sa date de naissance.
     * Si la date de naissance est nulle, retourne 0.
     * * @return L'âge de la personne en nombre d'années.
     */
    public long getAge() {
        if (dateOfBirth == null) return 0;
        return ChronoUnit.YEARS.between(dateOfBirth, LocalDate.now());
    }
}
