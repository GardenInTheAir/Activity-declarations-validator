/**
 * Cette classe fait la manipulation d'un fichier JSON si l'ordre à traiter est geologue en suivant les exigences
 * du projet Sprint 3 et quelque exigences du sprint 1 et 2 du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 20 decembre 2022
 */

import net.sf.json.JSONObject;

import java.io.FileWriter;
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
    private final String CYCLE = "2019-2022";
    private static final int HEURE_PROJET_DE_RECHERCHE_MIN = 3 ;
    private static final int HEURE_GROUPE_DE_DISCUSSION_MIN = 1 ;
    private static final int HEURE_CATEGORIES_17H_MIN = 17 ;
    private static final int HEURE_COURS_MIN = 22 ;
    private final int HEURE_CYCLE_MIN = 55 ;
    public static ArrayList<Object> msgErreurs = new ArrayList<>();
    public static final ArrayList<String> CATEGORIES_17H_MIN = new ArrayList<> (List.of( "atelier",
            "séminaire", "colloque", "conférence", "lecture dirigée" ));



    //----------------------------------constructeur----------------------------------------------------//
    public Geologues() throws ParseException {
    }
    //--------------------------------------Les méthodes de calcule-------------------------------------//

    /**
     * valide le numero de permis
     * @return numPermisValide: true si le numero de permis entrer est valide, false sinon
     */
    public boolean validerNumPremis() {
        boolean numPermisValide = false;
    if (AnalyseurJson.jsonObj.getString("nom") != null && AnalyseurJson.jsonObj.getString("nom") != null &&
         ((AnalyseurJson.jsonObj.getString("numero_de_permis").length() > 5)) &&
            (AnalyseurJson.jsonObj.getString("nom").length() > 0) &&
            (AnalyseurJson.jsonObj.getString("prenom").length() > 0)){
          numPermisValide = AnalyseurJson.jsonObj.getString("numero_de_permis").charAt(0) ==
                  AnalyseurJson.jsonObj.getString("nom").toUpperCase().charAt(0)&&
                 AnalyseurJson.jsonObj.getString("numero_de_permis").charAt(1) ==
                         AnalyseurJson.jsonObj.getString("prenom").toUpperCase().charAt(0) &&
                 AnalyseurJson.validerFormatChaine(AnalyseurJson.jsonObj.
                         getString("numero_de_permis").substring(2), "[0-9]{4}");
    }
        return numPermisValide;
}
    /**
     * cette méthode calcule le nombre d'heure totale dans un cycle
     * @return la somme de toutes les méthodes précédantes qui'ont pour but calculer le nombre d'heur
     */
    public static int calculerTotalHeuresCycle() {
            return AnalyseurJson.calculerNbrHrsCours() + AnalyseurJson.calculerNbrHrsAtelier() +
                    AnalyseurJson.calculerNbrHrsSeminaire() + AnalyseurJson.calculerNbrHrsColloque() +
                    AnalyseurJson.calculerNbrHrsConference() + AnalyseurJson.calculerNbrHrsLecturDirigee() +
                    AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsProjetDeRecherche(),AnalyseurJson.HEURE_PRESENTA_PROJ_RECH_MAX)
                    +AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsGroupeDeDiscussion(), HEURE_CATEGORIES_17H_MIN)+
                    AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsPresentation(),AnalyseurJson.HEURE_PRESENTA_PROJ_RECH_MAX) +
                    AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsRedactionProfessionnelle(),HEURE_CATEGORIES_17H_MIN);
    }

    /**
     * calcule la somme des activites principaux
     * @return la somme de toutes les activites principaux
     */
    public static int calculerNbrHrsMin17() {
        return AnalyseurJson.calculerNbrHrsAtelier() + AnalyseurJson.calculerNbrHrsSeminaire()
                + AnalyseurJson.calculerNbrHrsColloque() + AnalyseurJson.calculerNbrHrsConference()
                + AnalyseurJson.calculerNbrHrsLecturDirigee();
    }

    //----------------------------methodes de validation ---------------------------------------------//

    /**
     * verifi si le nombre minimum de l'activité cours a été atteint
     * @return true si le nombre minimal a été atteind, false sinon
     */
    public static boolean verifierMinHeuresCours() {
        return AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsCours(),HEURE_COURS_MIN);
    }
    /**
     * verifi si le nombre minimum de l'activité projet de recherche a été atteint
     * @return true si le nombre minimal a été atteind, false sinon
     */
    public static boolean verifierMinHrsProjetDeRech() {
        return AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsProjetDeRecherche(),HEURE_PROJET_DE_RECHERCHE_MIN);
    }
    /**
     * verifi si le nombre minimum de l'activité groupe de discussion a été atteint
     * @return true si le nombre minimal a été atteind false sinon
     */
    public static boolean verifierMinHrsGroupeDeDiscussion() {
        return AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsGroupeDeDiscussion(),HEURE_GROUPE_DE_DISCUSSION_MIN);
    }
    /**
     * verifi si le nombre minimum des activités dans la liste CATEGORIES_17H_MIN a été atteint
     * @return true si le nombre minimal a été atteind false sinon
     */
    public static boolean verifierMinHeuresCategories17h() {
        return AnalyseurJson.validerHeureMinAtteinte(calculerNbrHrsMin17(), HEURE_CATEGORIES_17H_MIN);
    }
    /**
     * verifi si le nombre minimum pour valider le cycle a été atteint
     * @return true si le nombre minimal a été atteint, false sinon
     */
    public boolean verifierMinHeuresCycle() {
        return AnalyseurJson.validerHeureMinAtteinte(calculerTotalHeuresCycle(), HEURE_CYCLE_MIN);
    }
    /**
     * verifi si le cycle est valide (exigences respectés, cycle valide, nbr d'heur minimal est atteinte)
     * @return true si le cycle est valide, false sinon
     * @throws ParseException levé s'il y on a un probleme de parsing
     */
    public boolean statusCompletGeo () throws ParseException {
        return  validerExigencesGeo() && verifierMinHeuresCycle()
                && verifierMinHeuresCours() && verifierMinHeuresCategories17h()
                && verifierMinHrsGroupeDeDiscussion() && verifierMinHrsProjetDeRech();
    }

    /**
     * verifie si les exigences de format du fichier d'entrer sont respectés
     * @return true si les exigences sont respecté, false sinon
     * @throws ParseException levé s'il y on a un probleme de parsing
     */
    public boolean validerExigencesGeo() throws ParseException {
        return (!AnalyseurJson.validerChampGeneralExiste("heures_transferees_du_cycle_precedent"))
                && AnalyseurJson.validerFormatEtExigence() && validerNumPremis()
                && AnalyseurJson.validerCycle(CYCLE)
                && AnalyseurJson.validerTouteDate (DATE_AVANT_GEO, DATE_APRES_GEO);
    }

    //----------------------------------------methodes d'affichage--------------------------------------------//

    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs
     * si le nombre d'heures de l'activite cours est inférieur au nombre minimal.
     */
    public void msgErreurCategoCours() {
        if (!verifierMinHeuresCours()) {
            msgErreurs.add ("Le nombre d'heures déclarées dans la categorie cours est de " + AnalyseurJson.calculerNbrHrsCours() +
                    ". Il faut avoir au moins 22 heures dans cette catégorie.");
        }
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures de l'activite projet de recherche
     * est inférieur au nombre minimal.
     */
    public void msgErreurCategoProjetDeRech () {
        if ( !verifierMinHrsProjetDeRech() )
            msgErreurs.add("Le nombre d'heures déclarées dans la categorie projet de recherche est de "
                    + AnalyseurJson.calculerNbrHrsProjetDeRecherche() + ". Il faut avoir au moins 3 heures dans cette categorie.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs
     * si le nombre d'heures de l'activite groupe de discussion est inférieur au nombre minimal.
     */
    public void msgErreurCategoGroupeDeDiscussion() {
        if (!verifierMinHrsGroupeDeDiscussion())
            msgErreurs.add("Le nombre d'heures déclarées dans la categorie groupe de discussion est de "
                    + AnalyseurJson.calculerNbrHrsGroupeDeDiscussion() + ". Il faut avoir au moins une heure dans cette categorie.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures des
     * activites principaux est inférieur au nombre minimal.
     */
    public void msgErreurMinHeuresCategories17h () {
        if (!verifierMinHeuresCategories17h())
            msgErreurs.add("Le nombre d'heures déclarees dans les categories " + CATEGORIES_17H_MIN + " ont un total de "
                    + calculerNbrHrsMin17() + " heures. Il faut avoir au moins 17 heures Dans toutes cettes categories.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si la somme des heures
     * de toutes les activités n'atteint pas le minimum
     */
    public void msgErreurMinHeuresCycle() {
        if (!verifierMinHeuresCycle())
            msgErreurs.add("Le minimum de 55 heures par cycle n'est pas atteint. " + AnalyseurJson.heuresManquantes
                    (CYCLE, HEURE_CYCLE_MIN,calculerTotalHeuresCycle()) + " heures vous restent pour que votre cycle soit complet et valide.");
    }
    /**
     * Cette methode execute l'ajout des messages d'erreur a la liste msgErreurs si l'atteinte du minimum d'heures pour les
     * categories en question n'est pas verifie ainsi que les activites qui ont dépasser plus que 10h par jours
     */
    public void msgErreurVerifications() {
        if (!AnalyseurJson.stockerToutDateSommeSupA10().isEmpty())   AnalyseurJson.msgErreurMax10hParJour(msgErreurs);
        if (!verifierMinHeuresCours())              msgErreurCategoCours();
        if (!verifierMinHrsGroupeDeDiscussion())   msgErreurCategoGroupeDeDiscussion();
        if (!verifierMinHrsProjetDeRech())         msgErreurCategoProjetDeRech();
        if (!verifierMinHeuresCategories17h())      msgErreurMinHeuresCategories17h();
        if (!verifierMinHeuresCycle())              msgErreurMinHeuresCycle();
    }
    /**
     * Cette methode regroupe tous les messages d'erreurs.
     * @return msgErreurs une liste contenant tous les messages d'erreurs.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public ArrayList<Object> msgErreurGlobal() throws ParseException {
        if (!validerExigencesGeo()) {
            msgErreurs.add("Le format du fichier et/ou les exigences des champs ne sont pas respectés !");
        } else if (validerExigencesGeo()){
                msgErreurVerifications();
        }
        return msgErreurs;
    }

    // --------------------------- Sauvegarde ------------------------------- //
    /**
     * Cette methode cree un objet JSON, qui sera necessaire a la creation du fichier de sortie JSON, contenant le
     * status du cycle et les erreurs possiblement trouvés.
     * @return fichierSortie un JSONObject contenant le status et les erreurs en lien avec le cycle evalue.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public JSONObject creerFichierDeSortie () throws ParseException, IOException {
        ArrayList<Object> obj = msgErreurGlobal();
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", statusCompletGeo());
        fichierSortie.put("erreurs", obj);

        return fichierSortie;
    }
    /**
     * Methode pour rediriger notre sortie (le status et les erreurs) dans un fichier JSON.
     * @throws IOException
     */
    public void sauvegarder (JSONObject jsonObject, String filePath) throws IOException {
        FileWriter writer = new FileWriter (filePath);
        writer.write(jsonObject.toString(2));
        writer.flush();
        writer.close();
    }

}
