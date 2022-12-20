import net.sf.json.JSONObject;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Podiatre {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat( "yyyy-MM-dd" );
    public  final Date DATE_AVANT_POD = dateFormat.parse( "2019-05-31" );
    public  final Date DATE_APRES_POD = dateFormat.parse( "2022-06-02" );
    private static final int HEURE_CYCLE_MIN = 60 ;
    public static final String CYCLE = "2018-2023";
    public static ArrayList<Object> msgErreursPod = new ArrayList<>();

    public Podiatre() throws ParseException {
    }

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
     */
    public boolean statusCompletPod() throws ParseException {
        return validerExigencespPod() && verifierMinHeuresCyclePod()
                && Geologues.verifierMinHeuresCours() && Geologues.verifierMinHeuresCategories17h()
                && Geologues.verifierMinHrsGroupeDeDiscussion() && Geologues.verifierMinHrsProjetDeRech();
    }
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
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures de l'activite projet de recherche
     * est inférieur au nombre minimal.
     */
    public void msgErreurCategoProjetDeRech () {
        if (!Geologues.verifierMinHrsProjetDeRech())
            msgErreursPod.add("Le nombre d'heures déclarées dans la categorie projet de recherche est de " +
                    AnalyseurJson.calculerNbrHrsProjetDeRecherche() +
                    ". Il faut avoir au moins 3 heures dans cette categorie.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures de l'activite groupe de
     * discussionest inférieur au nombre minimal.
     */
    public void msgErreurCategoGroupeDeDiscussion() {
        if (!Geologues.verifierMinHrsGroupeDeDiscussion())
            msgErreursPod.add("Le nombre d'heures déclarées dans la categorie groupe de discussion est de " +
                    AnalyseurJson.calculerNbrHrsGroupeDeDiscussion()+
                    ". Il faut avoir au moins une heure dans cette categorie.");
    }
    /**
     * Méthode qui ajoute un message d'erreur dans la liste msgErreurs si le nombre d'heures des activites
     *  dasn la liste CATEGORIES_17H_MIN est inférieur au nombre minimal.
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
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methode parmi celles appellees.
     */
    public void msgErreurVerifications() throws ParseException {
        if (AnalyseurJson.verifierHeuresSupA10())   AnalyseurJson.msgErreurMax10hParJour(msgErreursPod,DATE_AVANT_POD,DATE_APRES_POD);
        if (!Geologues.verifierMinHeuresCours())              msgErreurCategoCours();
        if ( !Geologues.verifierMinHrsGroupeDeDiscussion())   msgErreurCategoGroupeDeDiscussion();
        if ( !Geologues.verifierMinHrsProjetDeRech())         msgErreurCategoProjetDeRech();
        if (!Geologues.verifierMinHeuresCategories17h())      msgErreurMinHeuresCategories17h();
        if (!verifierMinHeuresCyclePod())              msgErreurMinHeuresCyclePod();
    }
    /**
     * Cette methode execute l'ajout des messages d'erreur a la liste msgErreurs si les conditions de date et des
     * activites ne sont pas satisfaites.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public void msgErreurDateEtActivitesNonReconnues () throws ParseException {
        if (!AnalyseurJson.extraireDate(DATE_AVANT_POD, DATE_APRES_POD).isEmpty())
            msgErreursPod.addAll(AnalyseurJson.extraireDate(DATE_AVANT_POD, DATE_APRES_POD));
        if (!AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES).isEmpty())
            msgErreursPod.addAll(AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES));
    }
    /**
     * Cette methode regroupe tous les messages d'erreurs.
     * @return msgErreurs une liste contenant tous les messages d'erreurs.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public ArrayList<Object> msgErreurGlobalPod() throws ParseException {
        if (!verifierMinHeuresCyclePod()) {
            msgErreursPod.add("Le format du fichier et/ou les exigences des champs ne sont pas respectés !");
        } else if (verifierMinHeuresCyclePod()){
            if (!AnalyseurJson.validerCycle(CYCLE)) {
                msgErreursPod.add("Cycle entrer est invalide !");
            } else if (AnalyseurJson.validerCycle(CYCLE)){
                msgErreurVerifications();
                msgErreurDateEtActivitesNonReconnues();
            }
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
