import net.sf.json.JSONException;
import net.sf.json.JSONObject;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ArchitectesFormation extends AnalyseurJson {

    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    public final int HEURE_CYCLE_MIN_ARCH = 42 ;
    public final String PREMIER_CYCLE_ARCHITECTE = "2016-2018";
    public final String DEUXIEME_CYCLE_ARCHITECTE = "2018-2020";
    public final Date DATE_AVANT_ARCH_DEUX = dateFormat.parse("2018-03-31");
    public final Date DATE_APRES_ARCH_DEUX = dateFormat.parse("2020-04-02");
    public final Date DATE_AVANT_ARCH_PRE = dateFormat.parse("2016-03-31");
    public final Date DATE_APRES_ARCH_PRE = dateFormat.parse("2018-07-02");
    private final ArrayList<String> LISTE_CYCLE = new ArrayList<> (List.of( "2016-2018","2018-2020","2021-2023"));


    /**
     * le constructeur de la classe
     *
     * @param fichierArch : le fichier JSON à analyser.
     * @throws ParseException
     */
    public ArchitectesFormation(String fichierArch) throws ParseException, ProjetException {
        super(fichierArch);
    }

    /**
     *
     * @param cycle
     * @return
     */
    public boolean validerCycleArch(String cycle){
        boolean cycleValide = true;
        String estCycle =  jsonObj.getString("cycle");
        if (!cycle.equals(estCycle)) {
            cycleValide = false;
        }
        return cycleValide;
    }

    /**
     *  cette methode verifie et affiche si la formation est complet.
     * @return estComplet
     * @throws ParseException
     */
    public boolean statusCompletArch (int heureCycleMin,String cycle) throws ParseException,ProjetException{

        boolean estComplet = false;
        if( cycle.equals(LISTE_CYCLE.get(2))){
            estComplet = statusComplet(HEURE_CYCLE_MIN_ARCH,DATE_AVANT,DATE_APRES);
        }else if( cycle.equals(LISTE_CYCLE.get(0))) {
            if (calculerHeuresCycle(DATE_AVANT_ARCH_PRE,DATE_APRES_ARCH_PRE) >= HEURE_CYCLE_MIN_ARCH &&
                                 validerCycleArch(LISTE_CYCLE.get(0))) {
                estComplet = true;
            }
        }else if( cycle.equals(LISTE_CYCLE.get(1))) {
            if (calculerHeuresCycle(DATE_AVANT_ARCH_DEUX, DATE_APRES_ARCH_DEUX) >= HEURE_CYCLE_MIN_ARCH &&
                    validerCycleArch(LISTE_CYCLE.get(0))) {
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
    public String msgErreurCycleArchInvalide(String cycle){

        String message = null;
        if (!validerCycleArch( cycle)) {
            message = "Cycle non valide.";
        }
        return message;
    }

    /**
     *
     * @param cycle
     * @return
     * @throws ParseException
     * @throws ProjetException
     */
    public ArrayList<Object> msgErreurs (String cycle) throws  ParseException,ProjetException {
        ArrayList<Object> jsonObjet = new ArrayList<>();

        if( cycle.equals(LISTE_CYCLE.get(0))) {
            if (!validerCycleArch(LISTE_CYCLE.get(0))) {
                jsonObjet.add(msgErreurCycleArchInvalide(LISTE_CYCLE.get(0)));

            } else {
                jsonObjet.addAll(ensembleDeMsgErreurs(HEURE_CYCLE_MIN_ARCH, DATE_AVANT_ARCH_PRE, DATE_APRES_ARCH_PRE));
            }
        }else if(cycle.equals(LISTE_CYCLE.get(1))) {
            if (!validerCycleArch(LISTE_CYCLE.get(1))) {
                jsonObjet.add(msgErreurCycleArchInvalide(LISTE_CYCLE.get(1)));

            } else {
                jsonObjet.addAll(ensembleDeMsgErreurs(HEURE_CYCLE_MIN_ARCH, DATE_AVANT_ARCH_DEUX, DATE_APRES_ARCH_DEUX));
            }
        }else if( cycle.equals(LISTE_CYCLE.get(2))) {
            if (!validerCycleArch(LISTE_CYCLE.get(2))) {
                jsonObjet.addAll(msgErreurs(HEURE_CYCLE_MIN_ARCH, DATE_AVANT, DATE_APRES));
            }
        }
        return jsonObjet ;
    }

    /**
     * Cette methode cree un nouveaux fichier json
     * @return fichierSortie: un nouveau fichier json
     * @throws ProjetException
     * @throws ParseException
     * @throws IOException
     */
    public JSONObject creationDeFichierDeSortieArch(String cycle)
            throws ProjetException,
            ParseException,IOException{
        ArrayList<Object> obj = msgErreurs ( cycle);
        JSONObject fichierSortie = new JSONObject();
        fichierSortie.put("complet",statusCompletArch(HEURE_CYCLE_MIN_ARCH,cycle));
        fichierSortie.put("erreurs",obj);

        return fichierSortie;
    }


}
