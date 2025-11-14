package tugasaslab;

import java.util.ArrayList;

public class InputDataMahasiswaNilai {
    ArrayList<MahasiswaNilai> listNilai;

    public InputDataMahasiswaNilai() {
        listNilai = new ArrayList<>();
    }

    public void insertData(String NIM, String Nama, String Alamat, String MataKuliah,
            double n1, double n2, double n3, double n4, double n5, double nilaiAkhir) {

        MahasiswaNilai m = new MahasiswaNilai(NIM, Nama, Alamat, MataKuliah,
                n1, n2, n3, n4, n5, nilaiAkhir);

        listNilai.add(m);
    }

    public ArrayList<MahasiswaNilai> getALL() {
        return listNilai;
    }

    public void deleteData(int index) {
        listNilai.remove(index);
    }
}
