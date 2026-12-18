package VariabelData;

public class KedaiKopi {
    public static void main(String[] args) {
        String namaPelanggan = "Budi";
        int jmlKopi = 4;
        double hargaKopi = 18500;
        int jmlDonat = 2;
        double hargaDonat = 5000;
        double diskonTumblr = 2000;
        double pajak = 0.11;

        double totalKopi = jmlKopi * hargaKopi;
        double totalDonat = jmlDonat * hargaDonat;
        double totalAkhir = totalKopi + totalDonat;
        double besarPajak = totalAkhir * pajak;
        double totalAkhirBelanja = totalAkhir + besarPajak - diskonTumblr;

        System.out.println("Nama Pelanggan: " + namaPelanggan);
        System.out.println("Besar Pajak yang HArus Dibayar: " + besarPajak);
        System.out.println("Total Akhir yang HArus Dibayar: " + totalAkhirBelanja);


    }
}
