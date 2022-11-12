import net.sf.json.JSONArray;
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
    public final Date DATE_AVANT_ARCH_DEUX = dateFormat.parse("2018-03-31");
    public final Date DATE_APRES_ARCH_DEUX = dateFormat.parse("2020-04-02");
    public final Date DATE_AVANT_ARCH_PRE = dateFormat.parse("2016-03-31");
    public final Date DATE_APRES_ARCH_PRE = dateFormat.parse("2018-07-02");
    public static final ArrayList<String> LISTE_CYCLE = new ArrayList<> (List.of( "2016-2018","2018-2020","2021-2023"));
    ArrayList<Object> jsonObjet = new ArrayList<>();



    /**
     * le constructeur de la classe
     *
     le fichier JSON à analyser.
     * @throws ParseException
     */
    public Architecte() throws ParseException {

    }


    public String recupererCycle () {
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
     * @return estComplet
     * @throws ParseException
     */
    public  boolean statusCompletArch() throws ParseException {
        boolean estComplet = false;
        String cycle = recupererCycle();
        if (validerFormatEtExigence()) {
            if (cycle.equals(LISTE_CYCLE.get(2))) {
                estComplet = AnalyseurJson.statusComplet
                        (cycle, HEURE_CYCLE_MIN_ARCH, AnalyseurJson.calculerHeuresCycle(AnalyseurJson.DATE_AVANT, AnalyseurJson.DATE_APRES))
                        && AnalyseurJson.validerHeuresCycleArchi(AnalyseurJson.DATE_AVANT,AnalyseurJson.DATE_APRES);
                System.out.println(AnalyseurJson.calculerHeuresCycle(AnalyseurJson.DATE_AVANT, AnalyseurJson.DATE_APRES));
            } else if (cycle.equals(LISTE_CYCLE.get(0))) {
                estComplet = AnalyseurJson.statusComplet
                        (cycle, HEURE_CYCLE_MIN_ARCH, AnalyseurJson.calculerHeuresCycle(DATE_AVANT_ARCH_PRE,DATE_APRES_ARCH_PRE))
                        && AnalyseurJson.validerHeuresCycleArchi(DATE_AVANT_ARCH_PRE,DATE_APRES_ARCH_PRE);
            } else if (cycle.equals(LISTE_CYCLE.get(1))) {
                estComplet = AnalyseurJson.statusComplet
                        (cycle,HEURE_CYCLE_MIN_ARCH, AnalyseurJson.calculerHeuresCycle(DATE_AVANT_ARCH_DEUX,DATE_APRES_ARCH_DEUX))
                        && AnalyseurJson.validerHeuresCycleArchi(DATE_AVANT_ARCH_DEUX,DATE_APRES_ARCH_DEUX);

            }
        }
        return estComplet;
    }

    /**
     *
     * @return
     */
    public  String msgErreurCycleArchInvalide(){
        String cycle = recupererCycle();
        String message = "";
        if (!AnalyseurJson.validerCycle(cycle) && !LISTE_CYCLE.contains(cycle))
            message ="Cycle non valide.";
        return message;
    }


    /*public void msgErreurHeureSup10(Date dateAvant,Date dateApres) throws ParseException {
        if (AnalyseurJson.verifierHeuresSupA10()){
            AnalyseurJson.msgErreurMax10hParJour(jsonObjet,dateAvant,dateApres);
        }
    }*/


    /**
     *
     * @return
     * @throws ParseException
     */
    public  ArrayList<Object> msgErreurs () throws  ParseException {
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

    /**
     * Cette methode cree un nouveaux fichier json
     * @return fichierSortie: un nouveau fichier json
     * @throws ParseException
     * @throws IOException
     */
    public JSONObject creationDeFichierDeSortieArch() throws ParseException,IOException{
        ArrayList<Object> obj = msgErreurs ();
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet",statusCompletArch());
        fichierSortie.put("erreurs",obj);

        return fichierSortie;
    }


    public JSONObject creerFichierSortieCycleInvalide (String cycle) throws ParseException {
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet", "false");
        if (!validerFormatEtExigence()) {
            fichierSortie.put("erreurs", msgErreurs());
        } else {
            fichierSortie.put("erreurs", msgErreurCycleArchInvalide());
        }
        return fichierSortie;
    }


}
