public class Main {
    public static void main(String[] args) {

        PDFSened pdf = new PDFSened("Diplom işi");
        pdf.capEt();

        System.out.println();

        WordSened word = new WordSened("Asan imza kodları");
        word.capEt();
    }
}