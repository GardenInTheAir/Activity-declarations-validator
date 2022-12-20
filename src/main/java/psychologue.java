import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Psychologue {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private static final String MSG_FORMAT_INVALIDE = "Le format du fichier et/ou les exigences des champs ne sont pas respectés !";
    private static final String MSG_CYCLE_INVALIDE = "Cycle invalide !";
    private static final String MSG_HEURES_CYCLE_NON_ATTEINTES = "Le minimum de 90 heures par cycle n'est pas atteint.";
    public final ArrayList<String> LISTE_CATEGORIES_MIN_17H = new ArrayList<>(List.of("atelier", "séminaire",
            "colloque","lecture dirigée"));
    public final Date DATE_AVANT_PSYCHO = dateFormat.parse("2017-12-31");
    public final Date DATE_APRES_PSYCHO = dateFormat.parse("2023-01-02");
    public final String CYCLE = "2018-2023";
    public final int MAX_HEURES_PAR_ACTIVITE_PAR_JOUR = 10;
    public final int MIN_HEURES_COURS = 25;
    public final int MAX_HEURES_CONFERENCE = 15;
    public final int MIN_HEURES_CYCLE = 90;
    public ArrayList<Object> msgErreurs = new ArrayList<>();



    // --------------------------- Constructeur ----------------------------- //

    /**
     * Constructeur.
     * @throws ParseException leve lorsque les methodes de la classe echouent leur parsing quand elles sont appellees
     */
    public Psychologue() throws ParseException {
    }

    // ------------------------ Methodes de calcul -------------------------- //

    public boolean validernumPermis(){
        return AnalyseurJson.validerNumero_De_Permis("[0-9]{5}[-][0-9]{2}");
    }
    public boolean validerExigencesPsy() throws ParseException {
        return (!AnalyseurJson.validerChampGeneralExiste("heures_transferees_du_cycle_precedent"))
                && AnalyseurJson.validerFormatEtExigence() && validernumPermis()
                && AnalyseurJson.validerCycle(CYCLE)
                && AnalyseurJson.validerTouteDate (DATE_AVANT_PSYCHO , DATE_APRES_PSYCHO );
    }
    /**
     * Cette methode calcule le nombre d'heures cumule durant le cycle en question.
     * @return le nombre total d'heures cumulees.
     * @throws ParseException leve si le parsing au niveau des methodes calculerHeuresCours ou calculerHeuresCategoriesMin17h
     *      ou calculerHeuresActivitesSecondaires.
     */
    public int calculerTotalHeuresCyclePsy() {
        return AnalyseurJson.calculerNbrHrsLecturDirigee() + AnalyseurJson.calculerNbrHrsCours()
                + AnalyseurJson.calculerNbrHrsColloque() + AnalyseurJson.calculerNbrHrsAtelier() +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsConference(),15) +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsPresentation(),23) +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsRedactionProfessionnelle(),17) +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsProjetDeRecherche(), 23) +
                AnalyseurJson.calculerNbrHrsSeminaire ()
                + AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsGroupeDeDiscussion(),17);
    }
    public int calculeHeurMin17(){
        return AnalyseurJson.calculerNbrHrsLecturDirigee() + AnalyseurJson.calculerNbrHrsCours()
                + AnalyseurJson.calculerNbrHrsColloque() + AnalyseurJson.calculerNbrHrsAtelier() +
                AnalyseurJson.calculerNbrHrsSeminaire () +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsConference(),15);
    }

    // ---------------------- Methodes de validation ------------------------ //

    /**
     * Cette methode verifie si le nombre minimum d'heures pour la categorie cours est atteint.
     * @return true si le minimum est atteint, false sinon.
     * @throws ParseException leve si le parsing echoue au niveau de la methode calculerHeuresCours.
     */
    public boolean verifierMinHeuresCours () throws ParseException {
        return AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsCours(),MIN_HEURES_COURS);
    }

    /**
     * Cette methode verifie si le nombre minimum d'heures pour les categories de la liste LISTE_CATEGORIES_MIN_17H
     * est atteint.
     * @return true si le minimum est atteint, false sinon.
     * @throws ParseException leve si le parsing echoue au niveau de la methode calculerHeuresCategoriesMin17h.
     */
    public boolean verifierMinHeuresCategories17h () {
        return AnalyseurJson.validerHeureMinAtteinte(calculeHeurMin17(),17);
    }

    /**
     * Cette methode verifie si le nombre minimum d'heures pour le cycle en question est atteint.
     * @return true si le minimum est atteint, false sinon.
     * @throws ParseException leve si le parsing echoue au niveau de la methode calculerTotalHeuresCyclePsy.
     */
    public boolean verifierMinHeuresCycle (){
        return AnalyseurJson.validerHeureMinAtteinte(calculerTotalHeuresCyclePsy(),MIN_HEURES_CYCLE);
    }


    /**
     * Cette methode verifie si le cycle est complet.
     * @return true si le cycle est complet, false sinon.
     * @throws ParseException leve si le parsing echoue au niveau de la methode verifierMinHeuresCycle.
     */
    public boolean statusCompletPsycho () throws ParseException {
        return validerExigencesPsy() && verifierMinHeuresCycle()
                && AnalyseurJson.validerCycle(CYCLE) && verifierMinHeuresCours()
                && verifierMinHeuresCategories17h();
    }

    // -------------------------- Messages erreurs -------------------------- //

    /**
     * Cette methode ajoute un message d'erreur a la liste msgErreurs si le minimum d'heures pour la categorie cours
     * n'est pas atteint.
     * @throws ParseException leve si le parsing echoue au niveau de la methode calculerHeuresCours.
     */
    public void msgErreurMinHeuresCours () throws ParseException {
        if (!verifierMinHeuresCours ()) {
            msgErreurs.add("Le nombre d'heures déclarees dans la categorie cours est de " +AnalyseurJson.calculerNbrHrsCours()
                    + ". Il faut avoir au moins 25 heures dans cette categorie.");
        }
    }


    /**
     * Cette methode ajoute un message d'erreur a la liste msgErreurs si le minimum d'heures pour les categories de la
     * liste lISTE_CATEGORIES_MIN_17H n'est pas atteint.
     * @throws ParseException leve si le parsing echoue au niveau de la methode calculerHeuresCategoriesMin17h.
     */
    public void msgErreurMinHeuresCategories17h () throws ParseException {
        if (!verifierMinHeuresCategories17h ()) {
            msgErreurs.add("Le nombre d'heures déclarees dans les categories " + LISTE_CATEGORIES_MIN_17H + " ont un total de "
                    + calculeHeurMin17() + " heures. Il faut avoir au moins 17 heures.");
        }
    }

    /**
     * Cette methode ajoute un message d'erreur a la liste msgErreurs si le minimum d'heures pour le cycle n'est pas atteint.
     * @throws ParseException leve si le parsing echoue au niveau de la methode calculerTotalHeuresCyclePsy.
     */
    public void msgErreurMinHeuresCycle () throws ParseException {
        if (!verifierMinHeuresCycle ()) {
            msgErreurs.add(MSG_HEURES_CYCLE_NON_ATTEINTES);
        }
    }

    /**
     * Cette methode execute l'ajout des messages d'erreur a la liste msgErreurs si l'atteinte du minimum d'heures pour les
     * categories en question n'est pas verifie.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methode parmi celles appellees.
     */
    public void msgErreurVerifications () throws ParseException {
        if (AnalyseurJson.verifierHeuresSupA10())
            AnalyseurJson.msgErreurMax10hParJour(msgErreurs,DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO);
        if (!verifierMinHeuresCours())
            msgErreurMinHeuresCours();
        if (!verifierMinHeuresCategories17h())
            msgErreurMinHeuresCategories17h();
        if (!verifierMinHeuresCycle())
            msgErreurMinHeuresCycle();
    }

    /**
     * Cette methode execute l'ajout des messages d'erreur a la liste msgErreurs si les conditions de date et des
     * activites ne sont pas satisfaites.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public void msgErreurDateEtActivitesNonReconnues () throws ParseException {
        if (!AnalyseurJson.extraireDate(DATE_AVANT_PSYCHO, DATE_APRES_PSYCHO).isEmpty())
            msgErreurs.addAll(AnalyseurJson.extraireDate(DATE_AVANT_PSYCHO, DATE_APRES_PSYCHO));
        if (!AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES).isEmpty())
            msgErreurs.addAll(AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES));
        if (AnalyseurJson.msgErreurHeuresManquantes(CYCLE,MIN_HEURES_CYCLE, calculerTotalHeuresCyclePsy()) != null)
            msgErreurs.add(AnalyseurJson.msgErreurHeuresManquantes(CYCLE,MIN_HEURES_CYCLE, calculerTotalHeuresCyclePsy()));
    }

    /**
     * Cette methode regroupe tous les messages d'erreurs.
     * @return msgErreurs une liste contenant tous les messages d'erreurs.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public ArrayList<Object> msgErreurGlobal () throws ParseException {
        if (!AnalyseurJson.validerFormatEtExigence()) {
            msgErreurs.add(MSG_FORMAT_INVALIDE);
        } else if (!AnalyseurJson.validerCycle(CYCLE)) {
            msgErreurs.add(MSG_CYCLE_INVALIDE);
        } else {
            msgErreurVerifications();
            msgErreurDateEtActivitesNonReconnues();
        }
        return msgErreurs;
    }

    // --------------------------- Sauvegarde ------------------------------- //

    /**
     * Cette methode cree un objet JSON, qui sera necessaire a la creation du fichier de sortie JSON, contenant le
     * status du cycle et les erreurs possiblement trouves.
     * @return fichierSortie un JSONObject contenant le status et les erreurs en lien avec le cycle evalue.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public JSONObject creerFichierDeSortie () throws ParseException {
        ArrayList<Object> obj = msgErreurGlobal();
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", statusCompletPsycho());
        fichierSortie.put("erreurs", obj);
        return fichierSortie;
    }

}
