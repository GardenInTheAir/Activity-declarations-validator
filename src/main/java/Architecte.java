/**
 * Cette classe fait la manipulation d'un fichier JSON si l'ordre à traiter est architectes en suivant les exigences
 * du projet Sprint 2 et quelques exigences du sprint 1 du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 13 novembre 2022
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
    public static final int HEURE_CYCLE_MIN_ARCH = 42 ;
    public final String PREMIER_CYCLE_ARCHITECTE = "2016-2018";
    public final String DEUXIEME_CYCLE_ARCHITECTE = "2018-2020";
    public final Date DATE_AVANT_ARCH_DEUX = dateFormat.parse("2018-03-31");
    public final Date DATE_APRES_ARCH_DEUX = dateFormat.parse("2020-04-02");
    public final Date DATE_AVANT_ARCH_PRE = dateFormat.parse("2016-03-31");
    public final Date DATE_APRES_ARCH_PRE = dateFormat.parse("2018-07-02");
    public static final ArrayList<String> LISTE_CYCLE = new ArrayList<> (List.of( "2016-2018","2018-2020","2021-2023"));



// ---------------------------------   Le constructeur    ------------------------------------
    /**
     * le constructeur de la classe
     * @throws ParseException
     */
    public Architecte() throws ParseException {

    }

    /**
     * Cette methode recupere la valeur de champ "cycle" de fichier d'entree.
     * @return cycle : la valeur de "cycle"
     */
    public static String recupererCycle () {
        String cycle = "";
        if (AnalyseurJson.validerCycleExistent() && AnalyseurJson.jsonObj.get("cycle") != null
                && (!AnalyseurJson.jsonObj.getString("cycle").isEmpty())) {
            for (String cycleListe : LISTE_CYCLE) {
                if (cycleListe.equals(AnalyseurJson.jsonObj.get("cycle"))) {
                    cycle = cycleListe;
                }
            }
        }
        return cycle;

    }

 // ----------------------------  Les methodes de validations   --------------------------------

    /**
     * Cette methode verifie si le fichier d'entre respecte le format exige.
     * @return formatValide: true si le format respecte les exigences, false sinon.
     */
    public static boolean validerFormatEtExigence () {
        boolean formatValide = false;
        if (AnalyseurJson.validerChampHeuresTrans())
            if (AnalyseurJson.validerDescriptionActivites() && AnalyseurJson.validerNumero_De_Permis()
                    && AnalyseurJson.validerTouteHeuresActivites() && AnalyseurJson.validerOrdre()
                    && AnalyseurJson.validerActiviteExistent() && AnalyseurJson.validerCycleExistent()
                    && AnalyseurJson.validerNumDePermisExist() )
                formatValide = true;
        return formatValide;

    }

    /**
     *  cette methode verifie et affiche si la formation est complet.
     * @return estComplet: true si le cycle est completee sinon false
     * @throws ParseException
     */
    public  boolean statusCompletArch () throws ParseException{

        boolean estComplet = false;
        String cycle = recupererCycle();

        if (validerFormatEtExigence()) {
            if (cycle.equals(LISTE_CYCLE.get(2))) {
                estComplet = AnalyseurJson.statusComplet(cycle, HEURE_CYCLE_MIN_ARCH, AnalyseurJson.calculerHeuresCycle(AnalyseurJson.DATE_AVANT, AnalyseurJson.DATE_APRES))
                        && AnalyseurJson.validerHeuresCycleArchi(AnalyseurJson.DATE_AVANT,AnalyseurJson.DATE_APRES);
            } else if (cycle.equals(LISTE_CYCLE.get(0))) {
                estComplet = AnalyseurJson.statusComplet(cycle, HEURE_CYCLE_MIN_ARCH, AnalyseurJson.calculerHeuresCycle(DATE_AVANT_ARCH_PRE,DATE_APRES_ARCH_PRE))
                        && AnalyseurJson.validerHeuresCycleArchi(DATE_AVANT_ARCH_PRE,DATE_APRES_ARCH_PRE);
            } else if (cycle.equals(LISTE_CYCLE.get(1))) {
                estComplet = AnalyseurJson.statusComplet(cycle,HEURE_CYCLE_MIN_ARCH, AnalyseurJson.calculerHeuresCycle(DATE_AVANT_ARCH_DEUX,DATE_APRES_ARCH_DEUX))
                        && AnalyseurJson.validerHeuresCycleArchi(DATE_AVANT_ARCH_DEUX,DATE_APRES_ARCH_DEUX);

            }
        }
        return estComplet;

    }

 // --------------------------    Les methodes de messages d'erreurs   --------------------------------

    /**
     * Cette methode retourne un message d'erreur si le cycle n'est pas valide
     * @return message
     */
    public  String msgErreurCycleArchInvalide() {

        String cycle = recupererCycle();
        String message = "";
        if (!AnalyseurJson.validerCycle(cycle) && !LISTE_CYCLE.contains(cycle))
            message ="Cycle non valide.";
        return message;

    }

    /**
     *Cette methode retourne une liste de l'ensemble des messages d'erreurs
     * @return jsonObject la liste des message d'erreurs:
     * @throws ParseException
     */
    public  ArrayList<Object> msgErreurs () throws  ParseException{
        String cycle = recupererCycle();
        ArrayList<Object> jsonObjet = new ArrayList<>();
        if (validerFormatEtExigence()) {
            if (!(AnalyseurJson.validerCycle(LISTE_CYCLE.get(0)) || AnalyseurJson.validerCycle(LISTE_CYCLE.get(1))
                    || AnalyseurJson.validerCycle(LISTE_CYCLE.get(2))) ) {
                jsonObjet.add (msgErreurCycleArchInvalide());
            } else {
                if (cycle.equals(LISTE_CYCLE.get(0))) {
                    jsonObjet.addAll(AnalyseurJson.msgErreurs(LISTE_CYCLE.get(0), DATE_AVANT_ARCH_PRE, DATE_APRES_ARCH_PRE));
                } else if (cycle.equals(LISTE_CYCLE.get(1))) {
                    jsonObjet.addAll(AnalyseurJson.msgErreurs(LISTE_CYCLE.get(1), DATE_AVANT_ARCH_DEUX, DATE_APRES_ARCH_DEUX));
                } else if (cycle.equals(LISTE_CYCLE.get(2))) {
                    jsonObjet.addAll(AnalyseurJson.msgErreurs(LISTE_CYCLE.get(2), AnalyseurJson.DATE_AVANT, AnalyseurJson.DATE_APRES));
                }
            }
        } else {
            jsonObjet.add("Le format du fichier et/ou les exigences des champs ne sont pas respectés !");
        }
        return jsonObjet ;
    }

 // -----------------------------  Methode de creation de fichier de sortie  --------------------------
    /**
     * Cette methode cree un nouveaux fichier json
     * @return fichierSortie: un nouveau fichier json
     * @throws ParseException
     * @throws IOException
     */
    public JSONObject creationDeFichierDeSortieArch() throws ParseException,IOException{

        ArrayList<Object> obj = msgErreurs();
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet",statusCompletArch());
        fichierSortie.put("erreurs",obj);

        return fichierSortie;
    }

}
