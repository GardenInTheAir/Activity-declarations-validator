/**
 * Cette classe fait la manipulation d'un fichier JSON si l'ordre à traiter est geologue en suivant les exigences
 * du projet Sprint 2 et quelque exigences du sprint 1 du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 13 novembre 2022
 */

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class Geologues {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat( "yyyy-MM-dd" );
    public  final Date DATE_AVANT_GEO = dateFormat.parse( "2019-05-31" );
    public  final Date DATE_APRES_GEO = dateFormat.parse( "2022-06-02" );

    public static final String CYCLE = "2019-2022";
    public static final int HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE = 10 ;
    public static final int HEURE_PROJET_DE_RECHERCHE_MIN = 3 ;
    public static final int HEURE_GROUPE_DE_DISCUSSION_MIN = 1 ;
    public static final int HEURE_CATEGORIES_17H_MIN = 17 ;
    public static final int HEURE_COURS_MIN = 22 ;
    public static final int HEURE_CYCLE_MIN = 55 ;
    public static ArrayList<Object> msgErreurs = new ArrayList<>();
    public static final ArrayList<String> CATEGORIES_17H_MIN = new ArrayList<> (List.of( "atelier",
            "séminaire", "colloque", "conférence", "lecture dirigée" ));



    //----------------------------------constructeur----------------------------------------------------//
    public Geologues() throws ParseException {
    }
    //--------------------------------------Les méthodes de calcule-------------------------------------//


    /**
     * cette méthode calcule le nombre d'heure des activités montionnée dans la liste
     * CATEGORIES_17H_MIN sans avoir dépassé 10 h par jour
     * @return nbrHeure la totalités des heures faite dans CATEGORIES_17H_MIN.
     */
    public static int calculerHeuresListeMin17(){
        int nbrHeure = 0;
        ArrayList<DateCategoHeure> liste = AnalyseurJson.categoPrise();
        for (DateCategoHeure element : liste) {
            if ( AnalyseurJson.verifierCategoriesExiste(CATEGORIES_17H_MIN,(String) element.getCategorie())
                    && (int)element.getHeure() != 0){
                nbrHeure += AnalyseurJson.validerHeureMax((int)element.getHeure(), HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE);
            }
        }
        return nbrHeure;
    }

    /**
     * cette méthode calcule le nombre d'heure totale dans un cycle
     * @return la somme de toutes les heures des activites du cycle
     */
    public static int calculerTotalHeuresCycle(){
        return AnalyseurJson.calculerNbrHrsCours() + calculerHeuresListeMin17()
                + AnalyseurJson.calculerNbrHrsProjetDeRecherche () +
                AnalyseurJson.calculerNbrHrsGroupeDeDiscussion () + AnalyseurJson.calculerNbrHrsPresentation()
                + AnalyseurJson.calculerNbrHrsRedactionProfessionnelle();
    }

    //----------------------------methodes de validation ---------------------------------------------//

    /**
     * verifi si le nombre minimum de l'activité cours a été atteint
     * @return true si le nombre minimal a été atteind false sinon
     */
    public static boolean verifierMinHeuresCours() {
        return AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsCours(),HEURE_COURS_MIN);
    }
    /**
     * verifi si le nombre minimum de l'activité projet de recherche a été atteint
     * @return true si le nombre minimal a été atteind false sinon
     */
    public static boolean verifierMinHrsProjetDeRech() {
        return AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsProjetDeRecherche (),HEURE_PROJET_DE_RECHERCHE_MIN);
    }
    /**
     * verifi si le nombre minimum de l'activité groupe de discussion a été atteint
     * @return true si le nombre minimal a été atteind false sinon
     */
    public static boolean verifierMinHrsGroupeDeDiscussion() {
        return AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsGroupeDeDiscussion (),HEURE_GROUPE_DE_DISCUSSION_MIN);
    }
    /**
     * verifi si le nombre minimum des activités dans la liste CATEGORIES_17H_MIN a été atteint
     * @return true si le nombre minimal a été atteind false sinon
     */
    public static boolean verifierMinHeuresCategories17h()  {
        return AnalyseurJson.validerHeureMinAtteinte( calculerHeuresListeMin17(), HEURE_CATEGORIES_17H_MIN);
    }
    /**
     * verifi si le nombre minimum pour valider le cycle a été atteint
     * @return true si le nombre minimal a été atteind false sinon
     */
    public  boolean verifierMinHeuresCycle() {
        return AnalyseurJson.validerHeureMinAtteinte(calculerTotalHeuresCycle(), HEURE_CYCLE_MIN);
    }
    /**
     * verifie si le cycle est valide (exigences respectés, cycle valide, nbr d'heur minimal est atteinte)
     * @return true si le cycle est valide false sinon
     */
    public  boolean statusCompletGeo ()  {
        return AnalyseurJson.validerFormatEtExigencePsychoGeo()
                && AnalyseurJson.validerCycle(CYCLE) && verifierMinHeuresCycle()
                && verifierMinHeuresCours() && verifierMinHeuresCategories17h() && verifierMinHrsGroupeDeDiscussion()
                && verifierMinHrsProjetDeRech();
    }

    //----------------------------------------methodes d'affichage--------------------------------------------//

    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs
     * si le nombre d'heures de l'activite cours est inférieur au nombre minimal.
     */
    public void msgErreurCategoCours() {
        if (!AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsCours(), HEURE_COURS_MIN)) {
            msgErreurs.add ("Le nombre d'heures déclarées dans la categorie cours est de " +
                    AnalyseurJson.calculerNbrHrsCours() +
                    ". Il faut avoir au moins 22 heures dans cette catégorie.");
        }
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures de l'activite projet de recherche
     * est inférieur au nombre minimal.
     */
    public void msgErreurCategoProjetDeRech () {
        if ( !AnalyseurJson.validerHeureMinAtteinte (AnalyseurJson.calculerNbrHrsProjetDeRecherche (), HEURE_PROJET_DE_RECHERCHE_MIN) )
            msgErreurs.add("Le nombre d'heures déclarées dans la categorie projet de recherche est de " +
                    AnalyseurJson.calculerNbrHrsProjetDeRecherche () +
                    ". Il faut avoir au moins 3 heures dans cette categorie.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures de l'activite groupe de
     * discussionest inférieur au nombre minimal.
     */
    public void msgErreurCategoGroupeDeDiscussion() {
        if ( !AnalyseurJson.validerHeureMinAtteinte (AnalyseurJson.calculerNbrHrsGroupeDeDiscussion (), HEURE_GROUPE_DE_DISCUSSION_MIN))
            msgErreurs.add("Le nombre d'heures déclarées dans la categorie groupe de discussion est de " +
                    AnalyseurJson.calculerNbrHrsGroupeDeDiscussion () +
                    ". Il faut avoir au moins une heure dans cette categorie.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures des activites
     *  dasn la liste CATEGORIES_17H_MIN est inférieur au nombre minimal.
     */
    public void msgErreurMinHeuresCategories17h () {
        if (!verifierMinHeuresCategories17h())
            msgErreurs.add("Le nombre d'heures déclarees dans les categories " + CATEGORIES_17H_MIN + " ont un total de "
                    + calculerHeuresListeMin17() + " heures. Il faut avoir au moins 17 heures Dans toutes ces categories.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures dans le cycle en question
     * n'est pas atteint.
     */
    public void msgErreurMinHeuresCycle() {
        if (!verifierMinHeuresCycle())
            msgErreurs.add("Le minimum de 55 heures par cycle n'est pas atteint. " + AnalyseurJson.heuresManquantes
                    (CYCLE, HEURE_CYCLE_MIN,calculerTotalHeuresCycle()) + " heures vous restent pour que votre cycle soit complet et valide.");
    }
    /**
     * Cette methode execute l'ajout des messages d'erreur a la liste msgErreurs si l'atteinte du minimum d'heures pour les
     * categories en question n'est pas verifie ainsi que les activites qui ont dépasser plus que 10h par jours
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methode parmi celles appellees.
     */
    public void msgErreurVerifications() throws ParseException {
        if (AnalyseurJson.verifierHeuresSupA10())   AnalyseurJson.msgErreurMax10hParJour(msgErreurs,DATE_AVANT_GEO,DATE_APRES_GEO);
        if (!verifierMinHeuresCours())              msgErreurCategoCours();
        if ( !verifierMinHrsGroupeDeDiscussion())   msgErreurCategoGroupeDeDiscussion();
        if ( !verifierMinHrsProjetDeRech())         msgErreurCategoProjetDeRech();
        if (!verifierMinHeuresCategories17h())      msgErreurMinHeuresCategories17h();
        if (!verifierMinHeuresCycle())              msgErreurMinHeuresCycle();
    }
    /**
     * Cette methode execute l'ajout des messages d'erreur a la liste msgErreurs si les conditions de date et des
     * activites ne sont pas satisfaites.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public void msgErreurDateEtActivitesNonReconnues () throws ParseException {
        if (!AnalyseurJson.extraireDate(DATE_AVANT_GEO, DATE_APRES_GEO).isEmpty())
            msgErreurs.addAll(AnalyseurJson.extraireDate(DATE_AVANT_GEO, DATE_APRES_GEO));
        if (!AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES).isEmpty())
            msgErreurs.addAll(AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES));
    }
    /**
     * Cette methode regroupe tous les messages d'erreurs.
     * @return msgErreurs une liste contenant tous les messages d'erreurs.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public ArrayList<Object> msgErreurGlobal() throws ParseException {
        if (!AnalyseurJson.validerFormatEtExigencePsychoGeo()) {
            msgErreurs.add("Le format du fichier et/ou les exigences des champs ne sont pas respectés !");
        } else if (AnalyseurJson.validerFormatEtExigencePsychoGeo()){
            if (!AnalyseurJson.validerCycle(CYCLE)) {
                msgErreurs.add("Cycle entrer est invalide !");
            } else if (AnalyseurJson.validerCycle(CYCLE)){
                msgErreurVerifications();
                msgErreurDateEtActivitesNonReconnues();
            }
        }
        return msgErreurs;
    }

    // --------------------------- Sauvegarde ------------------------------- //
    /**
     * Cette methode cree un objet JSON, qui sera necessaire a la creation du fichier de sortie JSON, contenant le
     * status du cycle et les erreurs possiblement trouvés.
     * @return fichierSortie un JSONObject contenant le status et les erreurs en lien avec le cycle evalue.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     * @throws IOException leve s'il y a un probleme d'entree/sortie
     */
    public JSONObject creerFichierDeSortie () throws ParseException, IOException {
        ArrayList<Object> obj = msgErreurGlobal();
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", statusCompletGeo());
        fichierSortie.put("erreurs", obj);

        return fichierSortie;
    }


}

