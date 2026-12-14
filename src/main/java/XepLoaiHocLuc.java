public class XepLoaiHocLuc {
    public String xepLoai(double diem){
        //khiem tra ngoai le
        if (diem < 0.0 || diem > 10.0){
            throw new IllegalArgumentException("Diem phai nam trong khoang 0 den 10");
        }
        if (diem >= 8.0){
            return "Xuat sac";
        }else if(diem >= 6.0){
            return "Gioi";
        }else if (diem >= 4.0){
            return "Trung binh";
        }else {
            return "Yeu";
        }
    }
}
