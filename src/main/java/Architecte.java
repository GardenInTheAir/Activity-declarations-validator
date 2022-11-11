/**
 * Cette classe fait la manipulation d'un fichier JSON si l'ordre à traiter est geologue en suivant les exigences
 * du projet Sprint 2 et quelque exigences du sprint 1 du cours INF2050.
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

    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    public static final int HEURE_CYCLE_MIN_ARCH = 42 ;
    public static final Date DATE_AVANT_ARCH_DEUX;

    static {
        try {
            DATE_AVANT_ARCH_DEUX = dateFormat.parse("2018-03-31");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static final Date DATE_APRES_ARCH_DEUX;

    static {
        try {
            DATE_APRES_ARCH_DEUX = dateFormat.parse("2020-04-02");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static final Date DATE_AVANT_ARCH_PRE;

    static {
        try {
            DATE_AVANT_ARCH_PRE = dateFormat.parse("2016-03-31");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static final Date DATE_APRES_ARCH_PRE;

    static {
        try {
            DATE_APRES_ARCH_PRE = dateFormat.parse("2018-07-02");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public static final ArrayList<String> LISTE_CYCLE = new ArrayList<> (List.of( "2016-2018","2018-2020","2021-2023"));



    /**
     * le constructeur de la classe
     *
     le fichier JSON à analyser.
     * @throws ParseException
     */
    public Architecte() {

    }


    public static String recupererCycle() {
        String cycle = (String) AnalyseurJson.jsonObj.get("cycle");
        for (String cycleListe : LISTE_CYCLE) {
            if (cycleListe.equals(cycle)) {
                cycle = cycleListe;
            }
        }
        return cycle;
    }



    /**
     *  cette methode verifie et affiche si la formation est complet.
     * @return estComplet
     * @throws ParseException
     */
    public static boolean statusCompletArch(String cycle) throws ParseException {
        boolean estComplet = false;
        if( cycle.equals(LISTE_CYCLE.get(2))){
            estComplet = AnalyseurJson.statusComplet
                    (cycle,HEURE_CYCLE_MIN_ARCH,AnalyseurJson.calculerHeuresCycle(AnalyseurJson.DATE_AVANT,AnalyseurJson.DATE_APRES));
        }else if( cycle.equals(LISTE_CYCLE.get(0))) {
            if (AnalyseurJson.calculerHeuresCycle(DATE_AVANT_ARCH_PRE,DATE_APRES_ARCH_PRE) >= HEURE_CYCLE_MIN_ARCH &&
                    AnalyseurJson.validerCycle(LISTE_CYCLE.get(0))) {
                estComplet = true;
            }
        }else if( cycle.equals(LISTE_CYCLE.get(1))) {
            if (AnalyseurJson.calculerHeuresCycle(DATE_AVANT_ARCH_DEUX, DATE_APRES_ARCH_DEUX) >= HEURE_CYCLE_MIN_ARCH &&
                    AnalyseurJson.validerCycle(LISTE_CYCLE.get(1))) {
                estComplet = true;
            }
        }
        return estComplet;
    }

    /**
     *
     * @param cycle
     * @return
     */
    public static String msgErreurCycleArchInvalide(String cycle){

        String message = "";
        if (!AnalyseurJson.validerCycle( cycle))
            message ="Cycle non valide.";
        return message;
    }

    /**
     *
     * @param cycle
     * @return
     * @throws ParseException
     */
    public static ArrayList<Object> msgErreurs(String cycle) throws  ParseException {
        ArrayList<Object> jsonObjet = new ArrayList<>();

        if( cycle.equals(LISTE_CYCLE.get(0))) {
            if (!AnalyseurJson.validerCycle(LISTE_CYCLE.get(0))) {
                jsonObjet.add (msgErreurCycleArchInvalide(LISTE_CYCLE.get(0)));

            } else {
                jsonObjet.addAll(AnalyseurJson.ensembleDeMsgErreurs(LISTE_CYCLE.get(0), DATE_AVANT_ARCH_PRE, DATE_APRES_ARCH_PRE));
            }
        }else if(cycle.equals(LISTE_CYCLE.get(1))) {
            if (!AnalyseurJson.validerCycle(LISTE_CYCLE.get(1))) {
                jsonObjet.add (msgErreurCycleArchInvalide(LISTE_CYCLE.get(1)));

            } else {
                jsonObjet.addAll(AnalyseurJson.ensembleDeMsgErreurs(LISTE_CYCLE.get(1), DATE_AVANT_ARCH_DEUX, DATE_APRES_ARCH_DEUX));
            }
        }else if( cycle.equals(LISTE_CYCLE.get(2))) {
            if (!AnalyseurJson.validerCycle(LISTE_CYCLE.get(2))) {
                jsonObjet.add(msgErreurCycleArchInvalide(LISTE_CYCLE.get(2)));;
            }else{
                jsonObjet.addAll(AnalyseurJson.msgErreurs(LISTE_CYCLE.get(2),AnalyseurJson.DATE_AVANT,AnalyseurJson.DATE_APRES));
            }
        }
        return jsonObjet ;
    }

    /**
     * Cette methode cree un nouveaux fichier json
     * @return fichierSortie: un nouveau fichier json
     * @throws ParseException
     * @throws IOException
     */
    public static JSONObject creationDeFichierDeSortieArch(String cycle)

            throws ParseException,IOException{

        ArrayList<Object> obj = msgErreurs ( cycle);
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet",statusCompletArch(cycle));
        fichierSortie.put("erreurs",obj);

        return fichierSortie;
    }


}
