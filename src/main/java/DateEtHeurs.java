/**
 * Cette classe regroupe une <code>Note</code> complete avec sa duree, sa numero de note et sa numero d'octave.
 *
 * @auteurs : Nour Abdou, Fatima Zahra Kabbou.
 * @date : 13 octobre 2022.
 */

public class DateEtHeurs<T1,T2> {

    T1 date;
    T2 heure;

    /**
     * Construit une nouvelle <code>Note</code> a l'aide de trois valeurs.
     *
     * @param date est une duree de note.
     * @param heure est une lettre representant le numero de note.
     */
    public DateEtHeurs(T1 date, T2 heure ) {
        this.date = date;
        this.heure = heure;
    }


    /**
     * Consulte la duree.
     *
     * @return duree de la <code>Note</code>.
     */
    public T1 getDate() {
        return date;
    }


    /**
     * Modifie la valeur de la duree.
     *
     * @param date la nouvelle duree.
     */
    public void setDate(T1 date) {
        this.date = date;
    }


    /**
     * Consulte le numero de note.
     *
     * @return note de la <code>Note</code>.
     */
    public T2 getHeure() {
        return heure;
    }


    /**
     * Modifie la valeur du numero de note.
     *
     * @param heure le nouveau numero de note.
     */
    public void setHeure(T2 heure) {
        this.heure = heure;
    }



    /**
     * Represente une <code>Note</code> dans un format affichable.
     *
     * @return une representation d'une <code>Note</code>.
     */
    @Override
    public String toString() {
        return date + " " + heure ;
    }
}
