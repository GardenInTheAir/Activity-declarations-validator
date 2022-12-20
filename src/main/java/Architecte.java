/**
 * Cette classe fait la manipulation d'un fichier JSON si l'ordre à traiter est architectes en suivant les exigences
 * du projet Sprint 3 et quelques exigences du sprint 1 et 2 du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 20 decembre 2022
 */

import net.sf.json.JSONObject;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.io.IOException;
import java.util.List;

public class Architecte {

// ---------------------------     Les constantes  --------------------------

    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    public final Date DATE_AVANT = dateFormat.parse("2021-03-31");
    public final Date DATE_APRES = dateFormat.parse("2023-04-02");
    public static final int HEURE_CYCLE_MIN_ARCH = 42;
    public final Date DATE_AVANT_ARCH_DEUX = dateFormat.parse("2018-03-31");
    public final Date DATE_APRES_ARCH_DEUX = dateFormat.parse("2020-04-02");
    public final Date DATE_AVANT_ARCH_PRE = dateFormat.parse("2016-03-31");
    public final Date DATE_APRES_ARCH_PRE = dateFormat.parse("2018-07-02");
    public static final ArrayList<String> LISTE_CYCLE = new ArrayList<>(List.of("2016-2018", "2018-2020", "2021-2023"));


// ---------------------------------   Le constructeur    ------------------------------------

    /**
     * le constructeur de la classe
     *
     * @throws ParseException
     */
    public Architecte() throws ParseException {

    }
    //----------------------------------méthode de calcules --------------------------------------
    /**
     * Cette methode calcule le nombre d'heures cumule durant le cycle en question.
     * @return le nombre total d'heures cumulees.
     */

    public static int calculeTotaleCycleArch() {
        return AnalyseurJson.calculerNbrHrsLecturDirigee() + AnalyseurJson.calculerNbrHrsCours() + AnalyseurJson.validerHeuresTransfere()
                + AnalyseurJson.calculerNbrHrsColloque() + AnalyseurJson.calculerNbrHrsConference() +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsPresentation(), AnalyseurJson.HEURE_PRESENTA_PROJ_RECH_MAX) +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsRedactionProfessionnelle(), AnalyseurJson.HEURE_GRP_DISC_REDA_PROF_MAX) +
                AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsProjetDeRecherche(), AnalyseurJson.HEURE_GRP_DISC_REDA_PROF_MAX) +
                AnalyseurJson.calculerNbrHrsAtelier() + AnalyseurJson.calculerNbrHrsSeminaire()
                + AnalyseurJson.validerHeureMax(AnalyseurJson.calculerNbrHrsGroupeDeDiscussion(), AnalyseurJson.HEURE_GRP_DISC_REDA_PROF_MAX);

    }
    /**
     * valide si le cycle est reconnue
     * @return true si le cycle entrer est reconnue, false sinon
     */
    public static boolean validerCycleArchi() {
        return AnalyseurJson.validerCycle("2016-2018") || AnalyseurJson.validerCycle("2018-2020") || AnalyseurJson.validerCycle("2021-2023");
    }

    /**
     * valide si la date des categorie sont valide et dans l'intervale de cycle
     * @return false si au moins un des dates est hors intervalle de cycle, true sinon
     * @throws ParseException levé s'il y a un probléme de parsing
     */
    public boolean validerDate() throws ParseException {
        boolean dateEstValide = false;
        if (recupererCycle().equals("2016-2018") && AnalyseurJson.validerTouteDate(DATE_AVANT_ARCH_PRE, DATE_APRES_ARCH_PRE)) {
            dateEstValide = true;
        } else if (recupererCycle().equals("2018-2020") && AnalyseurJson.validerTouteDate(DATE_AVANT_ARCH_DEUX, DATE_APRES_ARCH_DEUX)) {
            dateEstValide = true;
        } else if (recupererCycle().equals("2021-2023") && AnalyseurJson.validerTouteDate(DATE_AVANT, DATE_APRES)) {
            dateEstValide = true;
        }
        return dateEstValide;
    }

    /**
     * valide si les exigences de format du fichier d'entrer sont réspectés
     * @return true si les exigences sont respectés, false sinon
     * @throws ParseException levé s'il y a un probleme de parsing
     */

    public boolean validerExigencesDeFormatArchi() throws ParseException {
        return AnalyseurJson.validerFormatEtExigence() && validerCycleArchi() && validerDate()
                && validernumPermis() && AnalyseurJson.heuresTransfereValide();
    }

    /**
     * Cette methode recupere la valeur de champ "cycle" de fichier d'entree.
     * @return cycle : la valeur de "cycle"
     */
    public static String recupererCycle() {
        String cycle = "";
        if (validerCycleArchi() && AnalyseurJson.jsonObj.get("cycle") != null
                && (!AnalyseurJson.jsonObj.getString("cycle").isEmpty())) {
            for (String cycleListe : LISTE_CYCLE) {
                if (cycleListe.equals(AnalyseurJson.jsonObj.get("cycle")))
                    cycle = cycleListe;
            }
        }
        return cycle;
    }


    // ----------------------------  Les methodes de validations   --------------------------------
    /**
     * valide si le numéro de permis est valide
     * @return true si le format est respecté, false sinon
     */
    public boolean validernumPermis() {
        return AnalyseurJson.validerNumero_De_Permis("[AT][0-9]{4}");
    }

    /**
     * cette methode verifie et affiche si la formation est complete.
     * @return estComplet: true si le cycle est completee, sinon false
     * @throws ParseException levé s'il y on a un probleme de parsing
     */
    public boolean statusCompletArch() throws ParseException {

        return validerExigencesDeFormatArchi() && AnalyseurJson.validerHeuresCycleArchi()
                && AnalyseurJson.statusComplet(recupererCycle(), HEURE_CYCLE_MIN_ARCH, calculeTotaleCycleArch());

    }

    // --------------------------    Les methodes de messages d'erreurs   --------------------------------

    /**
     * Cette methode retourne une liste de l'ensemble des messages d'erreurs
     *
     * @return jsonObject la liste des message d'erreurs:
     * @throws ParseException levé s'il y on a un probleme de parsing
     */
    public ArrayList<Object> msgErreurs() throws ParseException {
        String cycle = recupererCycle();
        ArrayList<Object> jsonObjet = new ArrayList<>();
        if (validerExigencesDeFormatArchi()) {
                if (cycle.equals(LISTE_CYCLE.get(0))) {
                    jsonObjet.addAll(AnalyseurJson.ensembleDeMsgErreurs(cycle));
                } else if (cycle.equals(LISTE_CYCLE.get(1))) {
                   jsonObjet.addAll(AnalyseurJson.ensembleDeMsgErreurs(cycle));
                } else if (cycle.equals(LISTE_CYCLE.get(2))) {
                   jsonObjet.addAll(AnalyseurJson.ensembleDeMsgErreurs(cycle));
                }
           } else {
                jsonObjet.add("Le format du fichier et/ou les exigences des champs ne sont pas respectés !");
        }
        return jsonObjet;
    }

    // -----------------------------  Methode de creation de fichier de sortie  --------------------------

    /**
     * Cette methode cree un nouveaux fichier json
     * @return fichierSortie: un nouveau fichier json
     * @throws ParseException levé s'il y on un probléme de parsing
     * @throws IOException levé s'il y on a un probleme d'entrer sortie
     */
    public JSONObject creationDeFichierDeSortieArch() throws ParseException, IOException {

        ArrayList<Object> obj = msgErreurs();
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", statusCompletArch());
        fichierSortie.put("erreurs", obj);

        return fichierSortie;
    }


}
