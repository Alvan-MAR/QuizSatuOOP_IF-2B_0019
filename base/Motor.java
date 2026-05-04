package base;

public class Motor extends Lokomotif {
    private String jenisMesin;
    private double kapasitasTangki;
    public Motor(String namaPemilik, String namaKendaraan, String nomorPolisi, String merek, String tahunProduksi, String statusServis, String jenisMesin, double kapasitasTangki){
        super(namaPemilik, namaKendaraan, nomorPolisi, merek, tahunProduksi, statusServis);
        this.jenisMesin = jenisMesin;
        this.kapasitasTangki = kapasitasTangki;
    }

    @Override
    public void tampilkanData(){
        System.out.println("==============================");
        super.tampilkanData();
        System.out.println("Jenis Mesin: " + jenisMesin);
        System.out.println("Kapasitas Tangki: " + kapasitasTangki);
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
