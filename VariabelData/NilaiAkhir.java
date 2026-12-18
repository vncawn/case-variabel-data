package VariabelData;

public class NilaiAkhir {
    public static void main(String[] args) {
        String nama = "Siti";
        String nim = "2024001";
        double nilaiTugas = 85;
        double nilaiUTS = 78;
        double nilaiUAS = 90;

        double nilaiAkhir = (nilaiTugas * 0.30) + (nilaiUTS * 0.30) + (nilaiUAS * 0.40);

        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Nilai Akhir: " + nilaiAkhir);
    }
}
