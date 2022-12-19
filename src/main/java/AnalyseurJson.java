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
    private static JSONObject jsonObj;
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

    public static JSONObject getJsonObj() {
        return jsonObj;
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
        if (validerChampGeneralExiste("cycle") && jsonObj.getString("cycle") != null && !jsonObj.getString("cycle").isEmpty()) {
            if ((jsonObj.getString("cycle").equals(cycle))) {
                cycleValide = true;
            }
        }
        return cycleValide;
    }

    /**
     * Cette methode verifie si le champ ordre existe dans le fichier d'entre.
     * @return true si ce champs existe, false sinon.
     */
    public static boolean validerOrdre() {
        boolean ordreValide = false;
        if (validerChampGeneralExiste("ordre") && jsonObj.getString("ordre") != null){
            String ordre = jsonObj.getString("ordre");
            ordreValide = (ordre.equals("Géologues")) || (ordre.equals("Podiatres"))
                    || (ordre.equals("Architectes")) || (ordre.equals("Psychologues"));
        }
        return ordreValide;
    }

    /**
     *
     * @return
     */
    public static boolean validerNomEtPrenom() {

        return  validerChampGeneralExiste("nom") && (jsonObj.getString("nom") != null) &&
                validerChampGeneralExiste("prenom") && (jsonObj.getString("prenom") != null) &&
                validerFormatChaine(jsonObj.getString("nom"), "[A-Za-z]+") &&
                validerFormatChaine(jsonObj.getString("prenom"), "[A-Za-z]+");
    }

    /**
     *
     * @return
     */
    public static boolean toutChampExiste(){

        return validerNomEtPrenom() && validerChampGeneralExiste ("activites") &&
                validerChampActiviteExiste ("description") && validerChampActiviteExiste ("categorie")
                && validerChampActiviteExiste ("heures") && validerChampActiviteExiste ("date")
                && validerSexe() && validerOrdre();
    }

    /**
     * Cette methode verifie si le fichier d'entre respecte le format exige.
     * @return true si le format respecte les exigences, false sinon.
     */
    public static boolean validerFormatEtExigence() {
        return toutChampExiste() && validerDescriptionActivites() && validerTouteHeuresActivites();
    }

    /**
     * cette methode verifie si les heures transferees est superieur ou egale a 0
     * @return true si positif,false sinon.
     */
    public static boolean heuresTransfereValide(){

        boolean champ = false;
        if (validerChampGeneralExiste("heures_transferees_du_cycle_precedent") &&
                (int)jsonObj.get("heures_transferees_du_cycle_precedent") >= 0)
            champ = true;

        return champ;
    }


    /**
     * cette methode verifie si les heures transferees
     * sont valides et return une heure valide.
     * @return nombreHeureTransf le nombre d'heures
     * transferees max si les heures depassent le nombre permis.
     * Sinon retourne le nombre d'heures tel quel.
     */
    public static int validerHeuresTransfere() {
        int nombreHeureTransf = 0;
        if (heuresTransfereValide()) {
            nombreHeureTransf = (int) jsonObj.get("heures_transferees_du_cycle_precedent");
        }
        return validerHeureMax(nombreHeureTransf,HEURE_TRANSF_MAX) ;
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
     * Cette methode valide si le champs sexe prend les valeurs 0,1 ou 2
     * @return sexeValide
     */
    public static boolean validerSexe(){
        boolean sexeValide = false;
        if(validerChampGeneralExiste("sexe") &&jsonObj.get ("sexe") instanceof Integer && ((int)jsonObj.get("sexe") == 0
                || (int)jsonObj.get("sexe") == 1  || (int)jsonObj.get("sexe") == 2)){
            sexeValide = true ;
        }

        return sexeValide;
    }

    /**
     *
     * @return
     */
    public static String retournerGenre(){
        String genre = " ";
        if((int)jsonObj.get("sexe") == 0) {
            genre ="Inconnu";
        }else if((int)jsonObj.get("sexe") == 1) {
            genre ="Homme";
        }else if((int)jsonObj.get("sexe") == 2)
            genre ="Femme";

        return genre ;
    }

    /**
     * cette methode recupere tous les dates sans repetition dans le fichier json
     * @return
     */
    public static ArrayList<String> recupererTousLesDate () {

        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        ArrayList<String> listeDates = new ArrayList<>();
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            String date = (String) activites.get("date");
            if ( !listeDates.contains(date)) {
                listeDates.add(date);
            }

        }
        return listeDates;
    }

    /**
     * cette methode retourne une nouvelle liste de la classe DateCategoHeure
     * @param date
     * @param categorie
     * @param heure
     * @return new DateCategoHeure<>(date,categorie,heure)
     */
    public static DateCategoHeure <String,String ,Integer> stockerDateCategEtHeure(String date, String categorie, int heure) {
        return new DateCategoHeure<>(date,categorie,heure);
    }

    /**
     * cette methode returne une liste de categories, dates et heures qui sont admise pour le calcule des heures
     * et elle reduit l'heure de la deuxiemme gategorie qui est dans la meme date
     * @return isteDateCategEtHeurePrise
     */
    public static  ArrayList<DateCategoHeure>  categoPrise(){
        ArrayList<DateCategoHeure> listeDateCategEtHeurePrise = new ArrayList<>();
        ArrayList<String> listeDates = recupererTousLesDate();
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        int i = 0;
        int somme = 0 ;

        while (i < listeDates.size()) {
            String date = listeDates.get(i);
            for (Object arrayObj : jsonArray) {
                JSONObject activites = (JSONObject) arrayObj;
                if( validerChampActiviteExiste("categorie") && validerChampActiviteExiste("date") &&
                        validerChampActiviteExiste("heures")) {
                    String catego = (String) activites.get("categorie");
                    if ((activites.get("date")).equals(date) && somme <= 10) {

                        somme += (int) activites.get("heures");

                        if (verifierCategoriesExiste(CATEGORIES, catego)) {
                            if (somme <= 10) {
                                listeDateCategEtHeurePrise.add(stockerDateCategEtHeure((String) activites.get("date"),
                                        catego, (int) activites.get("heures")));
                            } else {
                                listeDateCategEtHeurePrise.add(stockerDateCategEtHeure((String) activites.get("date"),
                                        catego, ((int) activites.get("heures") - somme % 10)));
                            }
                        }
                    }
                    somme = validerHeureMax(somme, 10);
                }
            }
            somme = 0;
            i++;
        }

        return  listeDateCategEtHeurePrise;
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
     * Cette methode verifie si un champ  existe ou non dans le fichier d'entre.
     * @param champ : le champ qu'on veut verifier son existance
     * @return true si le champ existe, false sinon.
     */
    public static boolean validerChampGeneralExiste (String champ) {
        boolean champExiste = false;
        Iterator keys = jsonObj.keys();
        while (keys.hasNext()) {
            String currentDynamicKey = (String) keys.next();
            if (currentDynamicKey.equals(champ)) {
                champExiste = true;
            }
        }
        return champExiste;
    }

    /**
     *
     * @param champ
     * @return
     */
    public static boolean validerChampActiviteExiste (String champ) {
        boolean champExiste = false;
        ArrayList<Boolean> resultatChamp = new ArrayList<>();
        if (validerChampGeneralExiste("activites")) {
            JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
            for (Object arrayObj : jsonArray) {
                JSONObject activites = (JSONObject) arrayObj;
                Iterator keys = activites.keys();
                while (keys.hasNext()) {
                    String currentDynamicKey = (String) keys.next();
                    if ( currentDynamicKey.equals(champ) ) {
                        champExiste = true;
                        resultatChamp.add(champExiste);
                        break;
                    } else champExiste = false;
                }
            }
            if (resultatChamp.size() != jsonArray.size())
                champExiste = false;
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
     * Cette methode verifie si le fichier d'entree respecte le format exige.
     * @return true si le format respecte les exigences, false sinon.
     */
    public static boolean validerFormatEtExigencePsychoGeo () {
        boolean formatValide = false;
        if (!validerChampGeneralExiste("heures_transferees_du_cycle_precedent"))
            if (validerDescriptionActivites() && Psychologue.validernumPermisPsy() && validerTouteHeuresActivites()
                    && validerChampGeneralExiste("ordre") && validerChampGeneralExiste("activites") &&
                    validerChampGeneralExiste("cycle")
                    && validerChampGeneralExiste("numero_de_permis") && validerChampGeneralExiste("prenom")
                    && validerChampGeneralExiste("nom") && validerChampGeneralExiste("sexe"))
                formatValide = true;
        return formatValide;
    }


    /**
     * cette methode verifie si toutes les activites ont des heures valides.
     * @return false si au moins une des heures n'est pas entier/positif, true sinon.
     */
    public static boolean validerTouteHeuresActivites () {
        boolean heureValide = true;
        if (validerChampGeneralExiste("activites")) {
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
     *
     * @param numDePermis
     * @param str
     * @return
     */
    public static boolean validerFormatChaine(String numDePermis, String str ) {

        return numDePermis.matches(str);
    }

    /**
     *
     * @param str
     * @return
     */
    public static boolean validerNumero_De_Permis(String str) {
        boolean numDePermisValide = false;
        if (validerChampGeneralExiste("numero_de_permis") && (!(jsonObj.getString("numero_de_permis")).isEmpty())
                && (jsonObj.getString("numero_de_permis") != null)) {
            if (validerFormatChaine( jsonObj.getString("numero_de_permis"), str ))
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
        if (validerChampGeneralExiste("activites")) {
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
     * cette methode calcule le nombre d`heure pour chaque categories qui existe dans le fichier json
     * @param liste
     * @param categorie : la categorie donnee en parametre
     * @return somme : l`heure total de cette categorie
     */
    public static int calculerNbrHeurDansListe (ArrayList <DateCategoHeure>liste, String categorie){
        int somme = 0;
        for (DateCategoHeure element : liste) {
            if (element.getCategorie().equals(categorie) && (int)element.getHeure() != 0){
                somme += (int)element.getHeure();
            }
        }
        return somme;
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie cours
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsCours () {
        return calculerNbrHeurDansListe (categoPrise(), "cours");
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie atelier
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsAtelier() {
        return calculerNbrHeurDansListe (categoPrise(), "atelier");
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie seminaire
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsSeminaire () {
        return calculerNbrHeurDansListe (categoPrise(), "séminaire");
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie colloque
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsColloque () {
        return calculerNbrHeurDansListe (categoPrise(), "colloque");
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie conference
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsConference () {
        return calculerNbrHeurDansListe (categoPrise(), "conférence");
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie lecture dirigee
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsLecturDirigee () {
        return calculerNbrHeurDansListe (categoPrise(), "lecture dirigée");
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie presentation
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsPresentation () {
        return calculerNbrHeurDansListe (categoPrise(), "présentation");
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie groupe de discussion
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsGroupeDeDiscussion () {
        return calculerNbrHeurDansListe (categoPrise(), "groupe de discussion");
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie projet de recherche
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsProjetDeRecherche () {
        return calculerNbrHeurDansListe (categoPrise(), "projet de recherche");
    }

    /**
     * cette methode calcule le nombre d'heure de la categorie redaction professionnelle
     * @return le nombre d'heures
     */
    public static int calculerNbrHrsRedactionProfessionnelle () {
        return calculerNbrHeurDansListe (categoPrise(), "rédaction professionnelle");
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
     * @return nbrHeures la somme des heures de chacune des activités en lui ajoutant le nombre d'heures transférées du
     *      cycle précédent.
     */
    public static int calculerHeuresPrincipales() {
        int nbrHeures = 0;
        ArrayList<DateCategoHeure> liste = categoPrise();
        for (DateCategoHeure element : liste) {
            if (verifierCategoriesExiste(CATEGORIES_PRINCIPALES, (String) element.getCategorie())) {
                nbrHeures += (int)element.getHeure();
            }
        }
        nbrHeures = nbrHeures + validerHeuresTransfere();
        return nbrHeures;
    }


    /**
     * Cette methode valide si le nombre d'heures dans les categories principaux ont atteints le minimum
     * @return true si le minimum est atteint, false sinon
     */
    public static boolean validerHeuresCycleArchi()  {
        return (calculerHeuresPrincipales() >= HEURE_GRP_DISC_REDA_PROF_MAX);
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
        if (validerChampGeneralExiste("ordre"))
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
        if (validerChampGeneralExiste("heures_transferees_du_cycle_precedent")) {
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
        if (calculerHeuresPrincipales() < HEURE_GRP_DISC_REDA_PROF_MAX) {
            msgErreur = "Le nombre d'heures déclarées dans les categories " + CATEGORIES_PRINCIPALES + " est de "
                    + calculerHeuresPrincipales() + ". Il faut avoir au moins 17 heures dans ces catégories.";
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
        if (msgErreurHeuresManquantes(cycle,Architecte.HEURE_CYCLE_MIN_ARCH,Architecte.calculeTotaleCycleArch()) != null) {
            jsonObjet.add(msgErreurHeuresManquantes(cycle,Architecte.HEURE_CYCLE_MIN_ARCH,Architecte.calculeTotaleCycleArch()));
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



