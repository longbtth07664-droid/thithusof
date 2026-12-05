import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<Sinhvien> dsSinhVien = new ArrayList<>();
    //phương thức thêm sinh viên

    public boolean themSV(Sinhvien sv) {
        if (sv.getDiem() < 0 || sv.getDiem() > 10)
            throw new IllegalArgumentException("Diem nay trong khoang 0 den 10");
        if (sv.getTuoi() < 16 || sv.getTuoi() > 30)
            throw new IllegalArgumentException("tuoi nam trong khoang 18 den 30");
        if (sv.getTen() == null || sv.getTen().trim().isEmpty())
            throw new IllegalArgumentException("ten khong duoc de trong");
        for (Sinhvien existing : dsSinhVien) {
            if (existing.getId().equals(sv.getId()))
                throw new IllegalArgumentException("id da ton tai");
        }
        dsSinhVien.add(sv);
        return true;
    }

    // phuong thuc sua sinhvien, đề bài bảo sửa gì thì sửa cái đó
    public boolean suaSV(String id, String tenmoi, double diemmoi) {
        for (Sinhvien sv : dsSinhVien) {
            if (sv.getId().equals(id)) {
                if (diemmoi < 0 || diemmoi > 10)
                    throw new IllegalArgumentException("diem khong hop le");
                if (tenmoi == null || tenmoi.trim().isEmpty())
                    throw new IllegalArgumentException("Ten khong duoc de trong");
                sv.setDiem(diemmoi);
                sv.setTen(tenmoi);
                return true;
            }
        }

        throw  new IllegalArgumentException("khong tim thay id");
    }
}


