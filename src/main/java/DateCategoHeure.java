/**
 * Cette classe de type générique qui sera utilisé pour stocker les catégories avec leurs heures et dates corespondante.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 20 decembre 2022
 */

public class DateCategoHeure < T1,T2,T3>{
    private T1 date;
    private T2 categorie;
    private T3 heure;

    /**
     * Construit une nouvelle <code>Note</code> a l'aide de trois valeurs.
     *
     * @param date est une duree de note.
     * @param heure est une lettre representant le numero de note.
     */
    public DateCategoHeure(T1 date,T2 categorie ,T3 heure ) {
        this.date = date;
        this.heure = heure;
        this.categorie  = categorie;
    }


    public T1 getDate() {
        return date;
    }

    public void setDate(T1 date) {
        this.date = date;
    }

    public T2 getCategorie() {
        return categorie;
    }

    public void setCategorie(T2 categorie) {
        this.categorie = categorie;
    }

    public T3 getHeure() {
        return heure;
    }

    public void setHeure(T3 heure) {
        this.heure = heure;
    }

    @Override
    public String toString() {
        return "DateCategoHeure{" +
                "date=" + date +
                ", categorie=" + categorie +
                ", heure=" + heure +
                '}';
    }
}
