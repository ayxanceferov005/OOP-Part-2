public class Main {
    public static void main(String[] args) {

        Depozit d = new Depozit();
        Kredit k = new Kredit();

        d.balansGoster();
        d.faizHesabla();

        System.out.println();

        k.balansGoster();
        k.faizHesabla();
    }
}