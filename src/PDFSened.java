public class PDFSened extends Sened {

    public PDFSened(String basliq) {
        super(basliq);
    }

    @Override
    public void capEt() {
        System.out.println("PDF sənədi çap olunur: " + basliq);
    }
}
