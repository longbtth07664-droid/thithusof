import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhtongTest {
   Tinhtong tt = new Tinhtong();
    @BeforeEach
    public void setup(){
        tt  =new Tinhtong();
    }
    @Test
    public void HL_biena1(){
        int thucte= tt.tinhtongtu1den100(1,3);
        int mongmuon = 6;
        assertEquals(mongmuon,thucte);
    }
    @Test
    public void HL_tuongduong() {
        int thuctw = tt.tinhtongtu1den100(1, 1);
        int mongmuon = 1;
        assertEquals(mongmuon,thuctw);
    }
    @Test
    public void HL_biena2(){
        int thucte= tt.tinhtongtu1den100(2,3);
        int mongmuon = 5;
        assertEquals(thucte,mongmuon);
    }
    @Test
    public void KHL_biena0(){
        assertThrows(IllegalArgumentException.class,()->tt.tinhtongtu1den100(0,3));
    }
    @Test
    public void KHL_biena1001(){
        assertThrows(IllegalArgumentException.class,()->tt.tinhtongtu1den100(1001,1));
    }
    @Test
    public void KHL_bienb1001(){
        assertThrows(IllegalArgumentException.class,()->tt.tinhtongtu1den100(1,1001));
    }
}