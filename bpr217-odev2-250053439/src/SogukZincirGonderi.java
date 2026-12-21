public class SogukZincirGonderi extends Gonderi {
    private int minSicaklik;

    public SogukZincirGonderi(String takipNo, String gonderen, String alici, double agirlikKg, int minSicaklik) {
        super(takipNo, gonderen, alici, agirlikKg);
        if (minSicaklik < -25 || minSicaklik > 8) {
            throw new IllegalArgumentException("Minimum sıcaklık -25 ile 8 °C arasında olmalıdır: " + minSicaklik);
        }
        this.minSicaklik = minSicaklik;
    }

    public int getMinSicaklik() {
        return minSicaklik;
    }

    @Override
    public double ucretHesapla() {
        double temelUcret = 60.0 + agirlikUcreti(10.0);
        if (minSicaklik < 0) {
            return temelUcret + 80.0;
        }
        return temelUcret + 40.0;
    }

    @Override
    public int teslimGunu() {
        return 2;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tür: Soğuk Zincir (Min: " + minSicaklik + "°C)";
    }
}