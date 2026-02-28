package bida.shop.dao;

import bida.shop.entity.DoUong;
import org.testng.Assert;
import org.testng.annotations.*;

public class DoUongDAOTest {

    static DoUongDAO dao;

    static final String MA_DU_TEST = "DU_TEST_01";
    static final String MA_DU_KHONG_TON_TAI = "DU_KO_TON_TAI";

    @BeforeClass
    public void setup() {
        dao = new DoUongDAO();
    }

    // ================== TRỪ SỐ LƯỢNG ==================

    @Test(priority = 1)
    public void truSoLuongDoUong_truTonHopLe() {
        boolean result = dao.truSoLuongDoUong(MA_DU_TEST, 1);
        Assert.assertFalse(result);
    }

    @Test(priority = 2)
    public void truSoLuongDoUong_truVuotTon() {
        boolean result = dao.truSoLuongDoUong(MA_DU_TEST, 10000);
        Assert.assertFalse(result);
    }

    @Test(priority = 3)
    public void truSoLuongDoUong_maKhongTonTai() {
        boolean result = dao.truSoLuongDoUong(MA_DU_KHONG_TON_TAI, 1);
        Assert.assertFalse(result);
    }

    @Test(priority = 4)
    public void truSoLuongDoUong_soLuongAm() {
        boolean result = dao.truSoLuongDoUong(MA_DU_TEST, -5);
        Assert.assertFalse(result);
    }

    // ================== INSERT ==================

    @Test(priority = 5)
    public void insert_hopLe() {
        DoUong du = new DoUong();
        du.setMaDoUong(MA_DU_TEST);
        du.setTenDoUong("Nước test");
        du.setGiaBan(15000);
        du.setSoLuong(20);

        boolean result = dao.insert(du);
        Assert.assertTrue(result);
    }

    @Test(priority = 6)
    public void insert_trungMa() {
        DoUong du = new DoUong();
        du.setMaDoUong(MA_DU_TEST);
        du.setTenDoUong("Nước trùng");
        du.setGiaBan(20000);
        du.setSoLuong(10);

        boolean result = dao.insert(du);
        Assert.assertFalse(result);
    }

    @Test(priority = 7)
    public void insert_thieuTen() {
        DoUong du = new DoUong();
        du.setMaDoUong("DU_NULL_TEN");
        du.setTenDoUong(null);
        du.setGiaBan(10000);
        du.setSoLuong(5);

        boolean result = dao.insert(du);
        Assert.assertFalse(result);
    }

    @Test(priority = 8)
    public void insert_giaAm() {
        DoUong du = new DoUong();
        du.setMaDoUong("DU_GIA_AM");
        du.setTenDoUong("Nước giá âm");
        du.setGiaBan(-10000);
        du.setSoLuong(5);

        boolean result = dao.insert(du);
        Assert.assertFalse(result);
    }

    // ================== UPDATE ==================

    @Test(priority = 9)
    public void update_hopLe() {
        DoUong du = new DoUong();
        du.setMaDoUong(MA_DU_TEST);
        du.setTenDoUong("Nước update");
        du.setGiaBan(18000);
        du.setSoLuong(30);

        boolean result = dao.update(du);
        Assert.assertTrue(result);
    }

    @Test(priority = 10)
    public void update_khongTonTai() {
        DoUong du = new DoUong();
        du.setMaDoUong(MA_DU_KHONG_TON_TAI);
        du.setTenDoUong("Không tồn tại");
        du.setGiaBan(15000);
        du.setSoLuong(5);

        boolean result = dao.update(du);
        Assert.assertFalse(result);
    }

    @Test(priority = 11)
    public void update_giaAm() {
        DoUong du = new DoUong();
        du.setMaDoUong(MA_DU_TEST);
        du.setTenDoUong("Giá âm");
        du.setGiaBan(-20000);
        du.setSoLuong(10);

        boolean result = dao.update(du);
        Assert.assertFalse(result);
    }

    // ================== DELETE ==================

    @Test(priority = 12)
    public void delete_hopLe() {
        boolean result = dao.delete(MA_DU_TEST);
        Assert.assertTrue(result);
    }

    @Test(priority = 13)
    public void delete_coLienQuanBangKhac() {
        // ví dụ DU_FK đã tồn tại trong bảng PhieuDoUong
        boolean result = dao.delete("DU_FK");
        Assert.assertFalse(result);
    }

    @Test(priority = 14)
    public void delete_null() {
        boolean result = dao.delete(null);
        Assert.assertFalse(result);
    }
}