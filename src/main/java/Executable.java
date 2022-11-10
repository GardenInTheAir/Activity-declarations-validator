import net.sf.json.JSONException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Executable {
     //SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    //private final Date DATE_AVANT = dateFormat.parse("2021-04-31");
    //private final Date DATE_APRES = dateFormat.parse("2023-04-02");

    public static void main(String[] args) throws  ParseException {

        if (AnnalyseursArgs.estValide(args)) {

            AnalyseurJson fichier = new AnalyseurJson(args[0]);
            Architecte fichierArch = new Architecte();
            // psychologue psycho = new psychologue();
            // Geologues geo = new Geologues();
            try {

                fichier.recupererJson();


                System.out.println("permis : " + fichier.validerNumero_De_Permis());

                System.out.println("cycle valide : " + fichier.validerCycle(Architecte.LISTE_CYCLE.get(1)));
                System.out.println("cycle est complet : "+fichierArch.statusCompletArch());
                String ordre = fichier.recupererOrdre();
                System.out.println("message de cycle invalide : "+ fichierArch.msgErreurCycleArchInvalide());
                System.out.println( "la validation de la format de fichier :" + fichierArch.validerFormatEtExigenceArch ());
                // if (ordre.equalsIgnoreCase("psychologues")) {
                //psycho.sauvegarder(psycho.creerFichierDeSortie(), args[1]);
                //} else if (ordre.equalsIgnoreCase("Geologues")) {
                //geo.sauvegarder(geo.creerFichierDeSortie(), args[1]);
                if (ordre.equalsIgnoreCase("architectes")) {

                    fichier.sauvegarder(fichierArch.creationDeFichierDeSortieArch(), args[1]);

                }
            } catch (FileNotFoundException e) {
                System.err.print("Erreur : chemin invalide ou fichier JSON mal formé....!");
                System.exit(-1);
            } catch (IOException e) {
                System.err.print("Erreur d'entrée sortie....");
                System.exit(-1);
            } catch (ParseException e) {
                System.err.print("Erreur d'analyse du fichier...");
                System.exit(-1);
            } catch (JSONException e) {
                System.err.print("Erreur : fichier Json invalide...");
                System.exit(-1);
            }
        }
    }