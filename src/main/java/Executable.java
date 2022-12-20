
/**
 * Cette classe permet d'executer le logiciel
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 20 decembre 2022
 */

import java.io.IOException;
import java.text.ParseException;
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
                TraitementDeToutLesFichiers.traiterFichierJson(args[0], args[1]);

            }
        }
    }

}