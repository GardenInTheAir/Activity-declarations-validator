/**
 * Cette classe fait la manipulation d'un fichier JSON en suivant les exigences du projet Sprint 2 et quelque exigences du sprint 1
 * du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 13 novembre 2022
 */

import net.sf.json.JSONException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;

public class Executable {

    public static void main (String [] args) throws ParseException {

        if (AnnalyseursArgs.estValide(args)) {
            AnalyseurJson fichier = new AnalyseurJson(args[0]);
            Psychologue psycho = new Psychologue();
            Geologues geo = new Geologues();
            Architecte archi = new Architecte();

            try {
                fichier.recupererJson();
                String ordre = AnalyseurJson.recupererOrdre();
                String cycleArchi = Architecte.recupererCycle();

                if (ordre.equalsIgnoreCase("psychologues")) {

                    AnalyseurJson.sauvegarder(psycho.creerFichierDeSortie(),args[1]);
                }
                else if (ordre.equalsIgnoreCase("Géologues")) {

                    AnalyseurJson.sauvegarder(geo.creerFichierDeSortie(),args[1]);
                }
                else if (ordre.equalsIgnoreCase("architectes")) {

                    if (cycleArchi.equals(Architecte.LISTE_CYCLE.get(0))) {

                        AnalyseurJson.sauvegarder(Architecte.creationDeFichierDeSortieArch(cycleArchi),args[1]);
                    }
                    else if (cycleArchi.equals(Architecte.LISTE_CYCLE.get(1))) {

                        AnalyseurJson.sauvegarder(Architecte.creationDeFichierDeSortieArch(cycleArchi),args[1]);
                    }
                    else if (cycleArchi.equals(Architecte.LISTE_CYCLE.get(2))) {

                        AnalyseurJson.sauvegarder(Architecte.creationDeFichierDeSortieArch(cycleArchi),args[1]);
                    }
                }
            } catch (FileNotFoundException e) {
                System.err.print("Erreur : chemin invalide ou fichier JSON mal formé ...!");
                System.exit(-1);
            } catch (IOException e) {
                System.err.print("Erreur d'entrée/sortie ...!");
                System.exit(-1);
            } catch (ParseException e) {
                System.err.print("Erreur d'analyse du fichier ...!");
                System.exit(-1);
            } catch (JSONException e){
                System.err.print("Erreur Manque d'un champ ...!");
                System.exit(-1);
            }
        }
    }
}