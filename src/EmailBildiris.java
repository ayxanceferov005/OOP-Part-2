public class EmailBildiris extends Bildiris {

    @Override
    public void gonder() {
        super.gonder(); // Ata class-ın metodunu çağırır
        System.out.println("Email bildirişi göndərildi.");
    }
}
