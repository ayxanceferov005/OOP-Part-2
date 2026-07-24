public class WordSened extends Sened {

    public WordSened(String basliq) {
        super(basliq);
    }

    @Override
    public void capEt() {
        System.out.println("Word sənədi çap olunur: " + basliq);
    }
}
