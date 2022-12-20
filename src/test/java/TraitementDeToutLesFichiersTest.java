import net.sf.json.JSONException;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.*;

class TraitementDeToutLesFichiersTest {

    @Test
    void traiterFichierJson() {

            assertThrows(ParseException.class, () -> {
                TraitementDeToutLesFichiers.traiterFichierJson( "src/main/resources/declaration.json",
                        "src/main/resources/resultat.json");
                });
        assertThrows(FileNotFoundException.class, () -> {
            TraitementDeToutLesFichiers.traiterFichierJson( "src/main/resources/declaration.json",
                    "src/main/resources/resultat.json");
        });
        assertThrows(IOException.class, () -> {
            TraitementDeToutLesFichiers.traiterFichierJson( "src/main/resources/declaration.json",
                    "src/main/resources/resultat.json");
        });
        assertThrows(ParseException.class, () -> {
            TraitementDeToutLesFichiers.traiterFichierJson( "src/main/resources/declaration.json",
                    "src/main/resources/resultat.json");
        });
        assertThrows(JSONException.class, () -> {
            TraitementDeToutLesFichiers.traiterFichierJson( "src/main/resources/declaration.json",
                    "src/main/resources/resultat.json");
        });
        }
    }