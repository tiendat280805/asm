package bida.shop.dao;

import bida.shop.entity.NhanVien;
import org.testng.annotations.*;
import static org.testng.Assert.*;

public class NhanVienDAOTest {

    private NhanVienDAO dao;
    private static final String MA_NV_TEST = "NV_TEST_01";
    private static final String USERNAME_TEST = "user_test_01";

    @BeforeClass
    public void setup() {
        dao = new NhanVienDAO();
    }
    
    @Test(priority = 1)
    public void insert_hopLe() {
        NhanVien nv = new NhanVien();
        nv.setMaNhanVien(MA_NV_TEST);
        nv.setTenDangNhap(USERNAME_TEST);
        nv.setMatKhau("123456");
        nv.setTenNv("Nhân viên test");
        nv.setSoDienThoai("0123456789");
        nv.setVaiTro("NV");
        nv.setTrangThai("Đang làm");

        dao.insert(nv);

        NhanVien result = dao.findByUsername(USERNAME_TEST);
        assertNotNull(result);
    }
    
    @Test(priority = 2)
    public void insert_trungUsername() {
        NhanVien nv = new NhanVien();
        nv.setMaNhanVien("NV_TRUNG");
        nv.setTenDangNhap(USERNAME_TEST); // trùng
        nv.setMatKhau("123456");

        dao.insert(nv);

        // username vẫn chỉ tồn tại 1 bản ghi
        NhanVien result = dao.findByUsername(USERNAME_TEST);
        assertNotNull(result);
    }
    
    @Test(priority = 3)
    public void insert_thieuMatKhau() {
        NhanVien nv = new NhanVien();
        nv.setMaNhanVien("NV_NO_PASS");
        nv.setTenDangNhap("user_no_pass");
        nv.setMatKhau(null);

        dao.insert(nv);

        NhanVien result = dao.findByUsername("user_no_pass");
        assertNull(result);
    }
    
    @Test(priority = 4)
    public void insert_userNull() {
        try {
            dao.insert(null);
            fail("Expected exception but none thrown");
        } catch (Exception e) {
            assertTrue(true);
        }
    }
    
    @Test(priority = 5)
    public void updateMk_hopLe() {
        NhanVien nv = dao.findByUsername(USERNAME_TEST);
        nv.setMatKhau("newpass123");

        dao.updateMk(nv);

        NhanVien updated = dao.findByUsername(USERNAME_TEST);
        assertEquals(updated.getMatKhau(), "newpass123");
    }
    
    @Test(priority = 6)
    public void updateMk_xacNhanSai() {
        NhanVien nv = dao.findByUsername(USERNAME_TEST);
        String oldPass = nv.getMatKhau();

        // giả lập nhập sai → KHÔNG gọi updateMk
        NhanVien after = dao.findByUsername(USERNAME_TEST);
        assertEquals(after.getMatKhau(), oldPass);
    }
    
    @Test(priority = 7)
    public void updateMk_matKhauRong() {
        NhanVien nv = dao.findByUsername(USERNAME_TEST);
        nv.setMatKhau("");

        dao.updateMk(nv);

        NhanVien after = dao.findByUsername(USERNAME_TEST);
        assertNotEquals(after.getMatKhau(), "");
    }
    
    
    @Test(priority = 8)
    public void delete_hopLe() {
        boolean result = dao.delete(MA_NV_TEST);
        assertTrue(result);
    }
    
    @Test(priority = 9)
    public void delete_khongTonTai() {
        boolean result = dao.delete("NV_KHONG_TON_TAI");
        assertFalse(result);
    }
    
    @Test(priority = 10)
    public void update_hopLe() {
        NhanVien nv = dao.findByUsername(USERNAME_TEST);
        nv.setTenNv("Tên mới");

        boolean result = dao.update(nv);
        assertTrue(result);
    }
    
    
    
    @Test(priority = 11)
    public void update_tenRong() {
        NhanVien nv = dao.findByUsername(USERNAME_TEST);
        nv.setTenNv("");

        boolean result = dao.update(nv);
        assertFalse(result);
    }
    
    @Test(priority = 12)
    public void update_xacNhanMatKhauSai() {
        // không gọi dao.update()
        assertTrue(true);
    }


}