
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
                TraitementDeToutLesFichiers.traiterFichierJson(args[0], args[1]);

            }
        }
    }

}