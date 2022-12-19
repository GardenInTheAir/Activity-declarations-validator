/**
 * Cette classe fait la manipulation d'un fichier JSON si l'ordre à traiter est psychologues en suivant les exigences
 * du projet Sprint 2 et quelque exigences du sprint 1 du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 13 novembre 2022
 */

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



    /**
     * Cette methode calcule le nombre d'heures cumule durant le cycle en question.
     * @return le nombre total d'heures cumulees.
     */
    public int calculerTotalHeuresCycle () {
        return AnalyseurJson.calculerNbrHrsCours() + Geologues.calculerHeuresListeMin17()
                + AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsConference(),MAX_HEURES_CONFERENCE)
                + AnalyseurJson.calculerNbrHrsPresentation()
                + AnalyseurJson.calculerNbrHrsRedactionProfessionnelle()
                + AnalyseurJson.calculerNbrHrsProjetDeRecherche ()
                + AnalyseurJson.calculerNbrHrsGroupeDeDiscussion ();
    }

    // ---------------------- Methodes de validation ------------------------ //

    public static boolean validernumPermisPsy(){
        return AnalyseurJson.validerNumero_De_Permis("[0-9]{5}-[0-9]{2}");
    }

    /**
     * Cette methode verifie si le nombre minimum d'heures pour la categorie cours est atteint.
     * @return true si le minimum est atteint, false sinon.
     */
    public boolean verifierMinHeuresCours () {
        return AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsCours(),MIN_HEURES_COURS);
    }

    /**
     * Cette methode verifie si le nombre minimum d'heures pour les categories de la liste LISTE_CATEGORIES_MIN_17H
     * est atteint.
     * @return true si le minimum est atteint, false sinon.
     */
    public boolean verifierMinHeuresCategories17h ()  {
        return AnalyseurJson.validerHeureMinAtteinte(Geologues.calculerHeuresListeMin17(),AnalyseurJson.HEURE_GRP_DISC_REDA_PROF_MAX);
    }

    /**
     * Cette methode verifie si le nombre minimum d'heures pour le cycle en question est atteint.
     * @return true si le minimum est atteint, false sinon.
     */
    public boolean verifierMinHeuresCycle ()  {
        return AnalyseurJson.validerHeureMinAtteinte(calculerTotalHeuresCycle(),MIN_HEURES_CYCLE);
    }


    /**
     * Cette methode verifie si le cycle est complet.
     * @return true si le cycle est complet, false sinon.
     */
    public boolean statusCompletPsycho () {
        return AnalyseurJson.validerFormatEtExigencePsychoGeo()
                && AnalyseurJson.validerCycle(CYCLE) && verifierMinHeuresCycle()
                && verifierMinHeuresCours() && verifierMinHeuresCategories17h();
    }

    // -------------------------- Messages erreurs -------------------------- //

    /**
     * Cette methode ajoute un message d'erreur a la liste msgErreurs si le minimum d'heures pour la categorie cours
     * n'est pas atteint.
     */
    public void msgErreurMinHeuresCours () {
        if (!AnalyseurJson.validerHeureMinAtteinte(AnalyseurJson.calculerNbrHrsCours(),MIN_HEURES_COURS)) {
            msgErreurs.add("Le nombre d'heures déclarees dans la categorie cours est de " + AnalyseurJson.calculerNbrHrsCours()
                    + ". Il faut avoir au moins 25 heures dans cette categorie.");
        }
    }


    /**
     * Cette methode ajoute un message d'erreur a la liste msgErreurs si le minimum d'heures pour les categories de la
     * liste lISTE_CATEGORIES_MIN_17H n'est pas atteint.
     */
    public void msgErreurMinHeuresCategories17h () {
        if (!AnalyseurJson.validerHeureMinAtteinte(Geologues.calculerHeuresListeMin17(),AnalyseurJson.HEURE_GRP_DISC_REDA_PROF_MAX)) {
            msgErreurs.add("Le nombre d'heures déclarees dans les categories " + LISTE_CATEGORIES_MIN_17H + " ont un total de "
                    + Geologues.calculerHeuresListeMin17() + " heures. Il faut avoir au moins 17 heures.");
        }
    }

    /**
     * Cette methode ajoute un message d'erreur a la liste msgErreurs si le minimum d'heures pour le cycle n'est pas atteint.
     */
    public void msgErreurMinHeuresCycle () {
        if (!AnalyseurJson.validerHeureMinAtteinte(calculerTotalHeuresCycle(),MIN_HEURES_CYCLE)) {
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
        if (AnalyseurJson.msgErreurHeuresManquantes(CYCLE,MIN_HEURES_CYCLE,calculerTotalHeuresCycle()) != null)
            msgErreurs.add(AnalyseurJson.msgErreurHeuresManquantes(CYCLE,MIN_HEURES_CYCLE,calculerTotalHeuresCycle()));
    }

    /**
     * Cette methode regroupe tous les messages d'erreurs.
     * @return msgErreurs une liste contenant tous les messages d'erreurs.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public ArrayList<Object> msgErreurGlobal () throws ParseException {
        if (!AnalyseurJson.validerFormatEtExigencePsychoGeo()) {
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

