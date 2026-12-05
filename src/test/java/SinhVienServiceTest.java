import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private SinhVienService sev;
    @BeforeEach
    public void setup(){
        sev = new SinhVienService();
    }
// unit test chuc nang them
    //kỹ thuật tương tương
    @Test
    public void HL_them_tuongduong(){
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long",9,"SD001",17);
        assertTrue(sev.themSV(sv));
    }
    // bien diem: 0 den 10 HL(0,1,9,10), khl(-1,11)
    @Test
    public void HL_them_diem0(){
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long",0,"SD001",17);
        assertTrue(sev.themSV(sv));
    }
    @Test
    public void HL_them_diem1(){
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long",1,"SD001",17);
        assertTrue(sev.themSV(sv));
    }
    @Test
    public void HL_them_diem10(){
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long",10,"SD001",17);
        assertTrue(sev.themSV(sv));
    }
    @Test
    public void HL_them_diem9(){
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long",9,"SD001",17);
        assertTrue(sev.themSV(sv));
    }



    //viet tiep cacs bien hl con lai
    //khl
    @Test
    public void KHL_them_diemam1(){
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long",-1,"SD001",17);
        assertThrows(IllegalArgumentException.class, ()->sev.themSV(sv));

    }
    @Test
    public void KHL_them_diem11() {
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long", 11, "SD001", 17);
        assertThrows(IllegalArgumentException.class,()->sev.themSV(sv));
    }

    //tuoi giong diem
    // validate ten rong
    @Test
    public void KHL_them_tenrong(){
        Sinhvien sv = new Sinhvien("SV001", "",-1,"SD001",17);
        assertThrows(IllegalArgumentException.class, ()->sev.themSV(sv));
    }
    //validate id tontai
    @Test
    public void KHL_them_idTontai(){
        Sinhvien sv1 = new Sinhvien("SV001", "Nguyen Thanh Long",1,"SD001",17);
        Sinhvien sv2 = new Sinhvien("SV001", "Nguyen Thanh Comg",1,"SD001",17);
        sev.themSV(sv1);
        assertThrows(IllegalArgumentException.class, ()->sev.themSV(sv2));
    }
    //Sua
    // ky thuat tuong duong
    @Test
    public void Hl_Suatuongduong(){
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long",1,"SD001",17);
        sev.themSV(sv);
        assertTrue(sev.suaSV("SV001", "Bui Thanh Long",1));
    }
    //ben diem
    @Test
    public void HL_suadiem1(){
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long",0,"SD001",17);
        sev.themSV(sv);
        assertTrue(sev.suaSV("SV001", "Nguyen Thanh Long",1));
    }

    @Test
    public void HL_sua_diemam1() {
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long", 1, "SD001", 17);
    sev.themSV(sv)  ;
    assertThrows(IllegalArgumentException.class,()->sev.suaSV("SV001", "Nguyen Thanh Long",-1));
    }
    //validate ten rong
    @Test
    public  void KHL_suatenrong(){
        Sinhvien sv = new Sinhvien("SV001", "Nguyen Thanh Long", 1, "SD001", 17);
        sev.themSV(sv)  ;
        assertThrows(IllegalArgumentException.class,()->sev.suaSV("SV001", "",-1));
    }
    //suavoiid khong ton tai
    @Test
    public void HL_sua_idkhongtontai(){
        assertThrows(IllegalArgumentException.class,()->sev.suaSV("SV009", "Bui Thanh Long",10));
    }

}