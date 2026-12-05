import java.util.ArrayList;
import java.util.List;

public class Sinhvienservice1 {
    private List<Sinhvien1> dssv = new ArrayList<>();
    public void Validate(Sinhvien1 sv){
        if(sv == null){
            throw new IllegalArgumentException("khong duoc de trong sv");

        }if(sv.getMasv()==null|| sv.getMasv().trim().isEmpty()){
            throw new IllegalArgumentException("ma khong fuoc trong");
        }if(sv.getTen()==null||sv.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("khong duoc de trong ten");
        }if(sv.getDiemtb()<0||sv.getDiemtb()>10){
            throw new IllegalArgumentException("diem tu 0 toi 10");
        }if(sv.getChuyennganh()==null||sv.getChuyennganh().trim().isEmpty()){
            throw new IllegalArgumentException("khong duoc trong chuyen nganh");
        }
    }
    public boolean themsv(Sinhvien1 sv){
       dssv.add(sv);
       return true;

    }
    public  boolean suasv(Sinhvien1 svmoi){
        Validate(svmoi);
        for(Sinhvien1 ex : dssv){
            if(ex.getMasv().equals(svmoi.getMasv())){
                ex.setTen(svmoi.getTen());
                ex.setTuoi(svmoi.getTuoi());
                ex.setDiemtb(svmoi.getDiemtb());
                ex.setChuyennganh(svmoi.getChuyennganh());
                ex.setTuoi(svmoi.getTuoi());
                return true;

            }

        }
        throw new IllegalArgumentException("khong tim thay ma");

    }
}
