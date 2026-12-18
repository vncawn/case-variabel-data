package VariabelData;

public class SplitBill {
    public static void main(String[] args) {
        double totalPesanan = 345000;
        double persenLayanan = 0.05;
        double uangTip = 20000;
        int jumlahOrang = 5;

        double biayaLayanan = totalPesanan * persenLayanan;
        double totalTagihan = totalPesanan + biayaLayanan + uangTip;
        double bayarPerOrang = totalTagihan / jumlahOrang;


        System.out.println("Total Pesanan: Rp "+ totalPesanan);
        System.out.println("Biaya Layanan (5%%) : Rp "+ biayaLayanan);
        System.out.println("Uang Tip: Rp %"+ uangTip);
        System.out.println("Total Keseluruhan: Rp "+ totalTagihan);
        System.out.println("Bayar per Orang: Rp "+ bayarPerOrang);
    }
}
