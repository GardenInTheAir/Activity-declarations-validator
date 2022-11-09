/**
 * Cette classe permet une verification des argument utilisé 
 * dans la classe Executable.
 * @auteurs : Fatima Zahra Kabbou, Hassina Hamadache, Nour Abdou.
 * @date : 9 octobre 2022
 */
public class AnnalyseursArgs {
    public static boolean estValide(String[] args) throws ProjetException {
        boolean argumentValide = true ;
        if (args.length != 2) {
            argumentValide = false;
            throw new ProjetException("Erreur verifier si le nombre des argument est exactement 2....");
        }
        return argumentValide;
    }

}
