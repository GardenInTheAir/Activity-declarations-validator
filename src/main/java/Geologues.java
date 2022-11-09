import net.sf.json.JSONArray;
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
    public static final int MAX_HEURES_PAR_ACTIVITE_PAR_JOUR = 10;
    public static final Date DATE_AVANT_GEO;

    static {
        try {
            DATE_AVANT_GEO = dateFormat.parse( "2019-05-31" );
        } catch (ParseException e) {
            throw new RuntimeException("Erreur : La format du date est invalide veuillez verifier du format ISO 8601 (AAAA-MM-JJ).");
        }
    }

    public static final Date DATE_APRES_GEO;

    static {
        try {
            DATE_APRES_GEO = dateFormat.parse( "2022-06-02" );
        } catch (ParseException e) {
            throw new RuntimeException("Erreur : La format du date est invalide veuillez verifier du format ISO 8601 (AAAA-MM-JJ).");
        }
    }

    private final String CYCLE = "2019-2022";

    private final int HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE = 10 ;
    private final int HEURE_ACTIVITE_MAX_PRESENTATION = 23 ;
    private final int HEURE_COURS_MIN = 22 ;
    private final int HEURE_CYCLE_MIN = 55 ;
    private final int HEURE_PROJET_DE_RECHERCHE_MIN = 3 ;
    private final int HEURE_GROUPE_DE_DISCUSSION_MIN = 1 ;
    private final int HEURE_GROUPE_DE_REDACTION_PROF_MIN = 17 ;
    ArrayList<Object> jsonObjet = new ArrayList<>();
    public static ArrayList<Object> msgErreurs = new ArrayList<>();
    public static final ArrayList<String> CATEGORIES_17H_MIN = new ArrayList<> (List.of( "atelier",
            "seminaire", "colloque", "conference", "lecture dirigee" ));


    public Geologues() {
    }
    //----------------------------methodes de calcules---------------

    public int calculerHeuresCours() throws ParseException{
        int nbrHeures = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (AnalyseurJson.estEntierPositif(activites.get("heures")) && ((String)activites.get("categorie")).equals("cours")
                    && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_GEO,DATE_APRES_GEO))
                    nbrHeures += AnalyseurJson.validerHeureMax((int)activites.get("heures"),HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE);
        }
        return nbrHeures;
    }
    public int calculerHeuresProjetDeRech() throws ParseException{
        int nbrHeure = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = ( JSONObject ) arrayObj;
            if (AnalyseurJson.estEntierPositif(activites.get("heures")) && ((String)activites.get("categorie")).equals
                    ("projet de recherche") && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_GEO,DATE_APRES_GEO))
                    nbrHeure += AnalyseurJson.validerHeureMax((int)activites.get("heures"),HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE);
            }
        return nbrHeure;
    }
    public int calculerHeuresGroupeDeDiscussion() throws ParseException{
        int nbrHeure = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (AnalyseurJson.estEntierPositif(activites.get("heures")) && (( String ) activites.get( "categorie" ))
                    .equals( "groupe de discussion" ) && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_GEO,DATE_APRES_GEO))
                    nbrHeure += AnalyseurJson.validerHeureMax( (int)activites.get("heures"),HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE);
        }
        return nbrHeure;
    }
    public int calculerHeuresPresentation() throws ParseException{
        int nbrHeure = 0;
        JSONArray jsonArray = (JSONArray)AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject)arrayObj;
            if (AnalyseurJson.estEntierPositif(activites.get("heures")) && ((String)activites.get("categorie"))
                    .equals("presentation") && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_GEO,DATE_APRES_GEO))
                    nbrHeure += AnalyseurJson.validerHeureMax((int)activites.get("heures"),HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE);
        }
        return AnalyseurJson.validerHeureMax(nbrHeure ,HEURE_ACTIVITE_MAX_PRESENTATION);
    }
    public int calculerHeuresRedactionProf() throws ParseException{
        int nbrHeure = 0;
        JSONArray jsonArray = (JSONArray)AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (AnalyseurJson.estEntierPositif(activites.get("heures")) && ((String)activites.get("categorie"))
                    .equals("redaction professionnelle") && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_GEO,DATE_APRES_GEO))
                    nbrHeure += AnalyseurJson.validerHeureMax((int)activites.get("heures"),HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE);
            }
        return AnalyseurJson.validerHeureMax(nbrHeure ,HEURE_GROUPE_DE_REDACTION_PROF_MIN);
    }
    public int calculerHeuresListeMin17() throws ParseException{
        int nbrHeure = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (AnalyseurJson.estEntierPositif(activites.get("heures")) && AnalyseurJson.verifierCategoriesExiste
                    (CATEGORIES_17H_MIN,(String) activites.get("categorie")) && AnalyseurJson.validerDate
                    ((String)activites.get("date"),DATE_AVANT_GEO,DATE_APRES_GEO))
                nbrHeure = nbrHeure + AnalyseurJson.validerHeureMax((int)activites.get("heures"),HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE);
        }
        return nbrHeure;
    }
    public int calculerTotalHeuresCycle() throws ParseException {
        return calculerHeuresCours() + calculerHeuresListeMin17 () + calculerHeuresProjetDeRech() +
                calculerHeuresGroupeDeDiscussion() + calculerHeuresPresentation() + calculerHeuresRedactionProf() ;
    }

    //----------------------------methodes de validation ----------------------------//

    public static boolean verifierHeuresSupA10() {
        boolean estSupA10 = false;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ((int)activites.get("heures") > MAX_HEURES_PAR_ACTIVITE_PAR_JOUR &&
                    AnalyseurJson.verifierCategoriesExiste(AnalyseurJson.CATEGORIES, (String) activites.get("categorie"))) {
                estSupA10 = true;
            }
        }
        return estSupA10;
    }


    public boolean verifierMinHeuresCours() throws ParseException {
        return AnalyseurJson.validerHeureMinAtteinte(calculerHeuresCours(),HEURE_COURS_MIN);
    }
    public boolean verifierMinHrsProjetDeRech() throws ParseException {
        return AnalyseurJson.validerHeureMinAtteinte(calculerHeuresProjetDeRech(),HEURE_PROJET_DE_RECHERCHE_MIN);
    }
    public boolean verifierMinHrsGroupeDeDiscussion() throws ParseException {
        return AnalyseurJson.validerHeureMinAtteinte(calculerHeuresGroupeDeDiscussion(),HEURE_GROUPE_DE_DISCUSSION_MIN);
    }

    public boolean verifierMinHeuresCategories17h() throws ParseException {
        return AnalyseurJson.validerHeureMinAtteinte( calculerHeuresListeMin17(),HEURE_GROUPE_DE_REDACTION_PROF_MIN);
    }


    public boolean verifierMinHeuresCycle() throws ParseException {
        return AnalyseurJson.validerHeureMinAtteinte(calculerTotalHeuresCycle(), HEURE_CYCLE_MIN);
    }
// pourquoi?
    public boolean statusCompletGeo () throws ParseException {
        return AnalyseurJson.validerFormatEtExigencePsychoGeo()
                && AnalyseurJson.validerCycle(CYCLE) && verifierMinHeuresCycle();
    }

    //----------------------------------------methodes d'affichage-------------

    public static String msgErreurMax10hParJour() throws ParseException {
        String err = "";
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ( (int)activites.get("heures") > MAX_HEURES_PAR_ACTIVITE_PAR_JOUR && AnalyseurJson.validerDate((String)activites.get("date"),DATE_AVANT_GEO,DATE_APRES_GEO)) {
                err = "L'activité " + activites.get("categorie") +" dont la description est "+ activites.get("description") + " compte plus que 10 heures durant la journée. Seulement 10 heures seront comptabilisées.";
                msgErreurs.add(err);
            }
        }
        return err;
    }
    /**
     * Méthode qui retourne un message d'erreur si le nombre d'heures
     * des activités de la liste CATEGORIES_PRINCIPALES est moins de 17 heures.
     * @return msgErreur si le nombre d'heures n'est pas valide.
     * @throws ParseException
     */
    public String msgErreurCategoCours() throws ParseException {
        String err ="";
        if (!AnalyseurJson.validerHeureMinAtteinte(calculerHeuresCours(), HEURE_COURS_MIN)) {
            err += "Le nombre d'heures déclarées dans la categorie cours est de " + calculerHeuresCours() +
                    ". Il faut avoir au moins 22 heures dans cette catégorie.";
            msgErreurs.add (err);
        }
        return err;
    }
    public String msgErreurCategoProjetDeRech () throws ParseException {
        String err = "";
        if ( !AnalyseurJson.validerHeureMinAtteinte (calculerHeuresProjetDeRech(), HEURE_PROJET_DE_RECHERCHE_MIN) ) {
            err += "Le nombre d'heures déclarées dans la categorie projet de recherche est de " + calculerHeuresProjetDeRech() +
                    ". Il faut avoir au moins 3 heures dans cette categorie.";
            msgErreurs.add(err);
        }
        return err;
    }
    public String msgErreurCategoGroupeDeDiscussion() throws ParseException {
        String err = "";
        if ( !AnalyseurJson.validerHeureMinAtteinte (calculerHeuresGroupeDeDiscussion(), HEURE_GROUPE_DE_DISCUSSION_MIN) ) {
            err += "Le nombre d'heures déclarées dans la categorie groupe de discussion est de " + calculerHeuresGroupeDeDiscussion() +
                    ". Il faut avoir au moins une heure dans cette categorie.";
            msgErreurs.add(err);
        }
        return err;
    }
    public String msgErreurMinHeuresCategories17h () throws ParseException {
        String err = "";
        if (!verifierMinHeuresCategories17h()) {
            err += "Le nombre d'heures déclarees dans les categories " + CATEGORIES_17H_MIN + " ont un total de "
                    + calculerHeuresListeMin17() + " heures. Il faut avoir au moins 17 heures Dans toutes cettes categories.";
            msgErreurs.add(err);
        }
        return err;
    }
    public String msgErreurMinHeuresCycle() throws ParseException {
        String err = "";
        if (!verifierMinHeuresCycle()) {
            err += "Le minimum de 55 heures par cycle n'est pas atteint. " + AnalyseurJson.heuresManquantes
                    (HEURE_CYCLE_MIN, calculerTotalHeuresCycle()) + " heures vous restent pour que votre cycle soit complet et valide.";
            msgErreurs.add(err);
        }
        return err;
    }
    public ArrayList<Object> msgErreurGlobal() throws ParseException {
        if (! AnalyseurJson.validerFormatEtExigencePsychoGeo())
            msgErreurs.add("Le format du fichier et/ou les exigences des champs ne sont pas respectés.");
        else  {
            if (!statusCompletGeo()) msgErreurs.add("Le cycle entrer est invalide ");
        if (!AnalyseurJson.extraireDate(DATE_AVANT_GEO, DATE_APRES_GEO).isEmpty())
            msgErreurs.addAll(AnalyseurJson.extraireDate(DATE_AVANT_GEO, DATE_APRES_GEO));
        if ( verifierHeuresSupA10())  msgErreurMax10hParJour();
        if ( !verifierMinHeuresCours())  msgErreurCategoCours();
        if ( !verifierMinHrsGroupeDeDiscussion())  msgErreurCategoGroupeDeDiscussion();
        if ( !verifierMinHrsProjetDeRech()) msgErreurCategoProjetDeRech();
        if (!verifierMinHeuresCategories17h())  msgErreurMinHeuresCategories17h();
        if (! verifierMinHeuresCycle())  msgErreurMinHeuresCycle();}
        return msgErreurs;
    }
    // --------------------------- Sauvegarde ------------------------------- //

    public JSONObject creerFichierDeSortie () throws ParseException, IOException {
        ArrayList<Object> obj = msgErreurGlobal();
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", statusCompletGeo());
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
