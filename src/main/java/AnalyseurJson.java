/**
 * Cette classe fait la manipulation d'un fichier JSON en suivant les exigences du projet Sprint 3 du cours INF2050.
 * @author : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 20 Décembre 2022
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

// ------------------ Les variables et les constantes -----------------

    public static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private static final int LONG_MIN_DESCREP = 21;
    private String fichierEntrer;
    public static JSONObject jsonObj;
    public static final int HEURE_TRANSF_MAX = 7;
    public static final int HEURE_GRP_DISC_REDA_PROF_MAX = 17;
    public static final int HEURE_PRESENTA_PROJ_RECH_MAX = 23 ;
    public static final int HEURE_JOUR_MAX = 10;
    public static final ArrayList<String> CATEGORIES_PRINCIPALES = new ArrayList<>(List.of("cours", "atelier",
            "séminaire", "colloque", "conférence", "lecture dirigée"));
    public static final ArrayList<String> CATEGORIES = new ArrayList<>(List.of("cours", "atelier", "séminaire",
            "colloque", "conférence", "lecture dirigée", "présentation", "groupe de discussion",
            "projet de recherche", "rédaction professionnelle"));
    public static final String MSG_ERR_HEURE_TRANS_NEGATIF ="Le nombre d'heures transferées du cycle précédent "
            + " est négatif. Il sera ignoré.";
    public static final String MSG_ERR_HEURE_TRANS_SUP_MAX = "Le nombre d'heures transferées du cycle précédent"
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
     * @return true si le sexe est 0,1 ou 2, false sinon
     */
    public static boolean validerSexe(){
        return validerChampGeneralExiste("sexe") && (jsonObj.get("sexe")) instanceof Integer
                && (jsonObj.getInt("sexe") == 0 || jsonObj.getInt("sexe") == 1
                || jsonObj.getInt("sexe") == 2);
    }

    /**
     * methode pour recuperer l'ordre en question.
     * @return ordre l'ordre recupere du fichier d'entrer.
     */
    public static String recupererOrdre() {
        String ordre = "";
        if (validerOrdre()) {
            ordre = jsonObj.getString("ordre");
        }
        return ordre;
    }

    /**
     * Cette methode verifie si l'ordre est un ordre reconnue.
     * @return ordreValide true si l'ordre est reconnue, false sinon.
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

    /**
     * valide si les champs nom et prenom ne sont pas vide
     * @return nomEtPrenomValide true si les champs ne sont pas vide, false sinon
     */
    public static boolean validerNomEtPrenom() {
        boolean nomEtPrenomValide = false;

        if ( validerChampGeneralExiste("nom") && validerChampGeneralExiste("prenom")){
            nomEtPrenomValide = jsonObj.getString("nom") != null && jsonObj.getString("prenom") != null
                    && validerChampGeneralExiste("nom") && validerChampGeneralExiste("prenom") &&
                    validerFormatChaine(jsonObj.getString("nom"), "[A-Za-z]+") &&
                    validerFormatChaine(jsonObj.getString("prenom"), "[A-Za-z]+");
        }
        return nomEtPrenomValide;
    }

    /**
     * valide si tout les champs existent
     * @return true si tout les champ existent, false sinon
     */
    public static boolean toutChampExiste(){

        return validerNomEtPrenom() && validerChampGeneralExiste ("activites") &&
                validerChampActiviteExiste ("description") && validerChampActiviteExiste ("categorie")
                && validerChampActiviteExiste ("heures") && validerChampActiviteExiste ("date")
                && validerSexe() && validerOrdre() && validerActivite ();
    }

    /**
     * Cette methode verifie si le fichier d'entrer respecte le format exigé.
     * @return true si le format respecte les exigences, false sinon.
     */
    public static boolean validerFormatEtExigence() {
        return toutChampExiste() && validerDescriptionActivites() && validerTouteHeuresActivites();
    }

    /**
     * Cette methode verifie si un champ existe ou non dans le fichier d'entre.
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
     * valide si les champs dans un JSONArray existent
     * @param champ le champ en question
     * @return champExiste true si ce champ existe dans toute les cases JSONArray,
     * false si au moins une des cases ne le contient pas.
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
     * valide si le champs "heures_transferees_du_cycle_precedent" est valide
     * @return champ true si le champ est valide, false sinon
     */

    public static boolean heuresTransfereValide(){

        boolean champ = false;
        if (validerChampGeneralExiste("heures_transferees_du_cycle_precedent") &&
                (int)jsonObj.get("heures_transferees_du_cycle_precedent") >= 0)
            champ = true;

        return champ;
    }


    /**
     * cette methode verifie si les heures transferees sont valides et return une heure valide.
     * @return nombreHeureTransf le nombre d'heures transferees max si les heures depassent le nombre permis.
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
     * Cette methode valide si la date donnee en parametre comprise entre dateAvant et dateApres.
     * @param dateString : la date a valide.
     * @param dateAvant : la date du debut de l'interval du cycle.
     * @param dateApres : la date de la fin de l'interval du cycle.
     * @return dat: true si la date est a l'interieur de l'interval du cycle, false sinon.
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
     * la methode permet valider si une catogories proposee comme parametre est dans liste.
     * @param categ : une chaine de caractere qui represente une categorie.
     * @return isValide : true si categ existe dans le tableau, false sinon.
     */
    public static boolean verifierCategoriesExiste(ArrayList<String> liste, String categ) {
        return liste.contains(categ);
    }
    /**
     * retourne la valeur entiere qui represente le sexe.
     * @return genre Inconnu, Homme ou Femme, si la valeur entrer est (0,1 ou 2 respectivement)
     * chaine vide sinon.
     */
    public static String retournerGenre(){
        String genre = "";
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

    /**
     * verifie si toutes les dates sont valide et à l'intérieur de l'intervalle du cycle
     * @param dateAvant la date du debut de l'interval du cycle.
     * @param dateApres  la date de la fin de l'interval du cycle.
     * @return heureValide false si au moins une date est non valide ou a l'exterieur de l'intervalle
     @throws ParseException leve si le parse du dateString en Date ne fonctionne pas.
     */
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
     * Cette methode valide si une chaine de caractere ressemble à une chaine str.
     * @param chaine : la chaine de caractere a testé de type string.
     * @param str: la chaine qui doit ressembler à chaine qui va etre un regex
     * @return true si la chaine ressemble à str, false sinon.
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

    /**
     * valide si une activite n'est pas reconnue n'appartient pas a la liste CATEGORIE
     * @return activiteValide true s'il appartient a la liste, false si au moins une des categorie n'est pas reconnue
     */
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
     * cette methode retourne un objet de type DateCategoHeure
     * @param date la date qui correspond a cette categorie
     * @param categorie la categorie correspondante
     * @param heure l'heure correspondante
     * @return new DateCategoHeure<>(date,categorie,heure) l'objet qui contient chaque categorie
     * avec sa date et l'heure qui correspond.
     */
    public static DateCategoHeure <String,String ,Integer> stockerDateCategEtHeure(String date, String categorie, int heure) {
        return new DateCategoHeure<>(date,categorie,heure);
    }

    /**
     * cette methode recupere tous les dates sans repetition dans le fichier json
     * @return listeDates les date dans le fichier d'entrer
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
     * et elle réduit l'heure de la deuxiemme categorie qui est dans la meme date
     * si le nombre d'heure dans la meme journnee depasse 10h
     * @return listeDateCategEtHeurePrise la liste qui contient les categorie avec l'heure
     * qui la corespond avec un maximum de 10h dans la meme journnee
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

    /**
     * stock les dates qui contient un nombre d'heure superieur a 10h
     * @return enleverDuplicant(dateSupA10) les dates qui posséde plus que 10h sans répétition
     */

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

    /**
     * enlève les duplicant
     * @param list la liste qui contient les objets probablement dupliqué
     * @return nouvelleList la liste sans duplication
     * @param <T> le type des objets de list
     */
    public static <T> ArrayList<T> enleverDuplicant(ArrayList<T> list) {
        ArrayList<T> nouvelleList = new ArrayList<T>();
        for (T element : list) {
            if (!nouvelleList.contains(element)) {
                nouvelleList.add(element);
            }
        }
        return nouvelleList;
    }


    // ---------------------- methodes de calcules -------------------------- //

    /**
     * calculde le nombre d'heure de categorie dont liste la contienne
     * @param liste la liste qui contient categorie
     * @param categorie la categorie en question
     * @return somme la somme des heure de categorie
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
     * calcule le nombre d'heure de la categorie cours
     * @return la somme des heures de cours
     */
    public static int calculerNbrHrsCours() {

        return calculerNbrHeurDansListe (categoPrise(), "cours");
    }
    /**
     * calcule le nombre d'heure de la categorie atelier
     * @return la somme des heures d'atelier
     */
    public static int calculerNbrHrsAtelier() {
        return calculerNbrHeurDansListe (categoPrise(), "atelier");
    }
    /**
     * calcule le nombre d'heure de la categorie seminaire
     * @return la somme des heures de seminaire
     */
    public static int calculerNbrHrsSeminaire () {
        return calculerNbrHeurDansListe (categoPrise(), "séminaire");
    }
    /**
     * calcule le nombre d'heure de la categorie colloque
     * @return la somme des heures de colloque
     */
    public static int calculerNbrHrsColloque () {
        return calculerNbrHeurDansListe (categoPrise(), "colloque");
    }
    /**
     * calcule le nombre d'heure de la categorie conference
     * @return la somme des heures de conference
     */
    public static int calculerNbrHrsConference () {
        return calculerNbrHeurDansListe (categoPrise(), "conférence");
    }
    /**
     * calcule le nombre d'heure de la categorie lecteur dirigee
     * @return la somme des heures de lecteur dirigee
     */
    public static int calculerNbrHrsLecturDirigee () {
        return calculerNbrHeurDansListe (categoPrise(), "lecture dirigée");
    }
    /**
     * calcule le nombre d'heure de la categorie presentation
     * @return la somme des heures de presentation
     */
    public static int calculerNbrHrsPresentation () {
        return calculerNbrHeurDansListe (categoPrise(), "présentation");
    }
    /**
     * calcule le nombre d'heure de la categorie groupe de discussion
     * @return la somme des heures de groupe de discussion
     */
    public static int calculerNbrHrsGroupeDeDiscussion () {
        return calculerNbrHeurDansListe (categoPrise(), "groupe de discussion");
    }
    /**
     * calcule le nombre d'heure de la categorie projet de recherche
     * @return la somme des heures de projet de recherche
     */
    public static int calculerNbrHrsProjetDeRecherche () {
        return calculerNbrHeurDansListe (categoPrise(), "projet de recherche");
    }
    /**
     * calcule le nombre d'heure de la categorie redaction prfessionnelle
     * @return la somme des heures de redaction prfessionnelle
     */
    public static int calculerNbrHrsRedactionProfessionnelle () {
        return calculerNbrHeurDansListe (categoPrise(), "rédaction professionnelle");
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
     * Cette methode retourne un message d'erreur le nombre d'heure dans une journée a dépassé 10 heures.
     * @param msgErreurs la liste stockant tous les messages d'erreurs.
     */
    public static void msgErreurMax10hParJour (ArrayList<Object> msgErreurs) {
        msgErreurs.add(" seulement 10h seront comptabilisé dans le(s) jour(s) ( " + stockerToutDateSommeSupA10() + " )");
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
     * Méthode qui retourne une message d'erreur si le nombre d'heures transférées est superieur a 7 heures.
     * @return msgErreur si le nombre d'heures transféré est superieur à 7.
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
     * Méthode qui retourne un message d'erreur si le nombre d'heures des activités de la liste CATEGORIES_PRINCIPALES
     * est moins de 17 heures.
     * @return msgErreur si le nombre d'heures n'est pas valide.
     */
    public static String msgErreurCategoPrincip() {
        String msgErreur = null;
        if (calculerHeuresPrincipales() < HEURE_GRP_DISC_REDA_PROF_MAX) {
            msgErreur = "Le nombre d'heures déclarées dans les categories " + CATEGORIES_PRINCIPALES + " est de "
                    + calculerHeuresPrincipales() + ". Il faut avoir au moins 17 heures dans ces catégories.";
        }
        return msgErreur;
    }


    /**
     * Cette methode regroupe tous les messages d'erreurs dans une Arraylist d'Objects.
     * @param cycle le cycle sujet aux validations.
     */
    public static ArrayList <Object> ensembleDeMsgErreurs(String cycle) {
        if (msgErreurHeuresTransferees() != null) {
            jsonObjet.add(msgErreurHeuresTransferees());
        }
        if (msgErreurCategoPrincip() != null) {
            jsonObjet.add(msgErreurCategoPrincip());
        }
        if (msgErreurHeuresManquantes(cycle,Architecte.HEURE_CYCLE_MIN_ARCH,Architecte.calculeTotaleCycleArch()) != null) {
            jsonObjet.add(msgErreurHeuresManquantes(cycle,Architecte.HEURE_CYCLE_MIN_ARCH,Architecte.calculeTotaleCycleArch()));
        }
        if (!stockerToutDateSommeSupA10().isEmpty()){
            msgErreurMax10hParJour(jsonObjet);
        }
        return jsonObjet;
    }

    /**
     * creer fichier de sortie si le champ ordre n'est pas reconnue ou n'existe pas
     * @return  fichierSortie objet de Json avec le message d'erreur
     * @throws ParseException levé si le parsing échoue
     */
    public JSONObject creerFichierSortieOrdreInvalide () throws ParseException {
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", false);
        fichierSortie.put("erreurs", "Le format du fichier et/ou les exigences des champs ne sont pas respectés !");
        return fichierSortie;
    }

    /**
     * Methode pour rediriger notre sortie (le status et les erreurs) dans un fichier JSON.
     * @throws IOException levé s'il y on a erreur d'entrer/sortie
     */
    public static void sauvegarder(JSONObject jsonObject,String filePath) throws IOException {
        FileWriter writer = new FileWriter (filePath);
        writer.write(jsonObject.toString(2));
        writer.flush();
        writer.close();
    }

}
