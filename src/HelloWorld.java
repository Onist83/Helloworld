public class HelloWorld {
    public static void main(String[] args) {

        //commentaire pour une ligne

        /*Commentaire sur
        plusieurs lignes*/


        //Type primitif
        //nombre entier
        int number = 40;
        //nombre décimal
        double decimal = 2.65;
        //boolean ne peut etre que vrai ou faux
        boolean vrai = true;
        boolean faux = false;
        // char caractere minuscule ou majuscule
        char a = 'A';


        //string type non primitif
        String nom = "Tanguy";

        //Exemple
        nom = "Juan";
        int age = 17;
        boolean etudiant = true;
        int addition = age + age;


        //Concatenation de text
        System.out.println("Nom: " + nom + " Age: " + age + " Etudiant: " + etudiant);
        System.out.println("Nom: " + nom);
        System.out.println("Age: " + age + " " + age);
        System.out.println(age + age);
        System.out.println("Age: " + addition);
        System.out.println("Etudiant: " + etudiant);

        System.out.println(nom);
        System.out.println(a);
        System.out.println(vrai);
        System.out.println(faux);
        System.out.println(decimal);
        System.out.println(number);
        System.out.println("HelloWorld");
    }
}
