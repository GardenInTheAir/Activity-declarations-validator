/**
 *
 *
 *
 *
 */
public class DateCategoHeure< T1,T2,T3>{

      private T1 date;
      private T2 categorie;
      private T3 heure;

    /**
     * Construit une nouvelle <code>Note</code> a l'aide de trois valeurs.
     *
     * @param date est une duree de note.
     * @param heure est une lettre representant le numero de note.
     */
    public DateCategoHeure(T1 date, T2 categorie , T3 heure ) {
        this.date = date;
        this.heure = heure;
        this.categorie  = categorie;
    }

    /**
     *
     * @return
     */
    public T1 getDate() {
        return date;
    }

    /**
     *
     * @param date
     */
    public void setDate(T1 date) {
        this.date = date;
    }

    /**
     *
     * @return
     */
    public T2 getCategorie() {
        return categorie;
    }

    /**
     *
     * @return
     */
    public T3 getHeure() {
        return heure;
    }

    @Override
    /**
     *
     */
    public String toString() {
        return "{" +
                "date= " + date +
                ", categorie= " + categorie +
                ", heure= " + heure +
                '}';
    }
}
