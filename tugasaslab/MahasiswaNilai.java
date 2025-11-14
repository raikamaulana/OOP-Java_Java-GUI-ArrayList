package tugasaslab;

public class MahasiswaNilai {
    private String NIM, Nama, Alamat, MataKuliah;
    private double n1, n2, n3, n4, n5;
    private double nilaiAkhir;

    public MahasiswaNilai(String NIM, String Nama, String Alamat, String MataKuliah,
            double n1, double n2, double n3, double n4, double n5, double nilaiAkhir) {

        this.NIM = NIM;
        this.Nama = Nama;
        this.Alamat = Alamat;
        this.MataKuliah = MataKuliah;

        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
        this.n4 = n4;
        this.n5 = n5;
        this.nilaiAkhir = nilaiAkhir;
    }

    public String getNIM() { return NIM; }
    public String getNama() { return Nama; }
    public String getAlamat() { return Alamat; }
    public String getMataKuliah() { return MataKuliah; }

    public double getN1() { return n1; }
    public double getN2() { return n2; }
    public double getN3() { return n3; }
    public double getN4() { return n4; }
    public double getN5() { return n5; }
    public double getNilaiAkhir() { return nilaiAkhir; }
}
