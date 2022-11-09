import net.sf.json.JSONArray;
import net.sf.json.JSONException;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.apache.commons.io.IOUtils;

import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;


/**
 * Cette classe fait la manipulation d'un fichier JSON en suivant les exigences
 * du projet Sprint 1 du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 9 octobre 2022
 */
public class AnalyseurJson {

// ------------------------ Les variables et les constantes -----------------------

    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    public final Date DATE_AVANT = dateFormat.parse("2019-05-31");
    public final Date DATE_APRES = dateFormat.parse("2022-06-02");
    public String fichierEntrer;
    public static JSONObject jsonObj;
    public final int HEURE_TRANSF_MAX = 7 ;
    public static final int HEURE_PRESENTA_PROJ_RECH_MAX = 23 ;
    public static final int HEURE_GRP_DISC_REDA_PROF_MAX = 17 ;
    private final int HEURE_CYCLE_MIN = 40 ;
    public static final int HEURE_JOUR_MAX = 10;
    public static final String PSYCHO_CYCLE = "2021-2023";
    public final ArrayList<String> CATEGORIES_PRINCIPALES = new ArrayList<>(List.of("cours","atelier",
            "seminaire", "colloque", "conference", "lecture dirigee"));
    public static final ArrayList<String> CATEGORIES_23H = new ArrayList<>(List.of("presentation", "projet de recherche"));
    public static final ArrayList<String> CATEGORIES_17H = new ArrayList<>(List.of("groupe de discussion",
            "redaction professionnelle"));
    public final String CYCLE = "2021-2023";
    public static final ArrayList<String> CATEGORIES = new ArrayList<> (List.of("cours", "atelier",
            "seminaire", "colloque", "conference", "lecture dirigee", "presentation",
            "groupe de discussion", "projet de recherche", "redaction professionnelle"));
    public final String MSG_ERR_HEURE_TRANS_NEGATIF = "Le nombre d'heures transferées du cycle précédent " +
            " est négatif. Il sera ignoré.";
    public final String MSG_ERR_HEURE_TRANS_SUP_MAX = "Le nombre d'heures transferées du cycle précédent " +
            " est supérieur à 7. Seulement 7 heures seront comptabilisées.";
    public static ArrayList<String> msgErreurs = new ArrayList<> ();
    ArrayList<Object> jsonObjet = new ArrayList<>();

    // ----------------------- Le constructeur ---------------------------------

    /**
     * le constructeur de la classe
     * @param fichierEntrer: le fichier JSON à analyser.
     * @throws ParseException
     */
    public AnalyseurJson ( String fichierEntrer ) throws ParseException {
        this.fichierEntrer = fichierEntrer;
        this.jsonObj = null;
    }
    // ------------------------------------- La methode recuperer --------------------------------------

    /**
     * Cette méthode récupère les données d'un fichier JSON et les met dans un objet JSON.
     * @throws JSONException
     * @throws IOException
     */
    public void recupererJson() throws JSONException,IOException {
        String stringJson = IOUtils.toString(new FileInputStream(this.fichierEntrer), "UTF-8");
        JSONObject jsonObj = (JSONObject) JSONSerializer.toJSON(stringJson);
        this.jsonObj = jsonObj;
    }
    //-----------------------Les methodes de validations----------------------

    /**
     * cette methode verifier si le cycle est valide ou non
     * @param cycle : le cycle à valider sous forme d'une chaine de caractere
     * @return cycleValide : true si le cycle est valide et false sinon
     */
    public static boolean validerCycle (String cycle) {
        boolean cycleValide = true;
        String estCycle =  jsonObj.getString( "cycle" );
        if ( !cycle.equals (estCycle) )  {
            cycleValide = false;
        }
        return cycleValide;
    }
   /**
     * cette methode verifier si le cycle est valide ou non
     * @return cycleValide:true si le cycle est valide et false sinon
     */
    public boolean validerCycle() {
        boolean cycleValide = true;
        String estCycle =  jsonObj.getString("cycle");
        if (!CYCLE.equals(estCycle)) {
            cycleValide = false;
        }
        return cycleValide;
    }
    /**
     * cette methode verifie si les heures transferees sont valide
     * et return une heure valide
     * @return nombreHeureTransf
     */
    public int validerHeuresTransfere(){
        int nombreHeureTransf = (int) jsonObj.get("heures_transferees_du_cycle_precedent") ;
        if( nombreHeureTransf < 0 ){
            nombreHeureTransf = 0 ;
        }else if ( nombreHeureTransf > HEURE_TRANSF_MAX){
            nombreHeureTransf = HEURE_TRANSF_MAX;
        }
        return nombreHeureTransf ;
    }

    /**
     * Cette methode valide si une date entrer en parametre est valide et compris entre dateAvant et dateApres
     * @param dateString: la date a valide sous forme de chaine de caractere
     * @param dateAvant : la date qui doit etre la borne inferieur de type Date
     * @param dateApres: la date qui doit etre la borne superieur de type Date
     * @return dat: true si la date est valide, false sinon
     * @throws ParseException
     */
    public static boolean validerDate( String dateString, Date dateAvant, Date dateApres ) throws ParseException{

        boolean dat = false;
        Date date = dateFormat.parse( dateString );
        if (verifierDate (dateString) && (date.before(dateApres) && date.after(dateAvant))){
            dat = true;
        }
        return dat ;
    }

    /**
     * cette methode verifie si une date est valide
     * @param date : la date à valider sous forme d'une chaine de caractere
     * @return true si la date est vallide false sinon
     */
    public static boolean verifierDate ( String date ) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        format.setLenient( false );
        try {
            Date dat = format.parse( date );
        } catch ( ParseException e ) {
            return false;
        }
        return true;
    }

    /**
     * La methode permet de valider si la liste contient une catogories entrer en parametre.
     * @param categ : la categorie a valider s'il existe dans la liste de type String
     * @param liste : une liste de String
     * @return isValide : true si categ existe dans liste, false sinon.
     */
    public static boolean verifierCategoriesExiste ( ArrayList<String> liste, String categ ){

        boolean estValide = liste.contains( categ );
        return estValide;
    }
    /**
     *  cette methode verifie et affiche si la formation est complet.
     * @return estComplet
     * @throws ParseException
     */
    public boolean statusComplet (int heureCycleMin,Date dateAvant, Date dateApres) throws ParseException{
        boolean estComplet = false;
        if (calculerHeuresCycle(dateAvant,dateApres) >= heureCycleMin && validerCycle()){
            estComplet = true;
        }
        return estComplet;
    }
    public static boolean validerChampHeuresTrans() {
        boolean champExiste = false;
        Iterator keys = jsonObj.keys();
        while( keys.hasNext() ) {
            String currentDynamicKey = ( String )keys.next();
            if ( currentDynamicKey.equals( "heures_transferees_du_cycle_precedent" )) {
                champExiste = true;
            }
        }
        return champExiste;
    }
    public static boolean validerOrdre() {
        boolean champExiste = false;
        Iterator keys = jsonObj.keys();
        while( keys.hasNext() ) {
            String currentDynamicKey = ( String )keys.next();
            if ( currentDynamicKey.equals( "ordre" )) {
                champExiste = true;
            }
        }
        return champExiste;
    }

    /**
     * cette methode permet de valider si l'heureMin est atteinte ou non
     * @param heure : heure de type int
     * @param heureMin : l'heure minimum a atteindre
     * @return heureEstValide : true si heureMin a été atteindre, false sinon
     */
    public static boolean validerHeureMinAtteinte (int heure, int heureMin) {
        boolean heureEstValide = true ;
        if( heure < heureMin ){
            heureEstValide = false;
        }
        return heureEstValide;
    }
    /**
     *  cette methode verifie si la formation est complete.
     * @param heureCycleMin : le nombre d'heure minimum pour que le cycle soit valide de type int
     * @param heuresCumule : le nombre d'heur de chaque cycle
     * @return estComplet true si le cycle est valide, false sinon
     * @throws ParseException
     */
    public static boolean statusComplet (int heureCycleMin, int heuresCumule) {
        boolean estComplet = false;
        if ( heuresCumule >= heureCycleMin ){
            estComplet = true;
        }
        return estComplet;
    }

    /**
     * Cette methode valide si un objet est un entier superieur strictement à 0
     * @param objet : l'objet a testéde type Object
     * @return: true si l'Objet est un entier positive strictement, false sinon
     */
    public static boolean estEntierPositif ( Object objet ) {

        return objet instanceof Integer && ( int ) objet > 0;
    }

    /**
     *
     * @return
     */

    public static boolean validerFormatEtExigencePsychoGeo() {
        boolean formaValide = false;
        if (!validerChampHeuresTrans()){
            if ( validerDescriptionActivites() && validerNumero_De_Permis() && validerTouteHeuresActivites() && validerOrdre()) {
                formaValide =  true;
            }
        }
        return formaValide;
    }

    //n'est pas utilisé

    /**
     *
     * @return
     */
    public static boolean statusCompletPsycho() {
        return validerFormatEtExigencePsychoGeo() && validerCycle( PSYCHO_CYCLE );
    }

    /**
     *
     * @return
     */

    public static boolean validerTouteHeuresActivites() {
        boolean heureValide = true;
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            int heures = (int) activites.get("heures");
            if (!(estEntierPositif(heures))) {
                heureValide = false;
            }
        }
        return heureValide;
    }
    /**
     * cette methode permet de valider si le numero de permis est valide commence par un caractère et suivie de 4 chiffre
     * @return numDePermisValide si le numero de permis est valide, false sinon
     */

    public static boolean validerNumero_De_Permis() throws NumberFormatException {
        boolean numDePermisValide = false;
        String numDePermi =  jsonObj.getString( "numero_de_permis" );
        String numero = numDePermi.substring( 1 );
        if ( numDePermi.length() == 5 && ( numDePermi.charAt(0) == 'A' || numDePermi.charAt(0) == 'R' ||
                numDePermi.charAt(0) == 'S' || numDePermi.charAt(0) == 'Z' ) && estChiffres( numero ) ) {
            numDePermisValide = true;
        }
        return numDePermisValide;
    }
    /**
     * Cette methode valide si une chaine de caractere contient que des chiffres
     * @param str : la chaine de caractere a testé de type Object
     * @return: true si l'Objet est un entier, false sinon
     */
    public static boolean estChiffres ( String str ) {

        return  str.matches("[0-9]+");
    }
    /**
     * cette methode permet de verifier si l'heure entrée en paramètre est
     * inférieure ou égale à l'heure maximum entrée aussi en paramétre.
     * @param heure : est l'heure à vérifier.
     * @param heureMax : est l'heure maximum qu'on va tester avec.
     * @return heureValide egale à heureMax si l'heure est supèrieur à l'heureMax, heure sinon
     */
    public static int validerHeureMax (int heure, int heureMax) {
        int heureValide = 0;
        if( heure <= heureMax ){
            heureValide = heure;
        }
        else{
            heureValide = heureMax ;
        }
        return heureValide;
    }
    public static boolean validerDescriptionActivites() {
        boolean descriptionValide = true;
        JSONArray jsonArray = ( JSONArray ) jsonObj.get( "activites" );
        for ( Object arrayObj : jsonArray ) {
            JSONObject activites = ( JSONObject ) arrayObj;
            if ((((String)activites.get( "description" )).length() < 20) &&
                    verifierCategoriesExiste(CATEGORIES, ((String)activites.get("categorie"))))
                descriptionValide = false;
        }

        return descriptionValide;
    }
    //-------------------------------------Les methodes de calcules---------------------------
    /**
     * cette methode calcule l'heure totale de Cycle de formation
     * @return heuresCycle
     */
    public int calculerHeuresCycle(Date dateAvant, Date dateApres) throws ParseException {
        int heuresCycle = 0 ;
        heuresCycle = calculerHeuresActivitesSecondaires(dateAvant,dateApres) +
                calculerHeuresPrincipales(dateAvant,dateApres);

        return heuresCycle ;
    }
    /**
     *Méthode pour compter le nombre d'heures dans les activités non reconnues qui manque pour completer la formation.
     *@return heuresManquantes qui est le nombre d'heures à completer
     *@throws ParseException
     */
    public static int heuresManquantes (int heureCycleMin, int heuresDeChaqueCycle) {
        int heuresManquantes = 0;
        if ( !statusComplet( heureCycleMin, heuresDeChaqueCycle ) ) {
            heuresManquantes = heureCycleMin - heuresDeChaqueCycle;
        }
        return heuresManquantes;
    }
    /**
     * Cette méthode permet de calculer les heures des activités dans la liste
     * CATEGORIES_PRINCIPALES.
     * @return nbrHeures la somme des heures de chacune des activités en lui
     *      ajoutant le nombre d'heures transférées du cycle précédent.
     * @throws ParseException
     */
    public int calculerHeuresPrincipales (Date dateAvant, Date dateApres) throws ParseException{
        int nbrHeures = 0;
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            Object heures = activites.get("heures");
            if (estEntierPositif(heures)) {
                String categoValide = (String) activites.get("categorie");
                if (verifierCategoriesExiste(CATEGORIES_PRINCIPALES, categoValide)  &&
                        validerDate((String) activites.get("date"), dateAvant, dateApres)) {
                    nbrHeures = nbrHeures + validerHeureMax((int)heures,HEURE_JOUR_MAX);
                }
            }
        }
        nbrHeures = nbrHeures + validerHeuresTransfere();
        return nbrHeures;
    }
    /**
     * cette méthode permet de calculer les heures des activitées dans les
     * listes CATEGORIES_23H et CATEGORIES_17H.
     * @return nbrHeure le nombre d'heures des activités dans les listes
     *      CATEGORIES_23H et CATEGORIES_17H.
     * @throws ParseException
     */
    public static int calculerHeuresActivitesSecondaires(Date dateAvant, Date dateApres) throws ParseException{
        int nbrHeure = 0 ;
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            Object heures =  activites.get("heures");
            int heurePermise = validerHeureMax((int)heures,HEURE_JOUR_MAX);
            if (estEntierPositif(heures) && validerDate((String) activites.get("date"),dateAvant,dateApres)) {
                String categoValide = (String) activites.get("categorie");
                if (verifierCategoriesExiste(CATEGORIES_23H, categoValide)) {
                    nbrHeure = nbrHeure + validerHeureMax(heurePermise, HEURE_PRESENTA_PROJ_RECH_MAX);
                } else if (verifierCategoriesExiste(CATEGORIES_17H, categoValide)) {
                    nbrHeure = nbrHeure + validerHeureMax(heurePermise, HEURE_GRP_DISC_REDA_PROF_MAX);
                }
            }
        }
        return nbrHeure ;
    }
    /**
     *Méthode pour compter le nombre d'heures dans les activités non reconnues qui manque pour completer la formation.
     *@return heuresManquantes qui est le nombre d'heures à completer
     *@throws ParseException
     */
    public int heuresManquantes (int heureCycleMin,Date dateAvant, Date dateApres) throws ParseException {
        int heuresManquantes = 0;
        if (!statusComplet(heureCycleMin,dateAvant, dateApres)) {
            heuresManquantes = heureCycleMin - calculerHeuresCycle(dateAvant,dateApres);
        }
        return heuresManquantes;
    }


    //-----------------------Les methodes de stockages--------------------

// duplication et pas utilise
    /**
     *Méthode qui stock les activités non reconnues dans une liste de JSON Objects pour en avoir accées par la suite pour
     *compter les heures manquantes à acomplir et récupérer la description des activités non reconnues.
     *@return activitesNonReconnues qui est une liste de JSON Objects des activités non reconnue
     */
    public ArrayList<JSONObject> recupererActiviteNonReconnues ( ArrayList<String> categorie ){
        ArrayList<JSONObject> activitesNonReconnues = new ArrayList<>();
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObject : jsonArray) {
            JSONObject type = (JSONObject) arrayObject;
            if ( !categorie.contains((String) type.get("categorie")) ){
                activitesNonReconnues.add(type);
            }
        }
        return activitesNonReconnues;
    }
    /**
     *Méthode qui stock les activités non reconnues dans une liste de JSON Objects pour en avoir accées par la suite pour
     *compter les heures manquantes à acomplir et récupérer la description des activités non reconnues.
     *@return activitesNonReconnues qui est une liste de JSON Objects des activités non reconnue
     */
    public static ArrayList<JSONObject> recupererActiviteNonReconnues() {
        ArrayList<JSONObject> activitesNonReconnues = new ArrayList<>();
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObject : jsonArray) {
            JSONObject type = (JSONObject) arrayObject;
            if ( !CATEGORIES.contains((String) type.get("categorie")) )
                activitesNonReconnues.add(type);
        }
        return activitesNonReconnues;
    }
    /**
     * methode pour recuperer l'ordre en question.
     * @return l'ordre en question recupere du fichier d'entre.
     */
    public static String recupererOrdre() {

        return jsonObj.getString("ordre");
    }

       //------------------------------ Metodes pour l'affichage des messages d'erreurs -----------------------


    /**
     * cette methode retourne un message d'erreur si l'heure de l'activite n'est pas un entier
     * @return activitesHeureNonValide
     */
    public ArrayList<String> msgErreurDescriptionInvalide() {
        ArrayList<String>activitesDescrptionInValide = new ArrayList<>();
        JSONArray jsonArray = ( JSONArray ) jsonObj.get( "activites" );
        for ( Object arrayObj : jsonArray ) {
            JSONObject activites = ( JSONObject ) arrayObj;
            if ((( String ) activites.get( "description" )).length() < 20 &&
                    verifierCategoriesExiste(CATEGORIES, ((String)activites.get("categorie"))))
                activitesDescrptionInValide.add("La description de la categorie dont la description est : " +
                        ( String ) activites.get( "description" ) + " est non valide,l'activitée est ignorée");
        }
        return activitesDescrptionInValide;
    }
    /**
     * Méthode qui retourne un message d'erreur s'il manque des heures pour
     * valider la formation.
     * @return msgErreur s'il reste des heures à compléter.
     * @throws ParseException
     */
    public String msgErreurHeuresManquantes (int heureCycleMin,Date dateAvant, Date dateApres) throws ParseException {
        String msgErreur = null;
        if (heuresManquantes(heureCycleMin,dateAvant, dateApres) != 0) {
            msgErreur = "Il manque " + heuresManquantes(heureCycleMin,dateAvant,dateApres) +
                    " heures de formation pour compléter le cycle.";
        }
        return msgErreur;
    }
    // duplication et pas utilise

   /**
     * Méthode qui retourne un message d'erreur s'il manque des heures pour valider une activité.
     * @param heureCycleMin : le nombre d'heure minimum pour compléter un cycle
     * @param heuresDeChaqueCycle : le nombre d'heure totale accumuler
     * @return msgErreur heuresDeChaqueCycle est inferieur à heureCycleMin.
     * @throws ParseException
     */
    public String msgErreurHeuresManquantes ( int heureCycleMin, int heuresDeChaqueCycle ){
        String msgErreur = null;
        if ( heuresManquantes( heureCycleMin, heuresDeChaqueCycle) != 0 ) {
            msgErreur = "Il manque " + heuresManquantes( heureCycleMin, heuresDeChaqueCycle) +
                    " heures de formation pour compléter le cycle.";
        }
        return msgErreur;
    }
    /**
     * Méthode qui retourne une message d'erreur si le nombre d'heures
     * transférées ne sont pas entre 0 et 7 heures.
     * @return msgErreur si le nombre d'heures transférées n'est pas valide.
     */
    public String msgErreurHeuresTransferees() {
        String msgErreur = null;
        int nombreHeuresTrans = (int) jsonObj.get("heures_transferees_du_cycle_precedent");
        if (nombreHeuresTrans < 0) {
            msgErreur = MSG_ERR_HEURE_TRANS_NEGATIF;
        } else if (nombreHeuresTrans > HEURE_TRANSF_MAX) {
            msgErreur = MSG_ERR_HEURE_TRANS_SUP_MAX;
        }
        return msgErreur;
    }
    /**
     * Méthode qui retourne une message d'erreur si le nombre d'heures
     * des activités de la liste CATEGORIES_PRINCIPALES est moins de 17 heures.
     * @return msgErreur si le nombre d'heures n'est pas valide.
     * @throws ParseException
     */
    public String msgErreurCategoPrincip (Date dateAvant, Date dateApres) throws ParseException {
        String msgErreur = null;
        if (calculerHeuresPrincipales(dateAvant,dateApres) < HEURE_GRP_DISC_REDA_PROF_MAX) {
            msgErreur = "Le nombre d'heures déclarées dans les categories " + CATEGORIES_PRINCIPALES
                    + " est de " + calculerHeuresPrincipales(dateAvant,dateApres) +
                    ". Il faut avoir au moins 17 heures dans ces catégories.";
        }
        return msgErreur;
    }
    //duplication et pas utilise
    /**
     * Méthode qui retourne un message d'erreur si le nombre d'heures d'une activité est moins au nombre d'heur minimum.
     * @param heurDuCoursCumule : le nombre d'heure cumulé dans une activité
     * @param heursMin : le nombre d'heur minimum
     * @param cours : le nom d'activite volue
     * @return msgErreur si heurDuCoursCumule est inferieur à heursMin.
     * @throws ParseException
     */
    public static String msgErreurCategoPrincip(int heurDuCoursCumule, int heursMin, String cours) throws ParseException {
        String msgErreur = null;
        if (heurDuCoursCumule < heursMin) {
            msgErreur = "Le nombre d'heures déclarées dans les categories " + cours
                    + " est de " + heurDuCoursCumule + ". Il faut avoir au moins " +  heursMin + " heures dans ces catégories.";
        }
        return msgErreur;
    }

    /**
     * C'est une méthode qui extrait les activités oû leurs date est non valide.
     * @return activitesAvecDateNonValide une liste qui contient des messages d'erreur pour signaler
     * descriptions qui ne seront pas compter.
     * @throws ParseException
     */
    public static ArrayList<Object> extraireDate (Date dateAvant, Date dateApres) throws ParseException {
        ArrayList<Object> activitesAvecDateNonValide = new ArrayList<>();
        JSONArray jsonArray = ( JSONArray ) jsonObj.get( "activites" );
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject ) arrayObj;
            String dat = ( String ) activites.get( "date" );
            if (!(validerDate(dat, dateAvant, dateApres)) && verifierCategoriesExiste(CATEGORIES, ((String)activites.get("categorie")))) {
                activitesAvecDateNonValide.add(((String)activites.get("categorie")) + "ne sera pas calculer car " +
                        "elle est complete a l'exterieur de l'interval ou bien contient date invalide");
            }
        }
        return activitesAvecDateNonValide;
    }

    /**
     * Cette methode affiche un message d'erreur pour les activitees non reconnu.
     * @return activitesNonReconnues liste indiqunt les activités non reconnues
     */
    public static ArrayList<String> msgErreurActivitesNonReconnues ( ArrayList<String> categorie ){
        ArrayList<String> activitesNonReconnues = new ArrayList<>();
        ArrayList<JSONObject> jsonArray = recupererActiviteNonReconnues();
        for (JSONObject arrayObject : jsonArray) {
            if ( !jsonArray.isEmpty() ) {
                activitesNonReconnues.add( "L'activité " + arrayObject.get( "categorie" ) + " dont la description est : "
                        + arrayObject.get( "description" ) + " est dans une catégorie non reconnue. Elle sera ignorée." );
            }
        }
        return activitesNonReconnues;
    }

    /**
     * cette methode retourne un message d'erreur si l'heure de l'activite n'est pas un entier
     * @return activitesHeureNonValide
     */
    public ArrayList<String> msgErreurHeureInvalide() {
        ArrayList<String>activitesHeureNonValide = new ArrayList<>();
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObject : jsonArray) {
            JSONObject type = (JSONObject) arrayObject;
            if ( !estEntierPositif(type.get("heures")) && verifierCategoriesExiste(CATEGORIES, ((String)type.get("categorie"))))
                activitesHeureNonValide.add("L'heure de la categorie dont la description est : " +
                        type.get("description") + " est non valide,l'activitée est ignorée");
        }
        return activitesHeureNonValide;
    }
    //est ce qu'on peut decouper cette methodes par exemple la rendre void et faire le depot dans l'arrayliste
    // de Json object et j'ai deplace cette liste en haut pour avoir moins de 10 lignes?


    public ArrayList<Object> ensembleDeMsgErreurs(int heureCycleMin,Date dateAvant,Date dateApres)
            throws  ParseException,ProjetException {

        if (!extraireDate(dateAvant,dateApres).isEmpty()) {
            jsonObjet.addAll(extraireDate(dateAvant,dateApres));
        }

        if( !msgErreurHeureInvalide().isEmpty()) {
            jsonObjet.addAll(msgErreurHeureInvalide());
        }
        if (msgErreurHeuresTransferees() != null) {
            jsonObjet.add(msgErreurHeuresTransferees());
        }
        if (!msgErreurActivitesNonReconnues(CATEGORIES).isEmpty()) {
            jsonObjet.addAll(msgErreurActivitesNonReconnues(CATEGORIES));
        }
        if (msgErreurCategoPrincip(dateAvant,dateApres) != null) {
            jsonObjet.add(msgErreurCategoPrincip(dateAvant,dateApres));
        }
        if (msgErreurHeuresManquantes(heureCycleMin,dateAvant,dateApres) != null) {
            jsonObjet.add(msgErreurHeuresManquantes(heureCycleMin,dateAvant,dateApres));
        }
        if(msgErreurDescriptionInvalide().isEmpty()){
            jsonObjet.addAll(msgErreurDescriptionInvalide());
        }
        return jsonObjet;
    }
    //pas utilise
    /**
     * Cette methode cree un nouveaux fichier json
     * @return fichierSortie: un nouveau fichier json
     * @throws ParseException
     * @throws IOException
     */
    public JSONObject creationDeFichierDeSortie(int heureCycleMin,Date dateAvant,Date dateApres) throws ProjetException,
            ParseException{
        ArrayList<Object> obj = msgErreurs ( heureCycleMin,dateAvant,dateApres);
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet",statusComplet(heureCycleMin,dateAvant,dateApres));
        fichierSortie.put("erreurs",obj);

        return fichierSortie;
    }

    /**
     * Méthode qui regroupe tous les messages d'erreurs dans une liste.
     * @return jsonObj la liste contenant tous les messages d'erreurs.
     * @throws ParseException
     */
    public ArrayList<Object> msgErreurs (int heureCycleMin,Date dateAvant,Date dateApres) throws  ParseException,
            ProjetException {
        ArrayList<Object> jsonObjet = new ArrayList<>();
        if (!validerCycle()) {
            jsonObjet.add("Cycle non valide.");
        } else {
            jsonObjet.addAll(ensembleDeMsgErreurs( heureCycleMin,dateAvant, dateApres));

        }
        return jsonObjet ;
    }

    /**
     * Cette methode cree un nouveaux fichier json
     * @return fichierSortie: un nouveau fichier json
     * @throws ParseException
     * @throws IOException
     *//*
    public JSONObject creationDeFichierDeSortie(int heureCycleMin,Date dateAvant,Date dateApres)
            throws ProjetException, ParseException,IOException{
        ArrayList<Object> obj = msgErreurs ( heureCycleMin,dateAvant,dateApres);
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet",statusComplet(heureCycleMin,dateAvant,dateApres));
        fichierSortie.put("erreurs",obj);

        return fichierSortie;
    }*/

    //pas utilise
    /**
     *Méthode pour rediriger notre sortie (le status et les erreurs) dans un fichier JSON.
     * @throws IOException
     * @throws ParseException
     */
    public void sauvegarder(JSONObject jsonObject,String filePath) throws IOException {

        FileWriter writer = new FileWriter (filePath);
        writer.write(jsonObject.toString(2));
        writer.flush();
        writer.close();
    }


}


