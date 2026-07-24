public class Main {
    public static void main(String[] args) {

        Bildiris b = new Bildiris();
        EmailBildiris e = new EmailBildiris();
        TeciliEmailBildiris t = new TeciliEmailBildiris();

        System.out.println("Bildiriş");
        b.gonder();

        System.out.println("\nEmail Bildirişi");
        e.gonder();

        System.out.println("\nTəcili Email Bildirişi");
        t.gonder();
    }
}