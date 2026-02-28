package bida.shop.entity;

public class DoUong {
    public String getMaDoUong() {
		return maDoUong;
	}
	public void setMaDoUong(String maDoUong) {
		this.maDoUong = maDoUong;
	}
	public String getTenDoUong() {
		return tenDoUong;
	}
	public void setTenDoUong(String tenDoUong) {
		this.tenDoUong = tenDoUong;
	}
	public double getGiaBan() {
		return giaBan;
	}
	public void setGiaBan(double giaBan) {
		this.giaBan = giaBan;
	}
	public Integer getSoLuong() {
		return soLuong;
	}
	public void setSoLuong(Integer soLuong) {
		this.soLuong = soLuong;
	}
	private String maDoUong;
    private String tenDoUong;
    private double giaBan;
    private Integer soLuong;
}