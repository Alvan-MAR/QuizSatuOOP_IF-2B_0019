import base.Lokomotif;
import base.Mobil;
import base.Motor;

public class Main {

    public static void main(String[] args) {
        Mobil hondaBRV = new Mobil("Arif", "Honda BRV","Nomor Polisi", "Honda", "2018", "Menunggu", 4, 20.8);
        hondaBRV.tampilkanData();
        hondaBRV.ubahStatusServis("Diproses");
        hondaBRV.tampilkanData();
        hondaBRV.ubahStatusServis("Selesai");
        hondaBRV.tampilkanData();
        hondaBRV.ambilKendaraan("Arif");
        hondaBRV.ambilKendaraan("Alif");
    }
}
