import base.Lokomotif;
import base.Mobil;
import base.Motor;

public class Main {

    public static void main(String[] args) {
        Mobil mobil1 = new Mobil("Arif", "Honda BRV","Nomor Polisi", "Honda", "2018", "Menunggu", 4, 20.8);
        mobil1.tampilkanData();
        mobil1.ubahStatusServis("Diproses");
        mobil1.tampilkanData();
        mobil1.ubahStatusServis("Selesai");
        mobil1.tampilkanData();
        mobil1.ambilKendaraan("Arif");
        mobil1.ambilKendaraan("Alif");

        Motor motor1 = new Motor("Niu", "Beat Karbu", "Nomor Polisi", "Beat", "2014", "Diproses", "Mesin Racing", 2.5);
        motor1.tampilkanData();
        motor1.ubahStatusServis("Selesai");
        motor1.tampilkanData();
        motor1.ambilKendaraan("Alvan");
        motor1.ambilKendaraan("Niu");
    }
}
