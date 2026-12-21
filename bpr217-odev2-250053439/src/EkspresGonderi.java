public class EkspresGonderi extends Gonderi {
    private boolean ayniGun;

    public EkspresGonderi(String takipNo, String gonderen, String alici, double agirlikKg, boolean ayniGun) {
        super(takipNo, gonderen, alici, agirlikKg);
        this.ayniGun = ayniGun;
    }

    public boolean isAyniGun() {
        return ayniGun;
    }

    @Override
    public double ucretHesapla() {
        double temelUcret = 70.0 + agirlikUcreti(12.0);
        if (ayniGun) {
            return temelUcret + 50.0;
        }
        return temelUcret;
    }

    @Override
    public int teslimGunu() {
        return ayniGun ? 0 : 1;
    }

    @Override
    public String toString() {
        String ayniGunMetni = ayniGun ? "Evet" : "Hayır";
        return super.toString() + " | Tür: Ekspres (Aynı Gün: " + ayniGunMetni + ")";
    }
}