public class SanPham {
    String ma;
    String ten;
    int nambaohanh;
    float gia;
    int soluong;
    String danhmuc;

    public SanPham(String ma, String ten, int nambaohanh, float gia, int soluong, String danhmuc) {
        this.ma = ma;
        this.ten = ten;
        this.nambaohanh = nambaohanh;
        this.gia = gia;
        this.soluong = soluong;
        this.danhmuc = danhmuc;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getNambaohanh() {
        return nambaohanh;
    }

    public void setNambaohanh(int nambaohanh) {
        this.nambaohanh = nambaohanh;
    }

    public float getGia() {
        return gia;
    }

    public void setGia(float gia) {
        this.gia = gia;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setSoluong(int soluong) {
        this.soluong = soluong;
    }

    public String getDanhmuc() {
        return danhmuc;
    }

    public void setDanhmuc(String danhmuc) {
        this.danhmuc = danhmuc;
    }
}
