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
                String cycleArchi = archi.recupererCycle();
                if (ordre.equalsIgnoreCase("psychologues")) {
                    fichier.sauvegarder(psycho.creerFichierDeSortie(),args[1]);
                } else if (ordre.equalsIgnoreCase("Géologues")) {
                    fichier.sauvegarder(geo.creerFichierDeSortie(),args[1]);
                } else if (ordre.equalsIgnoreCase("architectes")) {
                    if (cycleArchi.equals(Architecte.LISTE_CYCLE.get(0))) {
                        fichier.sauvegarder(archi.creationDeFichierDeSortieArch(cycleArchi),args[1]);
                    } else if (cycleArchi.equals(Architecte.LISTE_CYCLE.get(1))) {
                        fichier.sauvegarder(archi.creationDeFichierDeSortieArch(cycleArchi),args[1]);
                    } else if (cycleArchi.equals(Architecte.LISTE_CYCLE.get(2))) {
                        fichier.sauvegarder(archi.creationDeFichierDeSortieArch(cycleArchi),args[1]);
                    } else {
                        throw new JSONException();
                        //fichier.sauvegarder(archi.creerFichierSortieCycleInvalide(cycleArchi),args[1]);
                    }
                } else {
                    throw new JSONException();
                    //fichier.sauvegarder(fichier.creerFichierSortieOrdreInvalide(),args[1]);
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
            } catch (JSONException e) {
                System.err.print("Erreur : fichier Json invalide ...!");
                System.exit(-1);
            }
        }
    }
}