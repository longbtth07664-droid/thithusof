import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService service = new SanPhamService();
    @BeforeEach
    public void setup(){
        service= new SanPhamService();
    }
    @Test
    public  void HL_bien1(){
        SanPham sp = new SanPham("sp1","laptop",2026,1,1,"dien tu");
        assertTrue(service.Themsp(sp));
    }
    @Test
    public void HL_bien200(){
        SanPham sp = new SanPham("sp1","laptop",2026,1,200,"dien tu");
        assertTrue(service.Themsp(sp));
    }
    @Test
    public void KHL_bien0(){
        SanPham sp = new SanPham("sp1","laptop",2026,1,0,"dien tu");
        assertThrows(IllegalArgumentException.class,()->service.Themsp(sp));

    }
    @Test
    public void KHL_bien201(){
        SanPham sp = new SanPham("sp1","laptop",2026,1,201,"dien tu");
        assertThrows(IllegalArgumentException.class,() -> service.Themsp(sp));
    }
    @Test
    public  void HL_bien2(){
        SanPham sp = new SanPham("sp1","laptop",2026,1,2,"dien tu");
        assertTrue(service.Themsp(sp));
    }
    @Test
    public void Validate_matontai(){
        service.Themsp( new SanPham("sp1","laptop",2026,1,1,"dien tu"));
        SanPham sp = new SanPham("sp1","laptop",2026,1,1,"dien tu");
        assertThrows(IllegalArgumentException.class,() -> service.Themsp(sp));
    }



}