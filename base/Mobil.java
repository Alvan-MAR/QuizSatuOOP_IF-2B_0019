package base;

public class Mobil extends Lokomotif {
    private int jumlahPintu;
    private double kapasitasTangki;
    public Mobil(String namaPemilik, String namaKendaraan, String nomorPolisi, String merek, String tahunProduksi, String statusServis, int jumlahPintu, double kapasitasTangki){
        super(namaPemilik, namaKendaraan, nomorPolisi, merek, tahunProduksi, statusServis);
        this.jumlahPintu = jumlahPintu;
        this.kapasitasTangki = kapasitasTangki;
    }
    @Override
    public void tampilkanData(){
        System.out.println("==============================");
        super.tampilkanData();
        System.out.println("Jumlah Pintu: " + jumlahPintu);
        System.out.println("Kapasitas Tangki: " + kapasitasTangki + " Liter");
        System.out.println("==============================");
    }

    public void ambilKendaraan(String namaPemilik){
        if(namaPemilik.equalsIgnoreCase(getNamaPemilik())){
            System.out.println("==============================");
            System.out.println("Data Sesuai");
            super.tampilkanData();
            System.out.println("Terima Kasih Sudah Menggunakan Jasa Servis Kendaraan Kami Bapak/Ibu " + namaPemilik);
            System.out.println("==============================");
        }
        else{
            System.out.println("==============================");
            System.out.println("Maaf, Anda Bukan Pemilik Kendaraan Ini");
            System.out.println("==============================");
        }
    }
}
