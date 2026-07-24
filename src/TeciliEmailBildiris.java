public class TeciliEmailBildiris extends EmailBildiris {

    @Override
    public void gonder() {
        super.gonder(); // EmailBildiris-in metodunu çağırır
        System.out.println("Emailin təcili olduğu qeyd edildi.");
    }
}
