public class Menecer extends Isci {
    int komandaSayi;

    public Menecer(String ad, int komandaSayi) {
        super(ad); // Ata class-ın konstruktorunu çağırır
        this.komandaSayi = komandaSayi;
    }

    public void melumatGoster() {
        System.out.println("Ad: " + ad);
        System.out.println("Komanda sayı: " + komandaSayi);
    }
}
