import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class  BaiHatServiceTest {
    private BaiHatService service;
    @BeforeEach
    void setUp(){
        service = new BaiHatService();
    }
    //thoi luong 2.5, 2.6, 7, 6.9
    //KHL: 2.4, 7.1
    @Test
    public void HL_bien2_50(){
        BaiHat bh = new BaiHat("BH001", "Hoa", "TrangNT", 2.50f, "pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_bien2_60(){
        BaiHat bh = new BaiHat("BH002", "Hoa", "TrangNT", 2.60f, "pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_bien6_90(){
        BaiHat bh = new BaiHat("BH003", "Hoa", "TrangNT", 6.90f, "pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void HL_bien7_00(){
        BaiHat bh = new BaiHat("BH004", "Hoa", "TrangNT", 7.00f, "pop");
        assertTrue(service.themBaiHat(bh));
    }
    @Test
    public void KHL_bien2_40(){
        BaiHat bh = new BaiHat("BH005", "Hoa", "TrangNT", 2.40f, "pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    //valudate trong
    @Test
    public void KHL_maTrong(){
        BaiHat bh = new BaiHat("", "Hoa", "TrangNT", 2.50f, "pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    @Test
    public void KHL_tenTrong(){
        BaiHat bh = new BaiHat("BH006", "", "TrangNT", 2.50f, "pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    @Test
    public void KHL_tenCSTrong(){
        BaiHat bh = new BaiHat("BH007", "Hoa", "", 2.50f, "pop");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
    @Test
    public void KHL_theLoai(){
        BaiHat bh = new BaiHat("BH008", "Hoa", "TrangNT", 2.50f, "");
        assertThrows(IllegalArgumentException.class, ()->service.themBaiHat(bh));
    }
}