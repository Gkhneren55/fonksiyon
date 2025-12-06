class Main {
    static int indirimOrani(double fiyat) {
        if (fiyat < 1000) return 0;
        else if (fiyat < 3000) return 5;
        else if (fiyat < 6000) return 10;
        else return 15;
    }
    static void main() {
        double fiyat = 2000;

        int indirim = indirimOrani(fiyat);
        System.out.println("Fiyat: " + fiyat + " TL, İndirim oranı: %" + indirim);
    }
}




