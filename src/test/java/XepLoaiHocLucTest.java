import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class XepLoaiHocLucTest {
    private XepLoaiHocLuc hocLuc;
    @BeforeEach
    void setUp(){
        hocLuc = new XepLoaiHocLuc();
    }
    //test
    //Bien diem 0 => Yeu
    @Test
    public void bien0(){
        assertEquals("Yeu", hocLuc.xepLoai(0.0));
    }
    //Bien diem = 4 => Yeu
    @Test
    public void bien4(){
        assertEquals("Trung binh", hocLuc.xepLoai(4.0));
    }
    //diem = 6
    @Test
    public void bien6(){
        assertEquals("Gioi", hocLuc.xepLoai(6.0));
    }
    //diem = 8
    @Test
    public void bien8(){
        assertEquals("Xuat sac", hocLuc.xepLoai(8.0));
    }
    //ngoai le diem = 11
    @Test
    public void bien11(){
        assertThrows(IllegalArgumentException.class, ()-> hocLuc.xepLoai(11));
    }
}