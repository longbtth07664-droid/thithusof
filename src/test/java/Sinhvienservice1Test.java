import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Sinhvienservice1Test {
    Sinhvienservice1 service = new Sinhvienservice1();
    @BeforeEach
    public void setup(){
        service = new Sinhvienservice1();
        service.themsv(new Sinhvien1("SV1","buithanhlong",17,9,1,"IT"));
    }
    @Test
    public void HL_tuongduong(){
        Sinhvien1 svmoi = new Sinhvien1("SV1","buithanhlong",20,9,1,"IT");
        assertTrue(service.suasv(svmoi));
    }
    @Test
    public  void HL_diem0(){
        Sinhvien1 svmoi = new Sinhvien1("SV1","buithanhlong",20,0,1,"IT");
        assertTrue(service.suasv(svmoi));
    }
    @Test
    public void HL_diem10(){
        Sinhvien1 svmoi = new Sinhvien1("SV1","buithanhlong",20,10,1,"IT");
        assertTrue(service.suasv(svmoi));
    }
    @Test
    public void KHL_diemam(){

        Sinhvien1 svmoi = new Sinhvien1("SV1","buithanhlong",20,-1,1,"IT");
        assertThrows(IllegalArgumentException.class,()->service.suasv(svmoi));

    }
    @Test
    public void KHl_diem11() {
        Sinhvien1 svmoi = new Sinhvien1("SV1", "buithanhlong", 20, 11, 1, "IT");
    assertThrows(IllegalArgumentException.class,()->service.suasv(svmoi));
    }
    @Test
    public void Validatema(){
        Sinhvien1 svmoi = new Sinhvien1("","buithanhlong",20,9,1,"IT");
        assertThrows(IllegalArgumentException.class,()->service.suasv(svmoi));

    }
    @Test
    public void Validateten(){
        Sinhvien1 svmoi = new Sinhvien1("SV1","",20,9,1,"IT");
        assertThrows(IllegalArgumentException.class,()->service.suasv(svmoi));

    }
    @Test
    public void Validatechuyennganh(){
        Sinhvien1 svmoi = new Sinhvien1("SV1","buithanhlong",20,9,1,"");
        assertThrows(IllegalArgumentException.class,()->service.suasv(svmoi));


    }


}