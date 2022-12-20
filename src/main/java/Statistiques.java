
import net.sf.json.JSONException;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.apache.commons.io.IOUtils;

import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;


public class Statistiques {




    Architecte objArchitecte = new Architecte();
    Geologues objGeologue = new Geologues();
    Psychologue objPsycologue = new Psychologue();
    Podiatre objPodiatre = new Podiatre();
    String fichierStat;
    private static JSONObject jsonObjStat;


    /**
     * le constructeur
     * @throws ParseException
     */
    public Statistiques(String fichierEntrer) throws ParseException {
        this.fichierStat = fichierEntrer;
        this.jsonObjStat = null ;
    }

    /**
     *
     * @return
     */
    public static JSONObject getJsonObjStat() {
        return jsonObjStat;
    }

    /**
     * Cette méthode récupère les données d'un fichier JSON et les met dans un objet JSON.
     * @throws JSONException leve si un champ n'existe pas
     * @throws IOException leve s'il y a un erreur entree/sortie
     */
    public void recupererJsonStat() throws JSONException,IOException {
        String stringJson = IOUtils.toString(new FileInputStream(this.fichierStat), "UTF-8");
        JSONObject jsonObjStat = (JSONObject) JSONSerializer.toJSON(stringJson);
        this.jsonObjStat = jsonObjStat;
    }
    /**
     * cette methode calcule le nombre totale de declaration completes
     * @return
     */
    public int  nbrDeclarationCompletes() throws ParseException {
        int nbrTotDecCompletes = 0;
        nbrTotDecCompletes = nbrtDecValideCompletesPsy() + nbrtDecValideCompletesGeo() + nbrtDecValideCompletesArch()
                + nbrTotDecValidesCompletesPod() ;
        return nbrTotDecCompletes ;
    }


    /**
     * cette methode calcule le nombre totale de declaration incomplete ou invalide
     * @return
     */
    public int nbrDeclarationIncompOuInvalide() throws ParseException {
        int nbrTotDecIncompletesOuInvalides = 0;
        if((AnalyseurJson.recupererOrdre().equalsIgnoreCase("architectes") &&!objArchitecte.validerExigencesDeFormatArchi())
                || ((AnalyseurJson.recupererOrdre().equalsIgnoreCase("Géologues") && !objGeologue.validerExigencesGeo() )
                || (AnalyseurJson.recupererOrdre().equalsIgnoreCase("psychologues") && !objPsycologue.validerExigencesPsy())
                || AnalyseurJson.recupererOrdre().equalsIgnoreCase("podiatres") && !objPodiatre.validerExigencespPod())
        ){
            nbrTotDecIncompletesOuInvalides++ ;

        }else if ((AnalyseurJson.recupererOrdre().equalsIgnoreCase("architectes") && !objArchitecte.statusCompletArch())
                || (AnalyseurJson.recupererOrdre().equalsIgnoreCase("Géologues") &&!objGeologue.statusCompletGeo())
                || (AnalyseurJson.recupererOrdre().equalsIgnoreCase("psychologues") &&!objPsycologue.statusCompletPsycho())
                || (AnalyseurJson.recupererOrdre().equalsIgnoreCase("podiatres") &&!objPodiatre.statusCompletPod())) {
            nbrTotDecIncompletesOuInvalides++ ;

        }
        return  nbrTotDecIncompletesOuInvalides;
    }

    /**
     * cette methode calcule le nombre totale de declaration traitees
     * @return
     */
    public int nbrDeclarationTraitees() {
        int nbrTotDecTraitees = 0;
        if(AnalyseurJson.recupererOrdre().equalsIgnoreCase("architectes") ||
                AnalyseurJson.recupererOrdre().equalsIgnoreCase("psychologues") ||
                AnalyseurJson.recupererOrdre().equalsIgnoreCase("Géologues") ||
                AnalyseurJson.recupererOrdre().equalsIgnoreCase("podiatres")){
            nbrTotDecTraitees++;
        }
        return nbrTotDecTraitees ;
    }

    /**
     * cette methode calcule le nombre totale de declaration dont le sexe est homme
     * @return
     */
    public int nbrTotalHomme() {
        int nbrTotDecHommes = 0;
        if(AnalyseurJson.retournerGenre().equalsIgnoreCase("Homme")){
            nbrTotDecHommes++;
        }
        return  nbrTotDecHommes ;
    }

    /**
     * cette methode calcule le nombre totale de declaration dont le sexe est femme
     * @return
     */
    public  int nbrTotalFemme() {
        int nbrTotDecFemmes = 0;
        if(AnalyseurJson.retournerGenre().equalsIgnoreCase("Femme")){
            nbrTotDecFemmes++;
        }
        return  nbrTotDecFemmes ;
    }

    /**
     * cette methode calcule le nombre totale de declaration dont le sexe est inconnu
     * @return
     */
    public  int nbrTotalSexeInconnu() {
        int nbrTotDecSexeInconnu = 0;
        if(AnalyseurJson.retournerGenre().equalsIgnoreCase("Inconnu")){
            nbrTotDecSexeInconnu++;
        }
        return  nbrTotDecSexeInconnu ;
    }

    /**
     * cette methode calcule le nombre total des activites dans les declarations valide
     * @return
     */
    public int nbrTotActivitesDansDecValide() throws ParseException {
        int  nbrTotActivitesDansDec = 0 ;
            if ((AnalyseurJson.recupererOrdre().equalsIgnoreCase("architectes") && objArchitecte.validerExigencesDeFormatArchi())
                    || ((AnalyseurJson.recupererOrdre().equalsIgnoreCase("Géologues") &&  objGeologue.validerExigencesGeo() )
                    || (AnalyseurJson.recupererOrdre().equalsIgnoreCase("psychologues") && objPsycologue.validerExigencesPsy())
                    || AnalyseurJson.recupererOrdre().equalsIgnoreCase("podiatres") && objPodiatre.validerExigencespPod())
            ){
            for( DateCategoHeure element : AnalyseurJson.categoPrise() ) {
                if ((int)element.getHeure() != 0){
                    nbrTotActivitesDansDec ++;
                }
            }

        }


        return nbrTotActivitesDansDec;
    }

    /**
     * cette methode calcule le nombre total de chaque activite dans les declarations valide
     * @param categorie
     * @return
     */
    public  int nbrTotActivitesParCateg (String categorie) throws ParseException {
        int nbrTotActivitesParCateg = 0;
        if ((AnalyseurJson.recupererOrdre().equalsIgnoreCase("architectes") && objArchitecte.validerExigencesDeFormatArchi())
                || ((AnalyseurJson.recupererOrdre().equalsIgnoreCase("Géologues") &&  objGeologue.validerExigencesGeo() )
                || (AnalyseurJson.recupererOrdre().equalsIgnoreCase("psychologues") && objPsycologue.validerExigencesPsy())
                || AnalyseurJson.recupererOrdre().equalsIgnoreCase("podiatres") && objPodiatre.validerExigencespPod())
        ) {

            for (DateCategoHeure element : AnalyseurJson.categoPrise()) {
                if (element.getCategorie().equals(categorie) && (int) element.getHeure() != 0) {
                    nbrTotActivitesParCateg++;
                }
            }
        }

        return nbrTotActivitesParCateg;
    }


    /**
     * cette methode calcule le nombre de declaration valide et complete de architecte
     * @return
     */
    public int nbrtDecValideCompletesArch() throws ParseException {
        int nbrTotDecValidesEtCompletesArchi = 0;
        if (AnalyseurJson.recupererOrdre().equalsIgnoreCase("architectes") && objArchitecte.statusCompletArch())
            nbrTotDecValidesEtCompletesArchi++;
        return nbrTotDecValidesEtCompletesArchi;
    }

    /**
     * cette methode calcule le nombre de declaration valide et complete de geologue
     * @return
     */
    public int nbrtDecValideCompletesGeo() throws ParseException {
        int nbrTotDecValidesEtCompletesGeo = 0;
        if (AnalyseurJson.recupererOrdre().equalsIgnoreCase("Géologues") && objGeologue.statusCompletGeo())
            nbrTotDecValidesEtCompletesGeo++;
        return nbrTotDecValidesEtCompletesGeo;
    }

    /**
     * cette methode calcule le nombre de declaration valide et complete de psychologue
     * @return
     */
    public int nbrtDecValideCompletesPsy() throws ParseException {
        int nbrTotDecValidesEtCompletesPsy = 0;
        if(AnalyseurJson.recupererOrdre().equalsIgnoreCase("psychologues") && objPsycologue.statusCompletPsycho ())
            nbrTotDecValidesEtCompletesPsy++;
        return nbrTotDecValidesEtCompletesPsy;
    }

    /**
     * cette methode calcule le nombre de declaration valide et ncomplete de podiatre
     * @return
     */
    public int nbrTotDecValidesCompletesPod() throws ParseException {
        int nbrTotDecValidesEtCompletesPod = 0;
        if(AnalyseurJson.recupererOrdre().equalsIgnoreCase("podiatres") && objPodiatre.statusCompletPod ()){
            nbrTotDecValidesEtCompletesPod ++ ;
        }
        return nbrTotDecValidesEtCompletesPod;
    }

    /**
     * cette methode calcule le nombre de declaration valide et incomplete de architecte
     * @return
     */
    public int nbrDeclValideIncompleteArch() throws ParseException {
        int nbrTotDecValidesEtIncompletesArchi = 0;
        if (AnalyseurJson.recupererOrdre().equalsIgnoreCase("architectes") && !objArchitecte.statusCompletArch())
            nbrTotDecValidesEtIncompletesArchi++;
        return nbrTotDecValidesEtIncompletesArchi;
    }

    /**
     * cette methode calcule le nombre de declaration valide et incomplete de geologue
     * @return
     */
    public int nbrDeclValideIncompleteGeo() throws ParseException {
        int  nbrTotDecValidesEtIncompletesGeo = 0;
        if ( AnalyseurJson.recupererOrdre().equalsIgnoreCase("Géologues") && !objGeologue.statusCompletGeo())
            nbrTotDecValidesEtIncompletesGeo++;
        return nbrTotDecValidesEtIncompletesGeo;
    }

    /**
     * cette methode calcule le nombre de declaration valide et incomplete de psychologue
     * @return
     */
    public int nbrDeclValideIncompletePsy() throws ParseException {
        int nbrTotDecValidesEtIncompletesPsy = 0;
        if (AnalyseurJson.recupererOrdre().equalsIgnoreCase("psychologues") && !objPsycologue.statusCompletPsycho())
            nbrTotDecValidesEtIncompletesPsy++;
        return nbrTotDecValidesEtIncompletesPsy;
    }

    /**
     * cette methode calcule le nombre de declaration valide et incomplete de podiatre
     * @return
     */
    public int nbrTotDecValidesIncompletesPod() throws ParseException {
        int nbrTotDecValidesEtIncompletesPod = 0;
        if(AnalyseurJson.recupererOrdre().equalsIgnoreCase("podiatres") && !objPodiatre.statusCompletPod ()){
            nbrTotDecValidesEtIncompletesPod ++ ;
        }

        return nbrTotDecValidesEtIncompletesPod ;
    }

    /**
     * cette methode calcule le nombre de declarations avec un numero de permis invalide
     * @return
     */
    public int nbrDeclAvecPermisInvalide() {
        int nbrTotDecSoumisesAvecNumPermisInvalide = 0;
        if((AnalyseurJson.recupererOrdre().equalsIgnoreCase("architectes") &&!objArchitecte.validernumPermis())
                || (AnalyseurJson.recupererOrdre().equalsIgnoreCase("podiatres") && !objPodiatre.validernumPermis())
                || (AnalyseurJson.recupererOrdre().equalsIgnoreCase("psychologues") && !objPsycologue.validernumPermis())
                || (AnalyseurJson.recupererOrdre().equalsIgnoreCase("Géologues") && !objGeologue.validerNumPremis())) {
            nbrTotDecSoumisesAvecNumPermisInvalide++;
        }
        return nbrTotDecSoumisesAvecNumPermisInvalide;
    }


    /**
     * cette methode cree un fichier json pour les calculs de statistique
     * @return
     * @throws ParseException
     * @throws IOException
     */
    public JSONObject modifierFichierStat() throws ParseException {
        JSONObject fichierModifier = new JSONObject();

        fichierModifier.put("Le_nombre_total_de_declaration_traitees ",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_traitees ") + nbrDeclarationTraitees());

        fichierModifier.put("Le_nombre_total_de_declaration_completees ",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_completees ") + nbrDeclarationCompletes());
        fichierModifier.put("Le_nombre_total_de_declaration_incompletes_ou_invalides",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_incompletes_ou_invalides") + nbrDeclarationIncompOuInvalide());
        fichierModifier.put("Le_nombre_total_de_declaration_faite_par_des_hommes",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_faite_par_des_hommes") + nbrTotalHomme());
        fichierModifier.put("Le_nombre_total_de_declaration_faite_par_des_femme",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_faite_par_des_femme") + nbrTotalFemme());
        fichierModifier.put("Le_nombre_total_de_declaration_faite_par_des_gens_de_sexe_inconnu",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_faite_par_des_gens_de_sexe_inconnu") + nbrTotalSexeInconnu());
        fichierModifier.put("Le_nombre_total_activites_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_total_activites_dans_les_declaration_valide") + nbrTotActivitesDansDecValide());
        fichierModifier.put("Le_nombre_activites_par_cours_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_cours_dans_les_declaration_valide") + nbrTotActivitesParCateg("cours"));
        fichierModifier.put("Le_nombre_activites_par_projet de recherche_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_projet de recherche_dans_les_declaration_valide") + nbrTotActivitesParCateg("projet de recherche"));
        fichierModifier.put("Le_nombre_activites_par_groupe de discussion_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_groupe de discussion_dans_les_declaration_valide") + nbrTotActivitesParCateg("groupe de discussion"));
        fichierModifier.put("Le_nombre_activites_par_conférence_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_conférence_dans_les_declaration_valide") + nbrTotActivitesParCateg("conférence"));
        fichierModifier.put("Le_nombre_activites_par_atelier_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_atelier_dans_les_declaration_valide") + nbrTotActivitesParCateg("atelier"));
        fichierModifier.put("Le_nombre_activites_par_séminaire_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_séminaire_dans_les_declaration_valide") + nbrTotActivitesParCateg("séminaire"));
        fichierModifier.put("Le_nombre_activites_par_colloque_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_colloque_dans_les_declaration_valide") + nbrTotActivitesParCateg("colloque"));
        fichierModifier.put("Le_nombre_activites_par_lecture dirigée_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_lecture dirigée_dans_les_declaration_valide") + nbrTotActivitesParCateg("lecture dirigée"));
        fichierModifier.put("Le_nombre_activites_par_rédaction professionnelle_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_rédaction professionnelle_dans_les_declaration_valide") + nbrTotActivitesParCateg("rédaction professionnelle"));
        fichierModifier.put("Le_nombre_activites_par_présentation_dans_les_declaration_valide",
                getJsonObjStat().getInt("Le_nombre_activites_par_présentation_dans_les_declaration_valide") + nbrTotActivitesParCateg("présentation"));
        fichierModifier.put("Le_nombre_total_de_declaration_valides_et_completes_de_Architecte",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_valides_et_completes_de_Architecte") + nbrtDecValideCompletesArch());
        fichierModifier.put("Le_nombre_total_de_declaration_valides_et_completes_de_Geologue",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_valides_et_completes_de_Geologue") + nbrtDecValideCompletesGeo());
        fichierModifier.put("Le_nombre_total_de_declaration_valides_et_completes_de_Psycologue",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_valides_et_completes_de_Psycologue") + nbrtDecValideCompletesPsy());
        fichierModifier.put("Le_nombre_total_de_declaration_valides_et_completes_de_Podiatre",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_valides_et_completes_de_Podiatre") + nbrTotDecValidesCompletesPod());
        fichierModifier.put("Le_nombre_total_de_declaration_valides_et_incompletes_de_Architecte",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_valides_et_incompletes_de_Architecte") + nbrDeclValideIncompleteArch());
        fichierModifier.put("Le_nombre_total_de_declaration_valides_et_incompletes_de_Geologue",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_valides_et_incompletes_de_Geologue") + nbrDeclValideIncompleteGeo());
        fichierModifier.put("Le_nombre_total_de_declaration_valides_et_incompletes_de_Psycologue",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_valides_et_incompletes_de_Psycologue") + nbrDeclValideIncompletePsy());
        fichierModifier.put("Le_nombre_total_de_declaration_valides_et_incompletes_de_Podiatre",
                getJsonObjStat().getInt("Le_nombre_total_de_declaration_valides_et_incompletes_de_Podiatre") + nbrTotDecValidesIncompletesPod());
        fichierModifier.put("Le_nombre_de_declarations_soumises_avec_un_numero_de_permis_invalide",
                getJsonObjStat().getInt("Le_nombre_de_declarations_soumises_avec_un_numero_de_permis_invalide") + nbrDeclAvecPermisInvalide());

        return fichierModifier;
    }

    /**
     * cette methode reinitialise le fichier statistique.json
     * @return
     */
    public JSONObject initialiserFichierStat() {
        JSONObject fichierInitialiser = new JSONObject();

        fichierInitialiser.put("Le_nombre_total_de_declaration_traitees ",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_completees ",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_incompletes_ou_invalides",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_faite_par_des_hommes",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_faite_par_des_femme",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_faite_par_des_gens_de_sexe_inconnu",0);

        fichierInitialiser.put("Le_nombre_total_activites_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_cours_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_projet de recherche_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_groupe de discussion_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_conférence_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_atelier_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_séminaire_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_colloque_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_lecture dirigée_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_rédaction professionnelle_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_activites_par_présentation_dans_les_declaration_valide",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_valides_et_completes_de_Architecte",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_valides_et_completes_de_Geologue",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_valides_et_completes_de_Psycologue",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_valides_et_completes_de_Podiatre",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_valides_et_incompletes_de_Architecte",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_valides_et_incompletes_de_Geologue",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_valides_et_incompletes_de_Psycologue",0);

        fichierInitialiser.put("Le_nombre_total_de_declaration_valides_et_incompletes_de_Podiatre",0);

        fichierInitialiser.put("Le_nombre_de_declarations_soumises_avec_un_numero_de_permis_invalide",0);

        return fichierInitialiser ;
    }

    /**
     * cette methode sauvegarde les resultats de statistique dans un fichier json
     * @param filePath
     * @throws IOException
     * @throws ParseException
     */
    public  void sauvegarderStat(JSONObject jsonObject,String filePath) throws IOException, ParseException {
        FileWriter writer = new FileWriter (filePath);
        writer.write(jsonObject.toString(2));
        writer.flush();
        writer.close();
    }

}

