package base;

public class Lokomotif {
    private String namaPemilik, namaKendaraan, nomorPolisi, merek, tahunProduksi, statusSevis;

    public Lokomotif(String namaPemilik, String namaKendaraan, String nomorPolisi, String merek, String tahunProduksi, String statusServis){
        this.namaPemilik = namaPemilik;
        this.namaKendaraan = namaKendaraan;
        this.nomorPolisi = nomorPolisi;
        this.merek = merek;
        this.tahunProduksi = tahunProduksi;
        this.statusSevis = statusServis;
    }

    public String getNamaPemilik(){
        return namaPemilik;
    }

    public void tampilkanData(){
        System.out.println("Nama Pemilik: " + namaPemilik);
        System.out.println("Nama Kendaraan: " + namaKendaraan);
        System.out.println("Nomor Polisi: " + nomorPolisi);
        System.out.println("Merek: " + merek);
        System.out.println("Tahun Produksi: " + tahunProduksi);
        System.out.println("Status Servis: " + statusSevis);
    }

    public void ubahStatusServis(String statusServis){
        if (statusServis.equalsIgnoreCase("menunggu")) {
            this.statusSevis = "Menunggu";
        }
        else if (statusServis.equalsIgnoreCase("diproses")) {
            this.statusSevis = "Diproses";
        }
        else if (statusServis.equalsIgnoreCase("selesai")) {
            this.statusSevis = "Selesai";
        }
        else{
            System.out.println("Status Servis Tidak Valid, Mohon Isi Dengan Status Servis Yang Valid");
        }
    }
    
}
