package base;

public class Motor extends Lokomotif {
    public Motor(String namaPemilik, String namaKendaraan, String nomorPolisi, String merek, String tahunProduksi, String statusServis){
        super(namaPemilik, namaKendaraan, nomorPolisi, merek, tahunProduksi, statusServis);
    }

    @Override
    public void tampilkanData(){
        System.out.println("==============================");
        super.tampilkanData();
        System.out.println("==============================");
    }
}
