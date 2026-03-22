public class MainTime {
    public static void main(String[] args) {

        Atleta atleta = new Atleta(1, "Lucas Dias", "Ala");

        Time time = new Time(1, "Franca Basquete", "Helinho");

        time.contratarAtleta(atleta);

        System.out.println("Antes de remover o time:");
        System.out.println(atleta);
        System.out.println(time);

        time = null;

        System.out.println("\nDepois de remover o time:");

        System.out.println(atleta);
    }
}