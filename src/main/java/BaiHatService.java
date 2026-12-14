import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
    private List<BaiHat> dsBaiHat = new ArrayList<>();
    //ham them
    public boolean themBaiHat(BaiHat bh){
        //cac truong k de trong
        if (bh == null){
            throw new IllegalArgumentException("Doi tuong bai hat k duoc de trong");
        }
        //validate trong
        if (bh.getMa() == null || bh.getMa().trim().isEmpty() ||
        bh.getTen() == null || bh.getTen().trim().isEmpty() ||
        bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty() ||
        bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()){
            throw new IllegalArgumentException("Ca truong k duoc de trong.");
        }
        //thoi luong 2.50 den 7.00
        if (bh.getThoiLuong() < 2.50f || bh.getThoiLuong() > 7.00f){
            throw new IllegalArgumentException("Thoi luong bai hat nam trong khoang 2.5 den 7 phut");
        }
        dsBaiHat.add(bh);
        return true;
    }
}
