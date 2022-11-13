/**
 * Cette classe permet une verification des argument utilisé 
 * dans la classe Executable.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 13 novembre 2022
 */
public class AnnalyseursArgs {
    public static boolean estValide(String[] args) {
        boolean argumentValide = true ;
        if (args.length != 2) {
            argumentValide = false;
            System.err.print("Erreur : Verifier si le nombre des arguments est exactement 2 ...");
            System.exit(-1);
        }
        return argumentValide;
    }

}
