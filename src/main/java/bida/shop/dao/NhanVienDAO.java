/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bida.shop.dao;

import bida.shop.entity.NhanVien;
import Database.JDBCUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class NhanVienDAO {

	public List<NhanVien> selectAll() {
		List<NhanVien> list = new ArrayList<>();
		String sql = "select MaNhanVien,TenDangNhap, MatKhau, TenNV, SDT, VaiTro, TrangThaiLamViec FROM NhanVien";

		try (Connection conn = JDBCUtil.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {
				NhanVien nhanVien = new NhanVien();
				nhanVien.setMaNhanVien(rs.getString("MaNhanVien"));
				nhanVien.setTenDangNhap(rs.getString("TenDangNhap"));
				nhanVien.setMatKhau(rs.getString("MatKhau"));
				nhanVien.setTenNv(rs.getString("TenNV"));
				nhanVien.setSoDienThoai(rs.getString("SDT"));
				nhanVien.setVaiTro(rs.getString("VaiTro"));
				nhanVien.setTrangThai(rs.getString("TrangThaiLamViec"));
				list.add(nhanVien);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public static NhanVien getNhanVienByUsername(String username) {
		NhanVien nv = null;
		try {
			Connection conn = JDBCUtil.getConnection();
			String sql = "SELECT * FROM NhanVien WHERE TenDangNhap = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, username);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				nv = new NhanVien();
				nv.setMaNhanVien(rs.getString("MaNhanVien"));
				nv.setTenNv(rs.getString("TenNV"));
				nv.setVaiTro(rs.getString("VaiTro"));
				// Thêm các trường nếu cần
			}

			rs.close();
			ps.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return nv;
	}

	public void insert(NhanVien u) {
		String sql = "INSERT INTO NhanVien (TenDangNhap, MatKhau, TenNV,SDT, VaiTro, TrangThaiLamViec,MaNhanVien) VALUES (?, ?, ?, ?, ?,?,?)";
		try (Connection conn = JDBCUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(7, u.getMaNhanVien());
			ps.setString(1, u.getTenDangNhap());
			ps.setString(2, u.getMatKhau());
			ps.setString(3, u.getTenNv());
			ps.setString(4, u.getSoDienThoai());
			ps.setString(5, u.getVaiTro());
			ps.setString(6, u.getTrangThai());
			ps.setString(7, u.getMaNhanVien());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean update(NhanVien u) {
		String sql = """
				    UPDATE NhanVien
				    SET TenNV = ?,
				        MatKhau = ?,
				        SDT = ?,
				        VaiTro = ?,
				        TrangThaiLamViec = ?,
				        TenDangNhap = ?
				    WHERE MaNhanVien = ?
				""";

		try (Connection conn = JDBCUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, u.getTenNv());
			ps.setString(2, u.getMatKhau());
			ps.setString(3, u.getSoDienThoai());
			ps.setString(4, u.getVaiTro());
			ps.setString(5, u.getTrangThai());
			ps.setString(6, u.getTenDangNhap());
			ps.setString(7, u.getMaNhanVien());

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean delete(String maNv) {
		String sql = "DELETE FROM NhanVien WHERE MaNhanVien = ?";

		try (Connection conn = JDBCUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, maNv);
			int rows = ps.executeUpdate(); // số dòng bị xoá
			return rows > 0;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public NhanVien findByUsername(String username) {
		String sql = "SELECT MaNhanVien, TenDangNhap, MatKhau, TenNV, SDT, VaiTro, TrangThaiLamViec FROM NhanVien WHERE TenDangNhap = ?";
		try (Connection conn = JDBCUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, username);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					NhanVien nhanVien = new NhanVien();
					nhanVien.setMaNhanVien(rs.getString("MaNhanVien"));
					nhanVien.setTenDangNhap(rs.getString("TenDangNhap"));
					nhanVien.setMatKhau(rs.getString("MatKhau"));
					nhanVien.setTenNv(rs.getString("TenNV"));
					nhanVien.setSoDienThoai(rs.getString("SDT"));
					nhanVien.setVaiTro(rs.getString("VaiTro"));
					nhanVien.setTrangThai(rs.getString("TrangThaiLamViec"));
					return nhanVien;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public void updateMk(NhanVien nhanVien) {
		String sql = "UPDATE NhanVien SET MatKhau = ? WHERE MaNhanVien = ?";
		try (Connection conn = JDBCUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, nhanVien.getMatKhau());
			stmt.setString(2, nhanVien.getMaNhanVien());
			stmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
