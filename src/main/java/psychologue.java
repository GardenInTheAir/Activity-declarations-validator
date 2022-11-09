import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class psychologue {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    public final Date DATE_AVANT_PSYCHO = dateFormat.parse("2017-12-31");
    public final Date DATE_APRES_PSYCHO = dateFormat.parse("2023-01-02");
    public final String CYCLE = "2018-2023";
    public static final int MAX_HEURES_PAR_ACTIVITE_PAR_JOUR = 10;
    //public final ArrayList<String> CATEGORIES_RECONNUES = new ArrayList<>(List.of("cours","conférence"));
    public final int MIN_HEURES_COURS = 25;
    public final int MAX_HEURES_CONFERENCE = 15;
    public final int MIN_HEURES_CYCLE = 90;
    public ArrayList<Object> msgErreurs = new ArrayList<>();
    public final ArrayList<String> LISTE_CATEGORIES_MIN_17H = new ArrayList<>(List.of("atelier","seminaire","colloque","lecture dirigee"));



    // --------------------------- Constructeur ----------------------------- //

    public psychologue() throws ParseException {
    }

    // ------------------------ Methodes de calcul -------------------------- //

    public int calculerHeuresCours() throws ParseException {
        int nbrHeures = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (activites.get("categorie").equals("cours")
                    && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO) ) {
                nbrHeures += AnalyseurJson.validerHeureMax((int)activites.get("heures"),MAX_HEURES_PAR_ACTIVITE_PAR_JOUR);
            }
        }
        return nbrHeures;
    }

    public int calculerHeuresConferences() throws ParseException {
        int nbrHeures = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (activites.get("categorie").equals("conference")
                    && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO) ) {
                nbrHeures += AnalyseurJson.validerHeureMax((int)activites.get("heures"),MAX_HEURES_PAR_ACTIVITE_PAR_JOUR);
            }
        }
        return nbrHeures;
    }

    public int calculerHeuresCategoriesMin17h () throws ParseException {
        int nbrHeures = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (LISTE_CATEGORIES_MIN_17H.contains((String) activites.get("categorie"))
                    && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO) ) {
                nbrHeures += AnalyseurJson.validerHeureMax((int)activites.get("heures"),MAX_HEURES_PAR_ACTIVITE_PAR_JOUR);
            }
        }
        return nbrHeures;
    }

    public int calculerTotalHeuresCycle () throws ParseException {
        return calculerHeuresCours() + calculerHeuresCategoriesMin17h()
                + AnalyseurJson.validerHeureMax(calculerHeuresConferences(),MAX_HEURES_CONFERENCE)
                + AnalyseurJson.calculerHeuresActivitesSecondaires(DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO);
    }

    // ---------------------- Methodes de validation ------------------------ //

    public boolean verifierHeuresSupA10 () {
        boolean estSupA10 = false;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ((int)activites.get("heures") > MAX_HEURES_PAR_ACTIVITE_PAR_JOUR
                    && AnalyseurJson.verifierCategoriesExiste(AnalyseurJson.CATEGORIES,(String) activites.get("categorie"))) {
                estSupA10 = true;
            }
        }
        return estSupA10;
    }

    public boolean verifierMinHeuresCours () throws ParseException {
        return AnalyseurJson.validerHeureMinAtteinte(calculerHeuresCours(),MIN_HEURES_COURS);
    }

    public boolean verifierMinHeuresCategories17h () throws ParseException {
        return AnalyseurJson.validerHeureMinAtteinte(calculerHeuresCategoriesMin17h(),AnalyseurJson.HEURE_GRP_DISC_REDA_PROF_MAX);
    }

    public boolean verifierMinHeuresCycle () throws ParseException {
        return AnalyseurJson.validerHeureMinAtteinte(calculerTotalHeuresCycle(),MIN_HEURES_CYCLE);
    }

    public boolean statusCompletPsycho () throws ParseException {
        return AnalyseurJson.validerFormatEtExigencePsychoGeo()
                && AnalyseurJson.validerCycle(CYCLE) && verifierMinHeuresCycle();
    }

    // -------------------------- Messages erreurs -------------------------- //

    public void msgErreurMax10hParJour () throws ParseException {
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ( (int)activites.get("heures") > MAX_HEURES_PAR_ACTIVITE_PAR_JOUR
                    && AnalyseurJson.verifierCategoriesExiste(AnalyseurJson.CATEGORIES,(String) activites.get("categorie"))
                    && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO)) {
                msgErreurs.add("L'activité " + activites.get("description") + " compte plus que 10 heures durant la journée. Seulement 10 heures seront comptabilisées.");
            }
        }
    }

    public void msgErreurMinHeuresCours () throws ParseException {
        if (!AnalyseurJson.validerHeureMinAtteinte(calculerHeuresCours(),MIN_HEURES_COURS)) {
            msgErreurs.add("Le nombre d'heures déclarees dans la categorie cours est de" + calculerHeuresCours()
            + " . Il faut avoir au moins 25 heures dans cette categorie.");
        }
    }

    public void msgErreurMinHeuresCategories17h () throws ParseException {
        if (!AnalyseurJson.validerHeureMinAtteinte(calculerHeuresCategoriesMin17h(),AnalyseurJson.HEURE_GRP_DISC_REDA_PROF_MAX)) {
            msgErreurs.add("Le nombre d'heures déclarees dans les categories " + LISTE_CATEGORIES_MIN_17H + " ont un total de "
            + calculerHeuresConferences() + " heures. Il faut avoir au moins 17 heures.");
        }
    }

    public void msgErreurMinHeuresCycle () throws ParseException {
        if (!AnalyseurJson.validerHeureMinAtteinte(calculerTotalHeuresCycle(),MIN_HEURES_CYCLE)) {
            msgErreurs.add("Le minimum de 90 heures par cycle n'est pas atteint. " + (MIN_HEURES_CYCLE-calculerTotalHeuresCycle())
            + " heures vous restent pour que votre cycle soit complet et valide.");
        }
    }

    public void msgErreurVerifications () throws ParseException {
        if (verifierHeuresSupA10())
            msgErreurMax10hParJour();
        if (!verifierMinHeuresCours())
            msgErreurMinHeuresCours();
        if (!verifierMinHeuresCategories17h())
            msgErreurMinHeuresCategories17h();
        if (!verifierMinHeuresCycle())
            msgErreurMinHeuresCycle();
    }

    public void msgErreurDateEtActivitesNonReconnues () throws ParseException, ProjetException {
        if (!AnalyseurJson.extraireDate(DATE_AVANT_PSYCHO, DATE_APRES_PSYCHO).isEmpty())
            msgErreurs.addAll(AnalyseurJson.extraireDate(DATE_AVANT_PSYCHO, DATE_APRES_PSYCHO));
        if (!AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES).isEmpty())
            msgErreurs.addAll(AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES));
        if (AnalyseurJson.msgErreurHeuresManquantes(MIN_HEURES_CYCLE,calculerTotalHeuresCycle()) != null)
            msgErreurs.add(AnalyseurJson.msgErreurHeuresManquantes(MIN_HEURES_CYCLE,calculerTotalHeuresCycle()));
    }

    public ArrayList<Object> msgErreurGlobal () throws ParseException, ProjetException {
        if (!AnalyseurJson.validerFormatEtExigencePsychoGeo()) {
            msgErreurs.add("Le format du fichier et/ou les exigences des champs ne sont pas respectés.");
        } else {
            msgErreurVerifications();
            msgErreurDateEtActivitesNonReconnues();
        }
        return msgErreurs;
    }

    // --------------------------- Sauvegarde ------------------------------- //

    public JSONObject creerFichierDeSortie () throws ParseException, ProjetException {
        ArrayList<Object> obj = msgErreurGlobal();
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", statusCompletPsycho());
        fichierSortie.put("erreurs", obj);

        return fichierSortie;
    }

    public void sauvegarder (JSONObject jsonObject, String filePath) throws IOException, ParseException {
        FileWriter writer = new FileWriter (filePath);
        writer.write(jsonObject.toString(2));
        writer.flush();
        writer.close();
    }


}
