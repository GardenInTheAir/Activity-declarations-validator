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

/*
 * Cette classe fait la manipulation d'un fichier JSON en
 * suivant les exigences du projet Sprint 2 du cours INF2050.
 * @author : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 9 octobre 2022
 */
public class AnalyseurJson {

// ------------------ Les variables et les constantes -----------------

   public static final SimpleDateFormat DATE_FORMAT
           = new SimpleDateFormat("yyyy-MM-dd");
    private static final int LONG_MIN_DESCREP = 21;
    private String fichierEntrer;
    public static JSONObject jsonObj;
    public static final int HEURE_TRANSF_MAX = 7;
    public static final int HEURE_PRESENTA_PROJ_RECH_MAX = 23;
    public static final int HEURE_GRP_DISC_REDA_PROF_MAX = 17;
    public static final int HEURE_JOUR_MAX = 10;
    public static final ArrayList<String> CATEGORIES_PRINCIPALES =
            new ArrayList<>(List.of("cours", "atelier", "séminaire",
                    "colloque", "conférence", "lecture dirigée"));

    public static final String CYCLE = "2021-2023";
    public static final ArrayList<String> CATEGORIES = new ArrayList<>(
            List.of("cours", "atelier", "séminaire", "colloque", "conférence",
                    "lecture dirigée", "présentation", "groupe de discussion",
                    "projet de recherche", "rédaction professionnelle"));
    public static final String MSG_ERR_HEURE_TRANS_NEGATIF =
            "Le nombre d'heures transferées du cycle précédent "
                    + " est négatif. Il sera ignoré.";
    public static final String MSG_ERR_HEURE_TRANS_SUP_MAX =
            "Le nombre d'heures transferées du cycle précédent"
                    + " est supérieur à 7. Seulement 7 "
                    + "heures seront comptabilisées.";
    public static ArrayList<Object> jsonObjet = new ArrayList<>();



    // ----------------------- Le constructeur ---------------------------------

    /**
     * le constructeur de la classe.
     * @param fichierEntrer: le fichier JSON à analyser.
     */
    public AnalyseurJson(final String fichierEntrer) throws ParseException {
        this.fichierEntrer = fichierEntrer;
        this.jsonObj = null;
    }

    // -------------------------- La methode recuperer ---------------------- //

    /**
     * Cette méthode récupère les données d'un fichier
     * JSON et les met dans un objet JSON.
     * @throws JSONException
     * @throws IOException
     */
    public void recupererJson() throws JSONException, IOException {
        String stringJson = IOUtils.toString(new FileInputStream(
                this.fichierEntrer), "UTF-8");
        JSONObject jsonObj = (JSONObject) JSONSerializer.toJSON(stringJson);
        this.jsonObj = jsonObj;
    }


    // ----------------------- Les methodes de validations ------------------ //

    /**
     * cette methode verifier si le cycle est valide ou non.
     * @param cycle : le cycle en question.
     * @return cycleValide: true si le cycle est valide et false sinon.
     */
    public static boolean validerCycle(final String cycle) {
        boolean cycleValide = false;
        if (validerChampGeneralExiste ("cycle") && jsonObj.getString("cycle") != null) {
            String cycl = jsonObj.getString("cycle");
            cycleValide = cycl.equals(cycle);
        }
        return cycleValide;
    }

    /**
     * Cette methode valide si le champs sexe prend les valeurs 0,1 ou 2
     * @return sexeValide
     */
    public static boolean validerSexe(){
        return validerChampGeneralExiste("sexe") && (jsonObj.get("sexe")) instanceof Integer
                && (jsonObj.getInt("sexe") == 0 || jsonObj.getInt("sexe") == 1
                || jsonObj.getInt("sexe") == 2);
    }

    /**
     * methode pour recuperer l'ordre en question.
     * @return l'ordre en question recupere du fichier d'entre.
     */
    public static String recupererOrdre() {
        String ordre = "";
        if (validerOrdre()) {
            ordre = jsonObj.getString("ordre");
        }
        return ordre;
    }

    /**
     * Cette methode verifie si le champ ordre existe dans le fichier d'entre.
     * @return true si ce champs existe, false sinon.
     */
    public static boolean validerOrdre() {
        boolean ordreValide = false;
        if (validerChampGeneralExiste("ordre") && jsonObj.getString("ordre") != null){
            String ordre = jsonObj.getString("ordre");
            ordreValide = (ordre.equalsIgnoreCase("Géologues")) || (ordre.equalsIgnoreCase("Podiatres"))
                    || (ordre.equalsIgnoreCase("Architectes")) || (ordre.equalsIgnoreCase("Psychologues"));
        }
        return ordreValide;
    }
    public static boolean validerNomEtPrenom() {
        boolean nomEtPrenomValide = false;

        if (jsonObj.getString("nom") != null && jsonObj.getString("prenom") != null){

            nomEtPrenomValide = validerChampGeneralExiste("nom") && validerChampGeneralExiste("prenom") &&
                    validerFormatChaine(jsonObj.getString("nom"), "[A-Za-z]+") &&
                    validerFormatChaine(jsonObj.getString("prenom"), "[A-Za-z]+");
        }
        return nomEtPrenomValide;
    }
    public static boolean toutChampExiste(){

        return validerNomEtPrenom() && validerChampGeneralExiste ("activites") &&
                validerChampActiviteExiste ("description") && validerChampActiviteExiste ("categorie")
                && validerChampActiviteExiste ("heures") && validerChampActiviteExiste ("date")
                && validerSexe() && validerOrdre() && validerActivite ();
    }

    /**
     * Cette methode verifie si le fichier d'entre respecte le format exige.
     * @return true si le format respecte les exigences, false sinon.
     */
    public static boolean validerFormatEtExigence() {
        return toutChampExiste() && validerDescriptionActivites() && validerTouteHeuresActivites();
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
     * Cette methode valide si la date donnee en
     * parametre compris entre dateAvant et dateApres.
     * @param dateString : la date a valide.
     * @param dateAvant : la date du debut de l'interval du cycle.
     * @param dateApres : la date de la fin de l'interval du cycle.
     * @return dat: true si la est valide et est a
     * l'interieur de l'interval du cycle, false sinon.
     * @throws ParseException leve si le parse du dateString en Date
     * ne fonctionne pas.
     */
    public static boolean validerDate(final String dateString, final Date dateAvant, final Date dateApres) throws ParseException {
        boolean dat = false;
        if (dateString != null && (verifierDate(dateString))){
            Date date = DATE_FORMAT.parse(dateString);
            if (date.before(dateApres) && date.after(dateAvant)) {
                dat = true;
            }
        }
        return dat;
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
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
    /**
     * la methode permet valider si une catogories proposee comme parametre est dans le tableau categorieDactivite.
     * elle est utiliser dans la methode validerCategorie().
     * @param categ : une chaine de caractere qui represente une categorie.
     * @return isValide : true si categ existe dans le tableau, false sinon.
     */
    public static boolean verifierCategoriesExiste(ArrayList<String> liste, String categ) {
        return liste.contains(categ);
    }
    /**
     *
     * @return
     */
    public static String retournerGenre(){
        String genre = " ";
        if (validerChampGeneralExiste("sexe") && jsonObj.get("sexe") instanceof Integer) {
            if ((int) jsonObj.get("sexe") == 0) {
                genre = "Inconnu";
            } else if ((int) jsonObj.get("sexe") == 1) {
                genre = "Homme";
            } else if ((int) jsonObj.get("sexe") == 2)
                genre = "Femme";
        }

        return genre ;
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
     * cette methode verifie si toutes les activites ont des heures valides.
     * @return false si au moins une des heures n'est pas entier/positif, true sinon.
     */
    public static boolean validerTouteHeuresActivites () {
        boolean heureValide = true;
        if (validerChampGeneralExiste("activites") && validerChampActiviteExiste("heures")) {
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
    public static boolean validerTouteDate (final Date dateAvant, final Date dateApres) throws ParseException {
        boolean heureValide = true;
        if (validerChampGeneralExiste("activites") && validerChampActiviteExiste("date")) {
            JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
            for (Object arrayObj : jsonArray) {
                JSONObject activites = (JSONObject) arrayObj;
                    if (!(verifierDate((String) activites.get("date")))
                            || !(validerDate((String) activites.get("date"), dateAvant, dateApres))) {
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
    public static boolean validerNumero_De_Permis(String str) {
        boolean numDePermisValide = false;
        if (validerChampGeneralExiste("numero_de_permis") && (jsonObj.getString("numero_de_permis") != null)
                && (!(jsonObj.getString("numero_de_permis")).isEmpty())) {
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
    public static boolean validerFormatChaine(String chaine, String str ) {

        return chaine.matches(str);
    }



    /**
     * cette methode permet de verifier si l'heure entrée en paramètre est inférieure ou égale à l'heure maximum entrée
     * aussi en paramétre.
     * @param heure est l'heure à vérifier.
     * @param heureMax est l'heure maximum qu'on va tester avec.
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
     * @return false si au moins une des description est moins de 21 caracteres, true sinon.
     */
    public static boolean validerDescriptionActivites () {
        boolean descriptionValide = true;
        if (validerChampGeneralExiste("activites") && validerChampActiviteExiste("description")) {
            JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
            for (Object arrayObj : jsonArray) {
                JSONObject activites = (JSONObject) arrayObj;
                if ((((String)activites.get("description")).length()) < LONG_MIN_DESCREP) {
                    descriptionValide = false;
                }
            }
        }
        return descriptionValide;
    }
    public static boolean validerActivite () {
        boolean activiteValide = true;
        if (validerChampGeneralExiste("activites") && validerChampActiviteExiste("categorie")) {
            JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
            for (Object arrayObj : jsonArray) {
                JSONObject activites = (JSONObject) arrayObj;
                String activite = (String) activites.get("categorie");
                if (!verifierCategoriesExiste(CATEGORIES,activite)) {
                    activiteValide = false;
                }
            }
        }
        return activiteValide;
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
     * cette methode recupere tous les dates sans repetition dans le fichier json
     * @return
     */
    public static ArrayList<String> recupererTousLesDateSupA10() {
        ArrayList<String> listeDates = new ArrayList<>();
        if (validerChampGeneralExiste("activites")) {
            JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
            for (Object arrayObj : jsonArray) {
                JSONObject activites = (JSONObject) arrayObj;
                String date = (String) activites.get("date");
                if (!listeDates.contains(date)) {
                    listeDates.add(date);
                }
            }
        }
        return listeDates;
    }

    /**
     * cette methode returne une liste de categories, dates et heures qui sont admise pour le calcule des heures
     * et elle reduit l'heure de la deuxiemme gategorie qui est dans la meme date
     * @return isteDateCategEtHeurePrise
     */
    public static  ArrayList<DateCategoHeure>  categoPrise(){
        ArrayList<DateCategoHeure> listeDateCategEtHeurePrise = new ArrayList<>();
        ArrayList<String> listeDates = recupererTousLesDateSupA10();
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        int i = 0;
        int somme = 0 ;
        while ( i < listeDates.size() ) {
            String date = listeDates.get( i ) ;
            for (Object arrayObj : jsonArray) {
                JSONObject activites = (JSONObject) arrayObj;
                if (validerChampActiviteExiste("categorie") && validerChampActiviteExiste("date") &&
                        validerChampActiviteExiste("heures") && activites.get("heures") instanceof Integer) {
                    String catego = (String) activites.get("categorie");
                    if ((activites.get("date")).equals(date) && somme <= 10) {

                        somme += (int) activites.get("heures");

                        if (verifierCategoriesExiste(CATEGORIES, catego)) {
                            if (somme <= 10) {
                                listeDateCategEtHeurePrise.add(stockerDateCategEtHeure((String) activites.get("date"),
                                        catego, (int) activites.get("heures")));
                            } else {
                                listeDateCategEtHeurePrise.add(stockerDateCategEtHeure((String) activites.get("date"),
                                        catego, ((int) activites.get("heures") - (somme % 10))));
                            }
                        }
                    }
                    somme = validerHeureMax(somme, 10);
                }
            }
            somme = 0 ;
            i++;
        }

        return  listeDateCategEtHeurePrise;
    }

    public static ArrayList<String> stockerToutDateSommeSupA10 () {
        int somme =0;
        ArrayList<String> dateSupA10 = new ArrayList<>();
        if (validerChampGeneralExiste("activites") && validerChampActiviteExiste("date")
        && validerChampActiviteExiste("heures")) {
            JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
            for (String date : recupererTousLesDateSupA10()) {
                for (Object arrayObj : jsonArray) {
                    JSONObject activites = (JSONObject) arrayObj;
                    if ((activites.get("date")).equals(date)){
                        somme += (int) activites.get("heures");
                        if (somme >= 10) dateSupA10.add(date);
                    }
                    else somme = 0;
                }
            }
        }
        return enleverDuplicant(dateSupA10);
    }
    public static <T> ArrayList<T> enleverDuplicant(ArrayList<T> list) {
        ArrayList<T> nouvelleList = new ArrayList<T>();
        for (T element : list) {
            if (!nouvelleList.contains(element)) {
                nouvelleList.add(element);
            }
        }
        return nouvelleList;
    }


    /**
     * Cette methode verifie la valeur des heures des activites.
     * @return true si au moins une des heures depasse le nombre d'heures permis par jour, false sinon.
     */
    public static boolean verifierHeuresSupA10() {
        boolean estSupA10 = false;
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ((int)activites.get("heures") > HEURE_JOUR_MAX
                    && AnalyseurJson.verifierCategoriesExiste(AnalyseurJson.CATEGORIES,(String) activites.get("categorie"))) {
                estSupA10 = true;
            }
        }
        return estSupA10;
    }


    // ---------------------- methodes de calcules -------------------------- //
    public static int calculerNbrHeurDansListe (ArrayList <DateCategoHeure>liste, String categorie){
        int somme = 0;
        for (DateCategoHeure element : liste) {
            if (element.getCategorie().equals(categorie) && (int)element.getHeure() != 0){
                somme += (int)element.getHeure();
            }
        }
        return somme;
    }

    public static int calculerNbrHrsCours() {

        return calculerNbrHeurDansListe (categoPrise(), "cours");
    }

    public static int calculerNbrHrsAtelier() {
        return calculerNbrHeurDansListe (categoPrise(), "atelier");
    }
    public static int calculerNbrHrsSeminaire () {
        return calculerNbrHeurDansListe (categoPrise(), "séminaire");
    }
    public static int calculerNbrHrsColloque () {
        return calculerNbrHeurDansListe (categoPrise(), "colloque");
    }
    public static int calculerNbrHrsConference () {
        return calculerNbrHeurDansListe (categoPrise(), "conférence");
    }
    public static int calculerNbrHrsLecturDirigee () {
        return calculerNbrHeurDansListe (categoPrise(), "lecture dirigée");
    }
    public static int calculerNbrHrsPresentation () {
        return calculerNbrHeurDansListe (categoPrise(), "présentation");
    }
    public static int calculerNbrHrsGroupeDeDiscussion () {
        return calculerNbrHeurDansListe (categoPrise(), "groupe de discussion");
    }
    public static int calculerNbrHrsProjetDeRecherche () {
        return calculerNbrHeurDansListe (categoPrise(), "projet de recherche");
    }
    public static int calculerNbrHrsRedactionProfessionnelle () {
        return calculerNbrHeurDansListe (categoPrise(), "rédaction professionnelle");
    }

    public int calculeTotaleCycle(){
        return calculerNbrHrsLecturDirigee () + calculerNbrHrsCours ()
                + calculerNbrHrsColloque() + calculerNbrHrsConference() + calculerNbrHrsPresentation()
               + calculerNbrHrsRedactionProfessionnelle() + calculerNbrHrsProjetDeRecherche()
               + calculerNbrHrsAtelier() + calculerNbrHrsSeminaire () + calculerNbrHrsGroupeDeDiscussion ();
    }


    /**
     * Méthode pour compter le nombre d'heures qui manque pour completer la formation.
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
     * @return activitesNonReconnues qui est une liste de JSON Objects des activités non reconnues.
     */
    public static ArrayList<JSONObject> recupererActiviteNonReconnues(ArrayList<String> categorie){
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





    //------------------ Metodes pour messages d'erreurs ---------------------//


    /**
     * Cette methode retourne un message d'erreur pour les activites qui depassent 10 heures par jour.
     * @param msgErreurs la liste stockant tous les messages d'erreurs.
     * @param dateAvant la date de debut du cycle.
     * @param dateApres la date de fin du cycle.
     * @throws ParseException leve si le parsing au niveau de validerDate ne fonctionne pas.
     */
    public static void msgErreurMax10hParJour (ArrayList<Object> msgErreurs, Date dateAvant, Date dateApres) throws ParseException {
        JSONArray jsonArray = (JSONArray) AnalyseurJson.jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            if ( (int)activites.get("heures") > HEURE_JOUR_MAX
                    && AnalyseurJson.verifierCategoriesExiste(AnalyseurJson.CATEGORIES,(String) activites.get("categorie"))
                    && AnalyseurJson.validerDate((String)activites.get("date"),dateAvant,dateApres)) {
                msgErreurs.add("L'activité " + activites.get("description") + " compte plus que 10 heures durant la "
                        + "journée. Seulement 10 heures seront comptabilisées.");
            }
        }
    }


    /**
     * Méthode qui retourne un message d'erreur s'il manque des heures pour valider une activité.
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
     * Méthode qui retourne une message d'erreur si le nombre d'heures transférées ne sont pas entre 0 et 7 heures.
     * @return msgErreur si le nombre d'heures transférées n'est pas valide.
     */
    public static String msgErreurHeuresTransferees() {
        String msgErreur = null;
        if (heuresTransfereValide()) {
            int nombreHeuresTrans = (int) jsonObj.get("heures_transferees_du_cycle_precedent");
              if (nombreHeuresTrans > HEURE_TRANSF_MAX) {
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
     * @return activitesAvecDateNonValide qui est une liste des activitées non valides.
     * @throws ParseException leve si le parsing au niveau de validerDate ne fonctionne pas
     */
    public static ArrayList<Object> extraireDate (Date dateAvant, Date dateApres) throws ParseException {
        String dat = "";
        ArrayList<Object> activitesAvecDateNonValide = new ArrayList<>();
        JSONArray jsonArray = (JSONArray) jsonObj.get("activites");
        for (Object arrayObj : jsonArray) {
            JSONObject activites = (JSONObject) arrayObj;
            dat = (String) activites.get("date");
            if (!(validerDate(dat, dateAvant, dateApres)) && verifierCategoriesExiste(CATEGORIES,(String) activites.get("categorie"))) {
                activitesAvecDateNonValide.add(activites.get("description") + " ne sera pas calculer car elle " +
                        "est complete a l'exterieur de l'interval");
            }
        }
        return activitesAvecDateNonValide;
    }


    /**
     * Cette methode affiche un message d'erreur pour les activitees non reconnu.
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
    public static ArrayList <Object> ensembleDeMsgErreurs(String cycle, Date dateAvant, Date dateApres) throws  ParseException {
//        if (!extraireDate(dateAvant,dateApres).isEmpty()) {
//            jsonObjet.addAll(extraireDate(dateAvant,dateApres));
//        }

        if (msgErreurHeuresTransferees() != null) {
            jsonObjet.add(msgErreurHeuresTransferees());
        }
//        if (!msgErreurActivitesNonReconnues(CATEGORIES).isEmpty()) {
//            jsonObjet.addAll(msgErreurActivitesNonReconnues(CATEGORIES));
//        }
        if (msgErreurCategoPrincip(dateAvant,dateApres) != null) {
            jsonObjet.add(msgErreurCategoPrincip(dateAvant,dateApres));
        }
        if (msgErreurHeuresManquantes(cycle,Architecte.HEURE_CYCLE_MIN_ARCH,Architecte.calculeTotaleCycleArch()) != null) {
            jsonObjet.add(msgErreurHeuresManquantes(cycle,Architecte.HEURE_CYCLE_MIN_ARCH,Architecte.calculeTotaleCycleArch()));
        }
        if (verifierHeuresSupA10()){
            msgErreurMax10hParJour(jsonObjet,dateAvant,dateApres);
        }
        return jsonObjet;
    }

//    /**
//     * Méthode qui regroupe tous les messages d'erreurs dans une liste.
//     * @return jsonObjet la liste contenant tous les messages d'erreurs.
//     * @throws ParseException leve si le parsing echoue au niveau de la methode ensembleDeMsgErreurs.
//     */
//    public static ArrayList<Object> msgErreurs(String cycle, Date dateAvant, Date dateApres) throws ParseException {
//        if (!validerCycle(cycle)) {
//            jsonObjet.add("Cycle non valide.");
//        } else {
//            ensembleDeMsgErreurs(cycle,dateAvant, dateApres);
//        }
//        return jsonObjet ;
//    }

    public JSONObject creerFichierSortieOrdreInvalide () throws ParseException {
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", false);
        fichierSortie.put("erreurs", "Le format du fichier et/ou les exigences des champs ne sont pas respectés !");
        return fichierSortie;
    }

    /**
     * Methode pour rediriger notre sortie (le status et les erreurs) dans un fichier JSON.
     * @throws IOException
     */
    public static void sauvegarder(JSONObject jsonObject,String filePath) throws IOException {
        FileWriter writer = new FileWriter (filePath);
        writer.write(jsonObject.toString(2));
        writer.flush();
        writer.close();
    }

}
