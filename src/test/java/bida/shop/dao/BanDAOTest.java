package bida.shop.dao;

import bida.shop.entity.Ban;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.List;

public class BanDAOTest {

    static BanDAO dao;
    static final String MA_BAN_TEST = "B_TEST_01";

    @BeforeClass
    public void setup() {
        dao = new BanDAO();
    }

    // ================= SELECT ALL =================

    @Test(priority = 1)
    public void selectAll_coDuLieu() {
        List<Ban> list = dao.selectAll();
        Assert.assertNotNull(list);
    }

    @Test(priority = 2)
    public void selectAll_khongCoDuLieu() {
        List<Ban> list = dao.selectAll();
        Assert.assertNotNull(list);
    }

    // ================= INSERT =================

    @Test(priority = 3)
    public void insert_banHopLe() {
        Ban ban = new Ban();
        ban.setMaBan(MA_BAN_TEST);
        ban.setTenBan("Bàn test");
        ban.setGiaGioChoi(50000);
        ban.setTrangThai("Hoạt động");

        boolean result = dao.insert(ban);
        Assert.assertTrue(result);
    }

    // Test trùng khóa chính → mong đợi Exception
    @Test(priority = 4, expectedExceptions = Exception.class)
    public void insert_trungMa() {
        Ban ban = new Ban();
        ban.setMaBan(MA_BAN_TEST);
        ban.setTenBan("Bàn trùng");
        ban.setGiaGioChoi(60000);
        ban.setTrangThai("Hoạt động");

        boolean result = dao.insert(ban);
        Assert.assertFalse(result);
    }

    @Test(priority = 5)
    public void insert_thieuDuLieu() {
        Ban ban = new Ban();
        ban.setMaBan("B_NULL");
        ban.setGiaGioChoi(40000);
        ban.setTrangThai("Hoạt động");

        boolean result = dao.insert(ban);
        Assert.assertFalse(result);
    }

    // ================= UPDATE =================

    @Test(priority = 6)
    public void update_hopLe() {
        Ban ban = new Ban();
        ban.setMaBan(MA_BAN_TEST);
        ban.setTenBan("Bàn test update");
        ban.setGiaGioChoi(70000);
        ban.setTrangThai("Đang sửa");

        boolean result = dao.update(ban);
        Assert.assertTrue(result);
    }

    @Test(priority = 7)
    public void update_khongTonTai() {
        Ban ban = new Ban();
        ban.setMaBan("B_KHONG_TON_TAI");
        ban.setTenBan("Không tồn tại");
        ban.setGiaGioChoi(50000);
        ban.setTrangThai("Hoạt động");

        boolean result = dao.update(ban);
        Assert.assertFalse(result);
    }

    @Test(priority = 8)
    public void update_duLieuSai() {
        Ban ban = new Ban();
        ban.setMaBan(MA_BAN_TEST);
        ban.setTenBan(null);
        ban.setGiaGioChoi(-100);
        ban.setTrangThai(null);

        boolean result = dao.update(ban);
        Assert.assertFalse(result);
    }

    // ================= DELETE =================

    @Test(priority = 9)
    public void delete_hopLe() {
        boolean result = dao.delete(MA_BAN_TEST);
        Assert.assertTrue(result);
    }

    @Test(priority = 10)
    public void delete_banCoLienQuan() {
        boolean result = dao.delete("B_FK");
        Assert.assertFalse(result);
    }

    @Test(priority = 11)
    public void delete_null() {
        boolean result = dao.delete(null);
        Assert.assertFalse(result);
    }
}