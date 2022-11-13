/**
 * Cette classe fait la manipulation d'un fichier JSON en suivant les exigences du projet Sprint 2 et quelque exigences du sprint 1
 * du cours INF2050.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 13 novembre 2022
 */

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


class AnnalyseursArgsTest {

    @Test
    void estValide() {
        String [] args1 = new String[1];
        String [] args2 = new String[2];
        String [] args3 = new String[0];
        String [] args4 = new String[3];

        Assertions.assertTrue(AnnalyseursArgs.estValide(args4));
    }
}