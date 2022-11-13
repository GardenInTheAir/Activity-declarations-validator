/**
 * Cette classe fait la manipulation d'un fichier JSON en suivant les exigences du projet Sprint 1 et quelques exigences
 * du Sprint 2 du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 13 novembre 2022
 */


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


public class AnalyseurJson {

// ------------------------ Les variables et les constantes -----------------------

    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    public static final Date DATE_AVANT;
    static {
        try {
            DATE_AVANT = dateFormat.parse("2021-03-31");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
    public static final Date DATE_APRES;
    static {
        try {
            DATE_APRES = dateFormat.parse("2023-04-02");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
    String fichierEntrer;
    public static JSONObject jsonObj;
    public static final int HEURE_TRANSF_MAX = 7 ;
    public static final int HEURE_PRESENTA_PROJ_RECH_MAX = 23 ;
    public static final int HEURE_GRP_DISC_REDA_PROF_MAX = 17 ;
    public static final int HEURE_JOUR_MAX = 10;
    public static final int LONG_MIN_DESCREP = 20 ;
    public static final ArrayList<String> CATEGORIES_PRINCIPALES = new ArrayList<>(List.of("cours","atelier",
            "séminaire", "colloque", "conférence", "lecture dirigée"));
    public static final String CYCLE = "2021-2023";
    public static final ArrayList<String> CATEGORIES = new ArrayList<> (List.of("cours", "atelier", "séminaire",
            "colloque", "conférence", "lecture dirigée", "présentation", "groupe de discussion", "projet de recherche",
            "rédaction professionnelle"));
    public static final String MSG_ERR_HEURE_TRANS_NEGATIF = "Le nombre d'heures transferées du cycle précédent " +
            " est négatif. Il sera ignoré.";
    public static final String MSG_ERR_HEURE_TRANS_SUP_MAX = "Le nombre d'heures transferées du cycle précédent " +
            " est supérieur à 7. Seulement 7 heures seront comptabilisées.";
    public static ArrayList<Object> jsonObjet = new ArrayList<>();


    // ----------------------- Le constructeur ---------------------------------

    /**
     * le constructeur de la classe
     * @param fichierEntrer: le fichier JSON à analyser.
     */
    public AnalyseurJson(String fichierEntrer) {
        this.fichierEntrer = fichierEntrer;
        this.jsonObj = null ;
    }

    // -------------------------- La methode recuperer ---------------------- //

    /**
     * Cette méthode récupère les données d'un fichier JSON et les met dans un objet JSON.
     * @throws JSONException leve si un champ n'existe pas
     * @throws IOException leve s'il y a un erreur entree/sortie
     */
    public void recupererJson() throws JSONException,IOException {
        String stringJson = IOUtils.toString(new FileInputStream(this.fichierEntrer), "UTF-8");
        JSONObject jsonObj = (JSONObject) JSONSerializer.toJSON(stringJson);
        this.jsonObj = jsonObj;
    }


    // ----------------------- Les methodes de validations ------------------ //

    /**
     * cette methode verifier si le cycle est valide ou non.
     * @param cycle le cycle a valider
     * @return cycleValide: true si le cycle est valide et false sinon.
     */
    public static boolean validerCycle(String cycle) {
        boolean cycleValide = false;
        if (validerCycleExistent() && jsonObj.getString("cycle") != null && !jsonObj.getString("cycle").isEmpty()) {
            if ((jsonObj.getString("cycle").equals(cycle))) {
                cycleValide = true;
            }
        }
        return cycleValide;
    }


    /**
     * cette methode verifie si les heures transferees sont valides et return une heure valide.
     * @return nombreHeureTransf le nombre d'heures transferees max si les heures depassent le nombre permis.
     *      Sinon retourne le nombre d'heures tel quel.
     */
    public static int validerHeuresTransfere(){
        int nombreHeureTransf = 0;
        if (validerChampHeuresTrans() && (!jsonObj.getString("cycle").isEmpty()) && jsonObj.getString("cycle") != null) {
            nombreHeureTransf = (int) jsonObj.get("heures_transferees_du_cycle_precedent");
            if (nombreHeureTransf < 0) {
                nombreHeureTransf = 0;
            } else if (nombreHeureTransf > HEURE_TRANSF_MAX) {
                nombreHeureTransf = HEURE_TRANSF_MAX;
            }
        }
        return nombreHeureTransf ;
    }


    /**
     * Cette methode valide si la date donnee en parametre est valide et comprise entre dateAvant et dateApres.
     * @param dateString : la date a valide.
     * @param dateAvant : la date du debut du cycle.
     * @param dateApres : la date de la fin du cycle.
     * @return dat: true si la est valide et a l'interieur de l'interval du cycle, false sinon.
     * @throws ParseException leve si le parse du dateString en Date ne fonctionne pas.
     */
    public static boolean validerDate (String dateString, Date dateAvant, Date dateApres) throws ParseException{
        boolean dat = false;
        if (dateString != null) {
            Date date = dateFormat.parse(dateString);
            if (verifierDate(dateString) && date.before(dateApres) && date.after(dateAvant)) {
                dat = true;
            }
        }
        return dat ;
    }


    /**
     * cette methode verifie si une date est valide
     * @param date : la date à valider sous forme d'une chaine de caractere.
     * @return true si la date est valide, false sinon.
     */
    public static boolean verifierDate (String date) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        format.setLenient(false);
        try {
            if (date != null) {
                Date dat = format.parse(date);
            }
        } catch (ParseException e) {
            return false;
        }
        return true;
    }


    /**
     * la methode permet valider si une catogories proposee comme parametre est dans la liste.
     * @param liste : la liste qui contient les categories.
     * @param categ : une chaine de caractere qui represente une categorie.
     * @return isValide : true si categ existe dans la liste, false sinon.
     */
    public static boolean verifierCategoriesExiste(ArrayList<String> liste, String categ) {
        return liste.contains(categ);
    }


    /**
     * Cette methode verifie si le champ de heures_transferees_du_cycle_precedent existe ou non dans le fichier d'entre.
     * @return true si le champ existe, false sinon.
     */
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


    /**
     * Cette methode verifie si le champ ordre existe dans le fichier d'entre.
     * @return true si ce champs existe, false sinon.
     */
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
     * Cette methode verifie si le champ de numero_de_permis existe ou non dans le fichier d'entre.
     * @return true si le champ existe, false sinon.
     */
    public static boolean validerNumDePermisExist () {
        boolean champExiste = false;
        Iterator keys = jsonObj.keys();
        while( keys.hasNext() ) {
            String currentDynamicKey = ( String )keys.next();
            if ( currentDynamicKey.equals( "numero_de_permis" )) {
                champExiste = true;
            }
        }
        return champExiste;
    }


    /**
     * Cette methode verifie si le champ de cycle existe ou non dans le fichier d'entre.
     * @return true si le champ existe, false sinon.
     */
    public static boolean validerCycleExistent() {
        boolean champExiste = false;
        Iterator keys = jsonObj.keys();
        while( keys.hasNext() ) {
            String currentDynamicKey = ( String )keys.next();
            if ( currentDynamicKey.equals( "cycle" )) {
                champExiste = true;
            }
        }
        return champExiste;
    }


    /**
     * Cette methode verifie si le champ de activites existe ou non dans le fichier d'entre.
     * @return true si le champ existe, false sinon.
     */
    public static boolean validerActiviteExistent() {
        boolean champExiste = false;
        Iterator keys = jsonObj.keys();
        while( keys.hasNext() ) {
            String currentDynamicKey = ( String )keys.next();
            if ( currentDynamicKey.equals( "activites" )) {
                champExiste = true;
            }
        }
        return champExiste;
    }


    /**
     * cette methode permet de valider si l'heureMin est atteinte ou non.
     * @param heure : heure a tester.
     * @param heureMin : l'heure minimum a atteindre.
     * @return heureEstValide : true si heureMin a été atteindre, false sinon.
     */
    public static boolean validerHeureMinAtteinte (int heure, int heureMin) {
        boolean heureEstValide = true ;
        if( heure < heureMin ){
            heureEstValide = false;
        }
        return heureEstValide;
    }


    /**
     * cette methode verifie si la formation est complete.
     * @param heureCycleMin : le nombre d'heure minimum pour que le cycle soit valide.
     * @param heuresCumule : le nombre d'heure calcule pour le cycle.
     * @return estComplet true si le cycle est valide, false sinon.
     */
    public static boolean statusComplet (String cycle, int heureCycleMin, int heuresCumule) {
        boolean estComplet = false;
        if ( heuresCumule >= heureCycleMin && validerCycle(cycle)){
            estComplet = true;
        }
        return estComplet;
    }


    /**
     * Cette methode valide qu'un objet est un entier superieur strictement a 0.
     * @param objet a teste.
     * @return true si l'objet est un entier positive, false sinon.
     */
    public static boolean estEntierPositif (Object objet) {
        return (objet instanceof Integer) && ((int) objet > 0);
    }


    /**
     * Cette methode verifie si le fichier d'entre respecte le format exige.
     * @return true si le format respecte les exigences, false sinon.
     */
    public static boolean validerFormatEtExigencePsychoGeo () {
        boolean formatValide = false;
        if (!validerChampHeuresTrans())
            if (validerDescriptionActivites() && validerNumero_De_Permis() && validerTouteHeuresActivites()
                    && validerOrdre() && validerActiviteExistent() && validerCycleExistent() && validerNumDePermisExist())
                formatValide = true;
        return formatValide;
    }


    /**
     * cette methode verifie si toutes les activites ont des heures valides.
     * @return false si au moins une des heures n'est pas entier/positif, true sinon.
     */
    public static boolean validerTouteHeuresActivites () {
        boolean heureValide = true;
        if (validerActiviteExistent()) {
            JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
            for (Object arrayObj : jsonArray) {
                JSONObject activites = (JSONObject) arrayObj;
                if (!(estEntierPositif(activites.get("heures")))) {
                    heureValide = false;
                }
            }
        }
        return heureValide;
    }


    /**
     * Cette methode verifie si le numero de permis respecte le format exige.
     * @return true si le format est respecte, false sinon.
     */
    public static boolean validerNumero_De_Permis () {
        boolean numDePermisValide = false;
        if (validerNumDePermisExist() && (!(jsonObj.getString("numero_de_permis")).isEmpty())
                && (jsonObj.getString("numero_de_permis") != null)) {
            String numDePermi = jsonObj.getString("numero_de_permis");
            String numero = numDePermi.substring(1);
            if (numDePermi.length() == 5 && (numDePermi.charAt(0) == 'A' || numDePermi.charAt(0) == 'R' ||
                    numDePermi.charAt(0) == 'S' || numDePermi.charAt(0) == 'Z') && estChiffres(numero))
                numDePermisValide = true;
        }
        return numDePermisValide;
    }


    /**
     * Cette methode valide si une chaine de caractere contient que des chiffres.
     * @param str : la chaine de caractere a testé de type string.
     * @return true si la chaine est un entier, false sinon.
     */
    public static boolean estChiffres ( String str ) {
        return str.matches("[0-9]+");
    }


    /**
     * cette methode permet de verifier si l'heure entrée en paramètre est inférieure ou égale à l'heure maximum entrée
     * aussi en paramétre.
     * @param heure est l'heure à vérifier.
     * @param heureMax est l'heure maximum qu'on ne peut pas depasser.
     * @return heureValide si l'heure est supèrieur à l'heure max, il retourne l'heure max. Sinon retourne l'heure même.
     */
    public static int validerHeureMax(int heure, int heureMax) {
        int heureValide = 0;
        if( heure <= heureMax){
            heureValide = heure;
        }else{
            heureValide = heureMax ;
        }
        return heureValide;
    }


    /**
     * Cette methode verifie la longueur de toutes les descriptions des activites.
     * @return false si au moins une des description est moins de 20 caracteres, true sinon.
     */
    public static boolean validerDescriptionActivites () {
        boolean descriptionValide = true;
        if (validerActiviteExistent()) {
            JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
            for (Object arrayObj : jsonArray) {
                JSONObject activites = (JSONObject) arrayObj;
                String description = (String) activites.get("description");
                if (activites.get("description") != null && description.length() < LONG_MIN_DESCREP) {
                    descriptionValide = false;
                }
            }
        }
        return descriptionValide;
    }


    /**
     * Cette methode verifie la valeur des heures des activites.
     * @return true si au moins une des heures depasse le nombre d'heures permis par jour, false sinon.
     */
    public static boolean verifierHeuresSupA10 () {
        boolean estSupA10 = false;
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ((int)activites.get("heures") > HEURE_JOUR_MAX
                    && verifierCategoriesExiste(CATEGORIES,(String) activites.get("categorie"))) {
                estSupA10 = true;
            }
        }
        return estSupA10;
    }


    // ---------------------- methodes de calcules -------------------------- //


    /**
     * cette methode calcule le nombre d'heures totales du Cycle de formation.
     * @param dateApres la date de la fin du cycle (exclue)
     * @param dateAvant la date du debut du cycle (exclue)
     * @return heuresCycle le nombre totale d'heures realisees durant le cycle de formation.
     * @trows ParseException leve s'il y a un probleme de parsing
     */
    public static int calculerHeuresCycle(Date dateAvant, Date dateApres) throws ParseException {
        int heuresCycle = 0 ;
        heuresCycle = calculerHeuresPrincipales(dateAvant,dateApres)
                +  calculerHeuresRedactionProf(dateAvant, dateApres) + calculerHeuresPresentation(dateAvant, dateApres)
                + calculerHeuresGroupeDeDiscussion(dateAvant, dateApres) + calculerHeuresProjetDeRech(dateAvant,dateApres);

        return heuresCycle ;
    }


    /**
     * Méthode pour compter le nombre d'heures qui manque pour completer la formation.
     * @param cycle le cycle de formation
     * @param heureCycleMin le nombre d'heures minimum a atteindre
     * @param heuresDeChaqueCycle le nombre d'heures cumulees durant le cycle
     * @return heuresManquantes qui est le nombre d'heures à completer.
     */
    public static int heuresManquantes (String cycle, int heureCycleMin, int heuresDeChaqueCycle) {
        int heuresManquantes = 0;
        if (!statusComplet(cycle, heureCycleMin,heuresDeChaqueCycle)) {
            heuresManquantes = heureCycleMin - heuresDeChaqueCycle;
        }
        return heuresManquantes;
    }


    /**
     * Cette méthode permet de calculer les heures des activités dans la liste CATEGORIES_PRINCIPALES.
     * @param dateApres la date de la fin du cycle (exclue)
     * @param dateAvant la date du debut du cycle (exclue)
     * @return nbrHeures la somme des heures de chacune des activités en lui ajoutant le nombre d'heures transférées du
     *      cycle précédent.
     * @throws ParseException leve si le parsing echoue au niveau de la methode validerDate.
     */
    public static int calculerHeuresPrincipales(Date dateAvant, Date dateApres) throws ParseException {
        int nbrHeures = 0;
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            Object heures = activites.get("heures");
            String categoValide = (String) activites.get("categorie");
            if (verifierCategoriesExiste(CATEGORIES_PRINCIPALES, categoValide)
                    && validerDate((String) activites.get("date"), dateAvant, dateApres)) {
                nbrHeures += validerHeureMax((int)heures,HEURE_JOUR_MAX);
            }
        }
        nbrHeures = nbrHeures + validerHeuresTransfere();
        return nbrHeures;
    }


    /**
     * Cette methode valide si le nombre d'heures dans les categories principaux ont atteints le minimum
     * @param dateApres la date de la fin du cycle (exclue)
     * @param dateAvant la date du debut du cycle (exclue)
     * @return true si le minimum est atteint, false sinon
     * @throws ParseException leve s'il y a un probleme de parsing
     */
    public static boolean validerHeuresCycleArchi(Date dateAvant, Date dateApres) throws ParseException {
        return (calculerHeuresPrincipales(dateAvant,dateApres) >= HEURE_GRP_DISC_REDA_PROF_MAX);
    }


    /**
     * cette méthode calcule le nombre d'heure de l'activité groupe de discussion sans avoir dépassé 10 h par jour ni le
     * nombre d'heures maximum permis pour cette categorie.
     * @param dateApres la date de la fin du cycle (exclue)
     * @param dateAvant la date du debut du cycle (exclue)
     * @return nbrHeure la totalités des heures faite dans l'activitée groupe de discussion
     * @throws ParseException leve s'il y a un probleme de parsing
     */
    public static int calculerHeuresGroupeDeDiscussion(Date dateAvant,Date dateApres) throws ParseException{
        int nbrHeure = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (activites.get( "categorie" ) != null && ( activites.get( "categorie" )).equals( "groupe de discussion" )
                    && validerDate((String)activites.get("date"),dateAvant,dateApres))
                nbrHeure += validerHeureMax( (int)activites.get("heures"),HEURE_JOUR_MAX);
        }
        return validerHeureMax(nbrHeure,HEURE_GRP_DISC_REDA_PROF_MAX);
    }

    /**
     * cette méthode calcule le nombre d'heure de l'activité redaction professionnelle sans avoir dépassé 10 h par jour ni le
     * nombre d'heures maximum permis pour cette categorie.
     * @param dateApres la date de la fin du cycle (exclue)
     * @param dateAvant la date du debut du cycle (exclue)
     * @return nbrHeure la totalités des heures faite dans l'activitée redaction professionnelle
     * @throws ParseException leve s'il y a un probleme de parsing
     */
    public static int calculerHeuresRedactionProf(Date dateAvant, Date dateApres) throws ParseException {
        int nbrHeure = 0;
        JSONArray jsonArray = (JSONArray)AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if (activites.get( "categorie" ) != null && ((activites.get("categorie")).equals("rédaction professionnelle")
                    && validerDate((String)activites.get("date"),dateAvant, dateApres)))
                nbrHeure += validerHeureMax((int)activites.get("heures"),HEURE_JOUR_MAX);
        }
        return validerHeureMax(nbrHeure,HEURE_GRP_DISC_REDA_PROF_MAX);
    }

    /**
     * cette méthode calcule le nombre d'heure de l'activité presentation sans avoir dépassé 10 h par jour ni le
     * nombre d'heures maximum permis pour cette categorie.
     * @param dateApres la date de la fin du cycle (exclue)
     * @param dateAvant la date du debut du cycle (exclue)
     * @return nbrHeure la totalités des heures faite dans l'activitée presentation
     * @throws ParseException leve s'il y a un probleme de parsing
     */
    public static int calculerHeuresPresentation(Date dateAvant, Date dateApres) throws ParseException{
        int nbrHeure = 0;
        JSONArray jsonArray = (JSONArray)AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject)arrayObj;
            if (activites.get( "categorie" ) != null && (activites.get("categorie")).equals("présentation")
                    && validerDate((String)activites.get("date"),dateAvant,dateApres))
                nbrHeure += validerHeureMax((int)activites.get("heures"),HEURE_JOUR_MAX);
        }
        return validerHeureMax(nbrHeure,HEURE_PRESENTA_PROJ_RECH_MAX);
    }

    /**
     * cette méthode calcule le nombre d'heure de l'activité projet de recherche sans avoir dépassé 10 h par jour ni le
     * nombre d'heures maximum permis pour cette categorie.
     * @param dateApres la date de la fin du cycle (exclue)
     * @param dateAvant la date du debut du cycle (exclue)
     * @return nbrHeure la totalités des heures faite dans l'activitée projet de recherche
     * @throws ParseException leve s'il y a un probleme de parsing
     */
    public static int calculerHeuresProjetDeRech(Date dateAvant, Date dateApres) throws ParseException {
        int nbrHeure = 0;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = ( JSONObject ) arrayObj;
            if (activites.get( "categorie" ) != null && (activites.get("categorie")).equals("projet de recherche")
                    && validerDate((String)activites.get("date"),dateAvant,dateApres))
                nbrHeure += validerHeureMax((int)activites.get("heures"),HEURE_JOUR_MAX);
        }
        return validerHeureMax(nbrHeure,HEURE_PRESENTA_PROJ_RECH_MAX);
    }


    // ------------------------ methodes de stockages ----------------------- //


    /**
     * Méthode qui stock les activités non reconnues dans une liste de JSON Objects pour en avoir accées par la suite
     * pour compter les heures manquantes à acomplir et récupérer la description des activités non reconnues.
     * @param categorie la liste contenant les categories reconnues
     * @return activitesNonReconnues qui est une liste de JSON Objects des activités non reconnues.
     */
    public static ArrayList<JSONObject> recupererActiviteNonReconnues(ArrayList<String> categorie){
        ArrayList<JSONObject> activitesNonReconnues = new ArrayList<>();
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObject : jsonArray) {
            JSONObject type = (JSONObject) arrayObject;
            if (((JSONObject) arrayObject).get("categorie") != null && !categorie.contains((String) type.get("categorie")) ){
                activitesNonReconnues.add(type);
            }
        }
        return activitesNonReconnues;
    }


    /**
     * methode pour recuperer l'ordre en question.
     * @return l'ordre en question recupere du fichier d'entre.
     */
    public static String recupererOrdre() {
        if (validerOrdre())
            return jsonObj.getString("ordre");
        else
            return "null";
    }


    //------------------ Metodes pour messages d'erreurs ---------------------//


    /**
     * Cette methode retourne un message d'erreur pour les activites qui depassent 10 heures par jour.
     * @param msgErreurs la liste stockant tous les messages d'erreurs.
     * @param dateAvant la date de debut du cycle.
     * @param dateApres la date de fin du cycle.
     * @throws ParseException leve si le parsing au niveau de validerDate ne fonctionne pas.
     */
    public static void msgErreurMax10hParJour (ArrayList<Object> msgErreurs, Date dateAvant, Date dateApres) throws ParseException {
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ( (int)activites.get("heures") > HEURE_JOUR_MAX
                    && verifierCategoriesExiste(CATEGORIES,(String) activites.get("categorie"))
                    && validerDate((String)activites.get("date"),dateAvant,dateApres)) {
                msgErreurs.add("L'activité " + activites.get("description") + " compte plus que 10 heures durant la "
                        + "journée. Seulement 10 heures seront comptabilisées.");
            }
        }
    }


    /**
     * Méthode qui retourne un message d'erreur s'il manque des heures pour completer le cycle.
     * @param cycle : le cycle en question.
     * @param heureCycleMin : le nombre d'heure minimum pour compléter un cycle.
     * @param heuresDeChaqueCycle : le nombre d'heure totale accumuler.
     * @return msgErreur heuresDeChaqueCycle est inferieur à heureCycleMin.
     */
    public static String msgErreurHeuresManquantes (String cycle, int heureCycleMin, int heuresDeChaqueCycle ) {
        String msgErreur = null;
        if ( heuresManquantes(cycle,heureCycleMin,heuresDeChaqueCycle) > 0 ) {
            msgErreur = "Il manque " + heuresManquantes(cycle,heureCycleMin,heuresDeChaqueCycle) +
                    " heures de formation pour compléter le cycle.";
        }
        return msgErreur;
    }

    /**
     * Méthode qui retourne un message d'erreur si le nombre d'heures transférées ne sont pas entre 0 et 7 heures.
     * @return msgErreur si le nombre d'heures transférées n'est pas valide.
     */
    public static String msgErreurHeuresTransferees() {
        String msgErreur = null;
        if (validerChampHeuresTrans()) {
            int nombreHeuresTrans = (int) jsonObj.get("heures_transferees_du_cycle_precedent");
            if (nombreHeuresTrans < 0) {
                msgErreur = MSG_ERR_HEURE_TRANS_NEGATIF;
            } else if (nombreHeuresTrans > HEURE_TRANSF_MAX) {
                msgErreur = MSG_ERR_HEURE_TRANS_SUP_MAX;
            }
        }
        return msgErreur;
    }

    /**
     * Méthode qui retourne une message d'erreur si le nombre d'heures des activités de la liste CATEGORIES_PRINCIPALES
     * est moins de 17 heures.
     * @param dateAvant la date de debut du cycle.
     * @param dateApres la date de fin du cycle.
     * @return msgErreur si le nombre d'heures n'est pas valide.
     * @throws ParseException leve si le parsing echoue au niveau de la methode calculerHeuresPrincipales.
     */
    public static String msgErreurCategoPrincip(Date dateAvant, Date dateApres) throws ParseException {
        String msgErreur = null;
        if (calculerHeuresPrincipales(dateAvant,dateApres) < HEURE_GRP_DISC_REDA_PROF_MAX) {
            msgErreur = "Le nombre d'heures déclarées dans les categories " + CATEGORIES_PRINCIPALES + " est de "
                    + calculerHeuresPrincipales(dateAvant,dateApres) + ". Il faut avoir au moins 17 heures dans ces catégories.";
        }
        return msgErreur;
    }


    /**
     * C'est une méthode qui extrait les activités dont la date est non valide.
     * @param dateAvant la date de debut du cycle.
     * @param dateApres la date de fin du cycle.
     * @return activitesAvecDateNonValide qui est une liste des activitées non valides.
     * @throws ParseException leve si le parsing au niveau de validerDate ne fonctionne pas
     */
    public static ArrayList<Object> extraireDate(Date dateAvant, Date dateApres) throws ParseException {
        String dat = "";
        ArrayList<Object> activitesAvecDateNonValide = new ArrayList<>();
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            dat = (String) activites.get("date");
            if (dat != null && !(validerDate(dat, dateAvant, dateApres))
                    && verifierCategoriesExiste(CATEGORIES,(String) activites.get("categorie"))) {
                activitesAvecDateNonValide.add(activites.get("description") + " ne sera pas calculer car elle " +
                        "est complete a l'exterieur de l'interval ou la date est invalide.");
            }
        }
        return activitesAvecDateNonValide;
    }


    /**
     * Cette methode affiche un message d'erreur pour les activitees non reconnu.
     * @param categorie la liste contenant les categories reconnues.
     * @return activitesNonReconnues liste indiquant les activites non reconnues.
     */
    public static ArrayList<Object> msgErreurActivitesNonReconnues (ArrayList<String> categorie) {
        ArrayList<Object> activitesNonReconnues = new ArrayList<>();
        ArrayList<JSONObject> jsonArray = recupererActiviteNonReconnues(categorie);
        for (JSONObject arrayObject : jsonArray) {
            if (!jsonArray.isEmpty()) {
                activitesNonReconnues.add("L'activité " + arrayObject.get("categorie") + " dont la description est : "
                        + arrayObject.get("description") + " est dans une catégorie non reconnue. Elle sera ignorée.");
            }
        }
        return activitesNonReconnues;
    }


    /**
     * Cette methode regroupe tous les messages d'erreurs dans une Arraylist d'Objects.
     * @param cycle     le cycle sujet aux validations.
     * @param dateAvant la date du debut du cycle en question.
     * @param dateApres la date de la fin du cycle en question.
     * @throws ParseException leve si le parsing echoue au niveau de la methode extraireDate ou msgErreurActivitesNonReconnues.
     */
    public static void ensembleDeMsgErreurs(String cycle, Date dateAvant, Date dateApres) throws  ParseException {
        if (!extraireDate(dateAvant,dateApres).isEmpty()) {
            jsonObjet.addAll(extraireDate(dateAvant,dateApres));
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
        if (msgErreurHeuresManquantes(cycle,Architecte.HEURE_CYCLE_MIN_ARCH,calculerHeuresCycle(dateAvant,dateApres)) != null) {
            jsonObjet.add(msgErreurHeuresManquantes(cycle,Architecte.HEURE_CYCLE_MIN_ARCH,calculerHeuresCycle(dateAvant,dateApres)));
        }
        if (verifierHeuresSupA10()){
            msgErreurMax10hParJour(jsonObjet,dateAvant,dateApres);
        }
    }


    /**
     * Méthode qui regroupe tous les messages d'erreurs dans une liste.
     * @param cycle le cycle en question.
     * @param dateAvant la date de debut du cycle.
     * @param dateApres la date de fin du cycle.
     * @return jsonObjet la liste contenant tous les messages d'erreurs.
     * @throws ParseException leve si le parsing echoue au niveau de la methode ensembleDeMsgErreurs.
     */
    public static ArrayList<Object> msgErreurs(String cycle, Date dateAvant, Date dateApres) throws ParseException {
        if (!validerCycle(cycle)) {
            jsonObjet.add("Cycle non valide.");
        } else {
            ensembleDeMsgErreurs(cycle,dateAvant, dateApres);
        }
        return jsonObjet ;
    }


    /**
     * Cette methode cree un fichier json quand le format du fichier json d'entree n'est pas respecte.
     * @return fichierSortie un JSON object contenant l'etat du cycle et le message d'erreur correspendant
     * @throws ParseException leve si le parsing echoue
     */
    public JSONObject creerFichierSortieOrdreInvalide () throws ParseException {
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", false);
        fichierSortie.put("erreurs", "Le format du fichier et/ou les exigences des champs ne sont pas respectés !");
        return fichierSortie;
    }

    /**
     * Methode pour rediriger notre sortie (le status et les erreurs) dans un fichier JSON.
     * @param filePath le chemin du fichier de sortie
     * @param jsonObject le JSON object cree
     * @throws IOException leve s'il y a un probleme d'entree/sortie
     */
    public static void sauvegarder(JSONObject jsonObject,String filePath) throws IOException {
        FileWriter writer = new FileWriter (filePath);
        writer.write(jsonObject.toString(2));
        writer.flush();
        writer.close();
    }

}


