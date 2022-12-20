/**
 * Cette classe fait la manipulation d'un fichier JSON si l'ordre à traiter est psychologues en suivant les exigences
 * du projet Sprint 3 et quelques exigences du sprint 1 et sprint2 du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 20 decembre 2022
 */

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
            "colloque","lecture dirigée", "conférence"));
    public final Date DATE_AVANT_PSYCHO = dateFormat.parse("2017-12-31");
    public final Date DATE_APRES_PSYCHO = dateFormat.parse("2023-01-02");
    public final String CYCLE = "2018-2023";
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
     * valide le numero de permis
     * @return true si le numero de permis entrer est valide, false sinon
     */
    public boolean validernumPermis(){
        return AnalyseurJson.validerNumero_De_Permis("[0-9]{5}[-][0-9]{2}");
    }
    /**
     * valide les exigences du fichier Json a traité
     * @return true si les exigences sont respectés, false sinon
     */
    public boolean validerExigencesPsy() throws ParseException {
        return (!AnalyseurJson.validerChampGeneralExiste("heures_transferees_du_cycle_precedent"))
                && AnalyseurJson.validerFormatEtExigence() && validernumPermis()
                && AnalyseurJson.validerCycle(CYCLE)
                && AnalyseurJson.validerTouteDate (DATE_AVANT_PSYCHO , DATE_APRES_PSYCHO );
    }
    /**
     * Cette methode calcule le nombre d'heures cumule durant le cycle en question.
     * @return le nombre total d'heures cumulees.
     */
    public int calculerTotalHeuresCyclePsy() {
        return AnalyseurJson.calculerNbrHrsLecturDirigee() + AnalyseurJson.calculerNbrHrsCours()
                + AnalyseurJson.calculerNbrHrsColloque() + AnalyseurJson.calculerNbrHrsAtelier() +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsConference(),MAX_HEURES_CONFERENCE) +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsPresentation(), AnalyseurJson.HEURE_PRESENTA_PROJ_RECH_MAX) +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsRedactionProfessionnelle(), AnalyseurJson.HEURE_GRP_DISC_REDA_PROF_MAX) +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsProjetDeRecherche(), AnalyseurJson.HEURE_PRESENTA_PROJ_RECH_MAX) +
                AnalyseurJson.calculerNbrHrsSeminaire ()
                + AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsGroupeDeDiscussion(),AnalyseurJson.HEURE_GRP_DISC_REDA_PROF_MAX);
    }

    /**
     * Cette methode calcule le nombre d'heures cumule des activités dans LISTE_CATEGORIES_MIN_17H.
     * @return le nombre total d'heures cumulees.
     */
    public int calculeHeurMin17(){
        return AnalyseurJson.calculerNbrHrsLecturDirigee() + AnalyseurJson.calculerNbrHrsColloque()
                + AnalyseurJson.calculerNbrHrsAtelier() + AnalyseurJson.calculerNbrHrsSeminaire () +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsConference(),MAX_HEURES_CONFERENCE);
    }

    // ---------------------- Methodes de validation ------------------------ //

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
    public boolean verifierMinHeuresCategories17h () {
        return AnalyseurJson.validerHeureMinAtteinte(calculeHeurMin17(),17);
    }

    /**
     * Cette methode verifie si le nombre minimum d'heures pour le cycle en question est atteint.
     * @return true si le minimum est atteint, false sinon.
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
     */
    public void msgErreurMinHeuresCours () {
        if (!verifierMinHeuresCours ()) {
            msgErreurs.add("Le nombre d'heures déclarees dans la categorie cours est de " +AnalyseurJson.calculerNbrHrsCours()
                    + ". Il faut avoir au moins 25 heures dans cette categorie.");
        }
    }


    /**
     * Cette methode ajoute un message d'erreur a la liste msgErreurs si le minimum d'heures pour les categories de la
     * liste lISTE_CATEGORIES_MIN_17H n'est pas atteint.
     */
    public void msgErreurMinHeuresCategories17h () {
        if (!verifierMinHeuresCategories17h ()) {
            msgErreurs.add("Le nombre d'heures déclarees dans les categories " + LISTE_CATEGORIES_MIN_17H + " ont un total de "
                    + calculeHeurMin17() + " heures. Il faut avoir au moins 17 heures.");
        }
    }

    /**
     * Cette methode ajoute un message d'erreur a la liste msgErreurs si le minimum d'heures pour le cycle n'est pas atteint.
     */
    public void msgErreurMinHeuresCycle () {
        if (!verifierMinHeuresCycle ()) {
            msgErreurs.add(MSG_HEURES_CYCLE_NON_ATTEINTES);
        }
    }

    /**
     * Cette methode execute l'ajout des messages d'erreur a la liste msgErreurs si l'atteinte du minimum d'heures pour les
     * categories en question n'est pas verifie.
     */
    public void msgErreurVerifications () {
        if (!AnalyseurJson.stockerToutDateSommeSupA10().isEmpty())
            AnalyseurJson.msgErreurMax10hParJour(msgErreurs);
        if (!verifierMinHeuresCours())
            msgErreurMinHeuresCours();
        if (!verifierMinHeuresCategories17h())
            msgErreurMinHeuresCategories17h();
        if (!verifierMinHeuresCycle())
            msgErreurMinHeuresCycle();
        if (AnalyseurJson.msgErreurHeuresManquantes(CYCLE,MIN_HEURES_CYCLE, calculerTotalHeuresCyclePsy()) != null)
            msgErreurs.add(AnalyseurJson.msgErreurHeuresManquantes(CYCLE,MIN_HEURES_CYCLE, calculerTotalHeuresCyclePsy()));
    }

    /**
     * Cette methode regroupe tous les messages d'erreurs.
     * @return msgErreurs une liste contenant tous les messages d'erreurs.
     * @throws ParseException leve si le parsing echoue au niveau d'une ou de plusieurs methodes parmi celles appellees.
     */
    public ArrayList<Object> msgErreurGlobal () throws ParseException {
        if (!validerExigencesPsy()) {
            msgErreurs.add(MSG_FORMAT_INVALIDE);
        }else {
            msgErreurVerifications();
        }
        return msgErreurs;
    }

    // --------------------------- Sauvegarde ------------------------------- //

    /**
     * Cette methode cree un objet JSON, qui sera necessaire à la creation du fichier de sortie JSON, contenant le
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
