
    abstract class Sened {

        String basliq;

        public Sened(String basliq) {
            this.basliq = basliq;
            System.out.println("Sənəd yaradıldı: " + basliq);
        }

        public abstract void capEt();
    }

