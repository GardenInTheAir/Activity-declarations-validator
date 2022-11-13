/**
 * Cette classe fait la manipulation d'un fichier JSON en suivant les exigences du projet Sprint 1 et quelques exigences
 * du Sprint 2 du cours INF2050.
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
                String ordre = fichier.recupererOrdre();
                if (ordre.equalsIgnoreCase("psychologues")) {
                    fichier.sauvegarder(psycho.creerFichierDeSortie(),args[1]);
                } else if (ordre.equalsIgnoreCase("Géologues")) {
                    fichier.sauvegarder(geo.creerFichierDeSortie(),args[1]);
                } else if (ordre.equalsIgnoreCase("architectes")) {
                    fichier.sauvegarder(archi.creationDeFichierDeSortieArch(), args[1]);
                } else {
                    fichier.sauvegarder(fichier.creerFichierSortieOrdreInvalide(),args[1]);
                }
            } catch (FileNotFoundException e) {
                System.err.print("Erreur : chemin invalide ...!");
                System.exit(-1);
            } catch (IOException e) {
                System.err.print("Erreur d'entrée/sortie ...!");
                System.exit(-1);
            } catch (ParseException e) {
                System.err.print("Erreur d'analyse du fichier ...!");
                System.exit(-1);
            } catch (JSONException e) {
                System.err.print("Erreur : fichier Json invalide ...!");
                System.exit(-1);
            }
        }
    }
}