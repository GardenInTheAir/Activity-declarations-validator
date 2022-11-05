
import org.json.JSONException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Executable {
     //SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    //private final Date DATE_AVANT = dateFormat.parse("2021-04-31");
    //private final Date DATE_APRES = dateFormat.parse("2023-04-02");

    public Executable() throws ParseException {
    }

    public static void main(String[] args) throws ProjetException, ParseException {

        if (AnnalyseursArgs.estValide(args)) {
            AnalyseurJson fichier = new AnalyseurJson("src/main/resources/declaration.json");
            Geologues geo = new Geologues();
            try {
                fichier.recupererJson();
                System.out.println( geo.calculerHeuresProjetDeRech());
                System.out.println( geo.calculerHeuresCours());
                System.out.println( geo.calculerHeuresGroupeDeDiscussion());
                System.out.println(geo.msgErreurCategoCours());
            } catch (FileNotFoundException e) {
                throw new ProjetException("Erreur : chemin invalide ou fichier JSON mal formé....!");
            } catch (IOException e) {
                throw new ProjetException("Erreur d'entrée sortie....");
            } /*catch (ParseException e) {
                throw new ProjetException("Erreur d'analyse du fichier...");
                /*} *//*catch (JSONException e) {
                throw new ProjetException("Erreur : fichier Json invalide...");*//*
            }*/
            }
        }
    }