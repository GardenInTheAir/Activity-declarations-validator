import net.sf.json.JSONException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;

public class Executable {

    public static void main (String [] args) throws ParseException, IOException {
        Statistiques stat = new Statistiques("src/main/resources/Statistique.json");

        stat.recupererJsonStat();
        if (AnnalyseursArgs.estValide(args) ) {

            if (args[0].equals("-S")) {

                System.out.println(stat.getJsonObjStat().toString(1));

            } else if (args[0].equals("-SR")) {
                stat.sauvegarderStat(stat.initialiserFichierStat(), "src/main/resources/Statistique.json");

            } else {

                AnalyseurJson fichier = new AnalyseurJson(args[0]);
                Psychologue psycho = new Psychologue();
                Geologues geo = new Geologues();
                Architecte archi = new Architecte();
                Podiatre podiaObj = new Podiatre() ;
                try {

                    fichier.recupererJson();

                    String ordre = fichier.recupererOrdre();
                    if (ordre.equalsIgnoreCase("psychologues")) {

                        fichier.sauvegarder(psycho.creerFichierDeSortie(), args[1]);

                        stat.sauvegarderStat(stat.modifierFichierStat(), "src/main/resources/Statistique.json");
                    } else if (ordre.equalsIgnoreCase("Géologues")) {

                        fichier.sauvegarder(geo.creerFichierDeSortie(), args[1]);

                        stat.sauvegarderStat(stat.modifierFichierStat(), "src/main/resources/Statistique.json");
                    } else if (ordre.equalsIgnoreCase("architectes")) {

                        fichier.sauvegarder(archi.creationDeFichierDeSortieArch(), args[1]);
                        System.out.println(archi.calculeTotaleCycleArch());
                        System.out.println(fichier.categoPrise());
                        System.out.println(fichier.calculerHeuresPrincipales());
                        stat.sauvegarderStat(stat.modifierFichierStat(), "src/main/resources/Statistique.json");
                    }else if (ordre.equalsIgnoreCase("podiatre")){

                        fichier.sauvegarder(podiaObj.creerFichierDeSortiePod(), args[1]);

                        stat.sauvegarderStat(stat.modifierFichierStat(), "src/main/resources/Statistique.json");

                    } else {
                        fichier.sauvegarder(fichier.creerFichierSortieOrdreInvalide(), args[1]);

                    }

                } catch (FileNotFoundException e) {
                    System.err.print("Erreur : chemin invalide ou fichier JSON mal formé ...!");

                } catch (IOException e) {
                    System.err.print("Erreur d'entrée/sortie ...!");

                } catch (ParseException e) {
                    System.err.print("Erreur d'analyse du fichier ...!");

                } catch (JSONException e) {
                    System.err.print("Erreur : fichier Json invalide ...!");

                }
            }
        }
    }

}