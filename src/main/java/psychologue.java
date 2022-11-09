import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class psychologue {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    public static final Date DATE_AVANT_PSYCHO;

    static {
        try {
            DATE_AVANT_PSYCHO = dateFormat.parse("2017-12-31");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static final Date DATE_APRES_PSYCHO;

    static {
        try {
            DATE_APRES_PSYCHO = dateFormat.parse("2023-01-02");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public final String CYCLE = "2018-2023";
    public static final int MAX_HEURES_PAR_ACTIVITE_PAR_JOUR = 10;
    //public final ArrayList<String> CATEGORIES_RECONNUES = new ArrayList<>(List.of("cours","conférence"));
    public final int MIN_HEURES_COURS = 25;
    public final int MAX_HEURES_CONFERENCE = 15;
    public final int MIN_HEURES_CYCLE = 90;
    public static ArrayList<Object> msgErreurs = new ArrayList<>();
    public final ArrayList<String> LISTE_CATEGORIES_MIN_17H = new ArrayList<>(List.of("atelier","seminaire","colloque","lecture dirigee"));



    // --------------------------- Constructeur ----------------------------- //
    public psychologue() throws ParseException {
    }


    // ------------------------ Methodes de calcul -------------------------- //

    public int calculerHeuresCours () throws ParseException {
        int nbrHeures = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (activites.get("categorie").equals("cours") && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO)) {
                nbrHeures += AnalyseurJson.validerHeureMax((int)activites.get("heures"),MAX_HEURES_PAR_ACTIVITE_PAR_JOUR);
            }
        }
        return nbrHeures;
    }

    public int calculerHeuresConferences () throws ParseException {
        int nbrHeures = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (activites.get("categorie").equals("conference") && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO)) {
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
            if (LISTE_CATEGORIES_MIN_17H.contains((String) activites.get("categorie")) && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO)) {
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

    //----- Methodes de validation ----------------je pense que ça est util pour nous toutes et il faut qu'ont le met  dans fichier Analyseur//

    public static boolean verifierHeuresSupA10() {
        boolean estSupA10 = false;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ((int)activites.get("heures") > MAX_HEURES_PAR_ACTIVITE_PAR_JOUR) {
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

    //validerCycle sans parametre version hassina ?
    public boolean statusCompletPsycho () throws ParseException {
        return AnalyseurJson.validerFormatEtExigencePsychoGeo()
                && AnalyseurJson.validerCycle(CYCLE) && verifierMinHeuresCycle();
    }

    // --------- Messages erreurs ----je pense que ça est util pour nous toutes et il faut qu'ont le met  dans fichier Analyseur------- //

    public static void msgErreurMax10hParJour() throws ParseException {
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ( (int)activites.get("heures") > MAX_HEURES_PAR_ACTIVITE_PAR_JOUR && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_PSYCHO,DATE_APRES_PSYCHO)) {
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
// IL Faut utiliser la methode heuresManquantes dans analyseurs
    public void msgErreurMinHeuresCycle () throws ParseException {
        if (!AnalyseurJson.validerHeureMinAtteinte(calculerTotalHeuresCycle(),MIN_HEURES_CYCLE)) {
            msgErreurs.add("Le minimum de 90 heures par cycle n'est pas atteint. " + (MIN_HEURES_CYCLE-calculerTotalHeuresCycle())
                    + " heures vous restent pour que votre cycle soit complet et valide.");
        }
    }

    public ArrayList<Object> msgErreurGlobal () throws ParseException {
        if (!AnalyseurJson.validerFormatEtExigencePsychoGeo())
            msgErreurs.add("Le format du fichier et/ou les exigences des champs ne sont pas respectés.");
        else
        if (!AnalyseurJson.extraireDate(DATE_AVANT_PSYCHO, DATE_APRES_PSYCHO).isEmpty())
            msgErreurs.addAll(AnalyseurJson.extraireDate(DATE_AVANT_PSYCHO, DATE_APRES_PSYCHO));
        if (verifierHeuresSupA10())
            msgErreurMax10hParJour();
        if (verifierMinHeuresCours())
            msgErreurMinHeuresCours();
        if (verifierMinHeuresCategories17h())
            msgErreurMinHeuresCategories17h();
        if (verifierMinHeuresCycle())
            msgErreurMinHeuresCycle();
        return msgErreurs;
    }

    // --------------------------- Sauvegarde ------------------------------- //

    public JSONObject creerFichierDeSortie ()
            throws ParseException{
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
