/**
 * Cette classe fait la manipulation d'un fichier JSON si l'ordre à traiter est podiatres en suivant les exigences
 * du projet Sprint 3 et quelques exigences du sprint 1 et sprint 2 du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 20 décembre 2022
 */


import net.sf.json.JSONObject;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Podiatre {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat( "yyyy-MM-dd" );
    public  final Date DATE_AVANT_POD = dateFormat.parse( "2019-05-31" );
    public  final Date DATE_APRES_POD = dateFormat.parse( "2022-06-02" );
    private static final int HEURE_CYCLE_MIN = 60 ;
    public static final String CYCLE = "2019-2022";
    public static ArrayList<Object> msgErreursPod = new ArrayList<>();

    public Podiatre() throws ParseException {
    }

    /**
     * valide le numero de permis
     * @return true si le numero de permis  est valide, false sion
     */
    public static boolean validernumPermis() {
        return AnalyseurJson.validerNumero_De_Permis("[0-9]{5}");
    }

    /**
     * verifi si le nombre minimum pour valider le cycle a été atteint
     * @return true si le nombre minimal a été atteind false sinon
     */
    public static boolean verifierMinHeuresCyclePod()  {
        return AnalyseurJson.validerHeureMinAtteinte(Geologues.calculerTotalHeuresCycle(), HEURE_CYCLE_MIN);
    }

    /**
     * verifie si le cycle est valide (exigences respectés, cycle valide, nbr d'heur minimal est atteinte)
     * @return true si le cycle est valide false sinon
     * @throws ParseException léve si le parsing échoue
     */
    public boolean statusCompletPod() throws ParseException {
        return validerExigencespPod() && verifierMinHeuresCyclePod()
                && Geologues.verifierMinHeuresCours() && Geologues.verifierMinHeuresCategories17h()
                && Geologues.verifierMinHrsGroupeDeDiscussion() && Geologues.verifierMinHrsProjetDeRech();
    }

    /**
     * verifie si les exigences de format sont valide
     * @return true si les exigences sont valide, false sinon
     * @throws ParseException léve si le parsing échoue
     */
    public boolean validerExigencespPod() throws ParseException {
        return (!AnalyseurJson.validerChampGeneralExiste("heures_transferees_du_cycle_precedent"))
                && AnalyseurJson.validerFormatEtExigence() && validernumPermis()
                && AnalyseurJson.validerCycle(CYCLE)
                && AnalyseurJson.validerTouteDate (DATE_AVANT_POD, DATE_APRES_POD);
    }

    //----------------------------------------methodes d'affichage--------------------------------------------//

    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs
     * si le nombre d'heures de l'activite cours est inférieur au nombre minimal.
     */
    public void msgErreurCategoCours() {
        if (!Geologues.verifierMinHeuresCours()) {
            msgErreursPod.add ("Le nombre d'heures déclarées dans la categorie cours est de " +
                    AnalyseurJson.calculerNbrHrsCours() +
                    ". Il faut avoir au moins 22 heures dans cette catégorie.");
        }
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs
     * si le nombre d'heures de l'activite projet de recherche est inférieur au nombre minimal.
     */
    public void msgErreurCategoProjetDeRech () {
        if (!Geologues.verifierMinHrsProjetDeRech())
            msgErreursPod.add("Le nombre d'heures déclarées dans la categorie projet de recherche est de " +
                    AnalyseurJson.calculerNbrHrsProjetDeRecherche() +
                    ". Il faut avoir au moins 3 heures dans cette categorie.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures de l'activite groupe de
     * discussion est inférieur au nombre minimal.
     */
    public void msgErreurCategoGroupeDeDiscussion() {
        if (!Geologues.verifierMinHrsGroupeDeDiscussion())
            msgErreursPod.add("Le nombre d'heures déclarées dans la categorie groupe de discussion est de " +
                    AnalyseurJson.calculerNbrHrsGroupeDeDiscussion()+
                    ". Il faut avoir au moins une heure dans cette categorie.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures des activites
     *  dans la liste CATEGORIES_17H_MIN est inférieur au nombre minimal.
     */
    public void msgErreurMinHeuresCategories17h () {
        if (!Geologues.verifierMinHeuresCategories17h())
            msgErreursPod.add("Le nombre d'heures déclarees dans les categories " + Geologues.CATEGORIES_17H_MIN + " ont un total de "
                    + Geologues.calculerNbrHrsMin17() + " heures. Il faut avoir au moins 17 heures Dans toutes ces categories.");
    }

    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures dans le cycle en question
     * n'est pas atteint.
     */
    public void msgErreurMinHeuresCyclePod() {
        if (!verifierMinHeuresCyclePod())
            msgErreursPod.add("Le minimum de 60 heures par cycle n'est pas atteint. " + AnalyseurJson.heuresManquantes
                    (CYCLE, HEURE_CYCLE_MIN,Geologues.calculerTotalHeuresCycle())
                    + " heures vous restent pour que votre cycle soit complet et valide.");
    }

    /**
     * Cette methode execute l'ajout des messages d'erreur a la liste msgErreurs si l'atteinte du minimum d'heures pour les
     * categories en question n'est pas verifie ainsi que les activites qui ont dépasser plus que 10h par jours
     */
    public void msgErreurVerifications() {
        if (!AnalyseurJson.stockerToutDateSommeSupA10().isEmpty())   AnalyseurJson.msgErreurMax10hParJour(msgErreursPod);
        if (!Geologues.verifierMinHeuresCours())              msgErreurCategoCours();
        if ( !Geologues.verifierMinHrsGroupeDeDiscussion())   msgErreurCategoGroupeDeDiscussion();
        if ( !Geologues.verifierMinHrsProjetDeRech())         msgErreurCategoProjetDeRech();
        if (!Geologues.verifierMinHeuresCategories17h())      msgErreurMinHeuresCategories17h();
        if (!verifierMinHeuresCyclePod())              msgErreurMinHeuresCyclePod();
    }
    /**
     * Cette methode regroupe tous les messages d'erreurs.
     * @return msgErreurs une liste contenant tous les messages d'erreurs.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public ArrayList<Object> msgErreurGlobalPod() throws ParseException {
        if (!validerExigencespPod()) {
            msgErreursPod.add("Le format du fichier et/ou les exigences des champs ne sont pas respectés !");
        } else if (validerExigencespPod()){
                msgErreurVerifications();
        }
        return msgErreursPod;
    }

    // --------------------------- Sauvegarde ------------------------------- //
    /**
     * Cette methode cree un objet JSON, qui sera necessaire a la creation du fichier de sortie JSON, contenant le
     * status du cycle et les erreurs possiblement trouvés.
     * @return fichierSortie un JSONObject contenant le status et les erreurs en lien avec le cycle evalue.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public JSONObject creerFichierDeSortiePod () throws ParseException {
        ArrayList<Object> obj = msgErreurGlobalPod();
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", statusCompletPod());
        fichierSortie.put("erreurs", obj);

        return fichierSortie;
    }



}
