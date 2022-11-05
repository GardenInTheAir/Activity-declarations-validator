
import net.sf.json.JSONException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;

public class Executable {

    public static void main (String [] args) throws  ProjetException, ParseException {

        if (AnnalyseursArgs.estValide(args)) {
            AnalyseurJson fichier = new AnalyseurJson("declaration.json");
            try {
                fichier.recupererJson();
                fichier.sauvegarder(fichier.creationDeFichierDeSortie(),"resultat.json");
            } catch (FileNotFoundException e) {
                throw new ProjetException("Erreur : chemin invalide ou fichier JSON mal formé....!");
            } catch (IOException e) {
                throw new ProjetException("Erreur d'entrée sortie....");
            } catch (ParseException e) {
                throw new ProjetException("Erreur d'analyse du fichier...");
            } catch (JSONException e) {
                throw new ProjetException("Erreur : fichier Json invalide...");
            }
        }
    }
}