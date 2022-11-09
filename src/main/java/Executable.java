import net.sf.json.JSONException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;

public class Executable {

    public static void main (String [] args) throws  ProjetException, ParseException {

        if (AnnalyseursArgs.estValide(args)) {
            AnalyseurJson fichier = new AnalyseurJson(args[0]);
            psychologue psycho = new psychologue();
            Geologues geo = new Geologues();
            String ordre = fichier.recupererOrdre();
            try {
                fichier.recupererJson();

                if (ordre.equalsIgnoreCase("psychologues")) {

                    psycho.sauvegarder(psycho.creerFichierDeSortie(), args[1]);
                }
                else if (ordre.equalsIgnoreCase("Geologues")) {

                    geo.sauvegarder(geo.creerFichierDeSortie(), args[1]);
                }
                else if (ordre.equalsIgnoreCase("architectes")) {

                    geo.sauvegarder(geo.creerFichierDeSortie(), args[1]);

                }
            } catch (FileNotFoundException e) {
                System.err.print("Erreur : chemin invalide ....!");
            } catch (NullPointerException e) {
                throw new ProjetException("Erreur : un objet est absent dans le fichier Json...");
            } catch (IOException e) {
                throw new ProjetException("Erreur d'entrée sortie....");
            } catch (ParseException e) {
                throw new ProjetException("Erreur inattendu lors d l'analyse du fichier...");
            } catch (JSONException e) {
                throw new ProjetException("Erreur : fichier Json invalide...");
            }
        }
    }
}