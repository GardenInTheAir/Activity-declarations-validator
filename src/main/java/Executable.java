import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;

public class Executable {

    public static void main (String [] args) throws  ProjetException, ParseException {

        if (AnnalyseursArgs.estValide(args)) {
            AnalyseurJson fichier = new AnalyseurJson(args[0]);
            psychologue psycho = new psychologue();
            try {
                fichier.recupererJson();
                String ordre = fichier.recupererOrdre();
                if (ordre.equals("psychologues")) {
                    psycho.sauvegarder(psycho.creerFichierDeSortie(),args[1]);
                }
            } catch (FileNotFoundException e) {
                System.err.print("Erreur : chemin invalide ou fichier JSON mal formé....!");
                throw new ProjetException("Erreur : chemin invalide ou fichier JSON mal formé....!");
            } catch (IOException e) {
                throw new ProjetException("Erreur d'entrée sortie....");
            } /*catch (ParseException e) {
                throw new ProjetException("Erreur d'analyse du fichier...");
            } /*catch (JSONException e) {
                throw new ProjetException("Erreur : fichier Json invalide...");
            }*/
        }
    }
}