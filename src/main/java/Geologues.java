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
    public final Date DATE_AVANT_GEO = dateFormat.parse( "2019-05-31" );
    public final Date DATE_APRES_GEO = dateFormat.parse( "2022-06-02" );
    private final String CYCLE = "2019-2022";

    private final int HEURE_ACTIVITE_MAX_DANS_UNE_JOURNNEE = 10 ;
    private final int HEURE_ACTIVITE_MAX_PRESENTATION = 23 ;
    private final int HEURE_COURS_MIN = 22 ;
    private final int HEURE_PROJET_DE_RECHERCHE_MIN = 3 ;
    private final int HEURE_GROUPE_DE_DISCUSSION_MIN = 1 ;
    private final int HEURE_GROUPE_DE_REDACTION_PROF_MIN = 17 ;
    ArrayList<Object> jsonObjet = new ArrayList<>();
    public static final ArrayList<String> CATEGORIES_17H_MIN = new ArrayList<> (List.of( "atelier",
            "seminaire", "colloque", "conference", "lecture dirigee" ));


    public Geologues() throws ParseException {
    }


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
        return nbrHeure;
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
        return nbrHeure;
    }
    public int calculerHeuresListeMin17 () throws ParseException{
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
    //----------------------------------------message d'affichage-------------
    /**
     * Méthode qui retourne un message d'erreur si le nombre d'heures
     * des activités de la liste CATEGORIES_PRINCIPALES est moins de 17 heures.
     * @return msgErreur si le nombre d'heures n'est pas valide.
     * @throws ParseException
     */
    public String msgErreurCategoCours () throws ParseException, ProjetException, IOException {
        String msgErreur = "";
        if (!AnalyseurJson.validerHeureMinAtteinte(calculerHeuresCours(), HEURE_COURS_MIN)) {
            msgErreur = "Le nombre d'heures déclarées dans la categories cours est de " + calculerHeuresCours() +
                    ". Il faut avoir au moins 22 heures dans cette catégorie.";
        }
        return msgErreur;
    }
    public String msgErreurCategoProjetDeRech () throws ParseException {
        String msgErreur = "";
        if ( !AnalyseurJson.validerHeureMinAtteinte (calculerHeuresProjetDeRech(), HEURE_PROJET_DE_RECHERCHE_MIN) ) {
            msgErreur = "Le nombre d'heures déclarées dans la categories cours est de " + calculerHeuresProjetDeRech() +
                    ". Il faut avoir au moins 3 heures dans cette catégorie.";
        }
        return msgErreur;
    }
    public String msgErreurCategoGroupeDeDiscussion() throws ParseException {
        String msgErreur = "";
        if ( !AnalyseurJson.validerHeureMinAtteinte (calculerHeuresGroupeDeDiscussion(), HEURE_GROUPE_DE_DISCUSSION_MIN) ) {
            msgErreur = "Le nombre d'heures déclarées dans la categories cours est de " + calculerHeuresGroupeDeDiscussion() +
                    ". Il faut avoir au moins une heure dans cette catégorie.";
        }
        return msgErreur;
    }
    public ArrayList<Object> msgErreurs () throws  ParseException,ProjetException {
        if (!AnalyseurJson.validerCycle(CYCLE)) {
            jsonObjet.add("Cycle non valide.");
        } else {
            if (!AnalyseurJson.extraireDate(DATE_AVANT_GEO,DATE_APRES_GEO).isEmpty()) {
                jsonObjet.addAll(AnalyseurJson.extraireDate(DATE_AVANT_GEO,DATE_APRES_GEO));
            }
            if( !AnalyseurJson.msgErreurHeureInvalide().isEmpty()) {
                jsonObjet.addAll(AnalyseurJson.msgErreurHeureInvalide());
            }
            if (!AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES).isEmpty()) {
                jsonObjet.addAll(AnalyseurJson.msgErreurActivitesNonReconnues(AnalyseurJson.CATEGORIES));
            }
            if (AnalyseurJson.msgErreurCategoPrincip( calculerHeuresCours(), HEURE_COURS_MIN, "cours" ) != null) {
                jsonObjet.add(AnalyseurJson.msgErreurCategoPrincip ( calculerHeuresCours(), HEURE_COURS_MIN, "cours" ) );
            }
            if (AnalyseurJson.msgErreurCategoPrincip( calculerHeuresProjetDeRech(), HEURE_PROJET_DE_RECHERCHE_MIN, "projet de recherche" ) != null) {
                jsonObjet.add(AnalyseurJson.msgErreurCategoPrincip ( calculerHeuresProjetDeRech(), HEURE_PROJET_DE_RECHERCHE_MIN, "projet de recherche" ) );
            }
            if (AnalyseurJson.msgErreurCategoPrincip( calculerHeuresGroupeDeDiscussion(), HEURE_GROUPE_DE_DISCUSSION_MIN, "groupe de discussion" ) != null) {
                jsonObjet.add(AnalyseurJson.msgErreurCategoPrincip ( calculerHeuresProjetDeRech(), HEURE_PROJET_DE_RECHERCHE_MIN, "groupe de discussion" ) );
            }

        }
        return jsonObjet ;
    }

}
