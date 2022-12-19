import net.sf.json.JSONException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;

public class TraitementDeToutLesFichiers {

   public static void traiterFichierJson( String fichierEntree, String fichierSortie) throws ParseException {
       Statistiques stat = new Statistiques("src/main/resources/Statistique.json");
       AnalyseurJson fichier = new AnalyseurJson(fichierEntree);
       Psychologue psycho = new Psychologue();
       Geologues geo = new Geologues();
       Architecte archi = new Architecte();
       Podiatre podiaObj = new Podiatre();
       try {

           fichier.recupererJson();
           stat.recupererJsonStat();
           String ordre = fichier.recupererOrdre();
           if (ordre.equalsIgnoreCase("psychologues")) {

               fichier.sauvegarder(psycho.creerFichierDeSortie(), fichierSortie);

               stat.sauvegarderStat(stat.modifierFichierStat(), "src/main/resources/Statistique.json");
           } else if (ordre.equalsIgnoreCase("Géologues")) {

               fichier.sauvegarder(geo.creerFichierDeSortie(), fichierSortie);

               stat.sauvegarderStat(stat.modifierFichierStat(), "src/main/resources/Statistique.json");
           } else if (ordre.equalsIgnoreCase("architectes")) {

               fichier.sauvegarder(archi.creationDeFichierDeSortieArch(), fichierSortie);
               System.out.println(archi.calculeTotaleCycleArch());
               System.out.println(fichier.categoPrise());
               System.out.println(fichier.calculerHeuresPrincipales());
               stat.sauvegarderStat(stat.modifierFichierStat(), "src/main/resources/Statistique.json");
           } else if (ordre.equalsIgnoreCase("podiatre")) {

               fichier.sauvegarder(podiaObj.creerFichierDeSortiePod(), fichierSortie);

               stat.sauvegarderStat(stat.modifierFichierStat(), "src/main/resources/Statistique.json");

           } else {
               fichier.sauvegarder(fichier.creerFichierSortieOrdreInvalide(), fichierSortie);

           }

       } catch (
               FileNotFoundException e) {
           System.err.print("Erreur : chemin invalide ou fichier JSON mal formé ...!");

       } catch (
               IOException e) {
           System.err.print("Erreur d'entrée/sortie ...!");

       } catch (
               ParseException e) {
           System.err.print("Erreur d'analyse du fichier ...!");

       } catch (
               JSONException e) {
           System.err.print("Erreur : fichier Json invalide ...!");

       }
   }
}





