/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Ramdhani
 */
public class crud {
    
    private String username ="root";
    private String password ="";
    private String urlDatabase ="jdbc:mysql://localhost:3306/masyarakat_2410010637";
    public Connection koneksidb;
    // isi kolom (selain kolom kunci) dari data yang duplikasi
    public String[] VAR_DATA=null;
    public boolean DUPLIKASIDATA=false;
    
    public crud(){
        try {
            Driver driverku = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi");
        } catch (SQLException e) {
            String msg = (e.getMessage() != null) ? e.getMessage() : e.toString();
            JOptionPane.showMessageDialog(null, msg);
        }
    }
    
    public crud(String username, String password){
        try {
            Driver driverku = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    // field opsional yang dikosongkan disimpan sebagai NULL
    private String nullKosong(String s){
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }

    public void simpanLapor(String kode, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9){
        
        try {
            String sqlSimpan ="insert into lapor (id_lapor,nama_pelapor,alamat,id_kategori,waktu,lokasi,isi,foto,longitude,latitude)"
                    + "value(?,?,?,?,?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM lapor WHERE id_lapor=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_DATA=new String[]{
                    data.getString("nama_pelapor"),
                    data.getString("alamat"),
                    data.getString("id_kategori"),
                    data.getString("waktu"),
                    data.getString("lokasi"),
                    data.getString("isi"),
                    data.getString("foto"),
                    data.getString("longitude"),
                    data.getString("latitude")
                };
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kode);
                perintah.setString(2, p1);
                perintah.setString(3, nullKosong(p2));
                perintah.setString(4, nullKosong(p3));
                perintah.setString(5, p4);
                perintah.setString(6, nullKosong(p5));
                perintah.setString(7, p6);
                perintah.setString(8, nullKosong(p7));
                perintah.setString(9, nullKosong(p8));
                perintah.setString(10, nullKosong(p9));
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusLapor(String kode){
        
        try {
            String sqlHapus ="delete from lapor where id_lapor = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahLapor(String kode, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9){
        try {
            String sqlUbah ="UPDATE lapor SET nama_pelapor=?, alamat=?, id_kategori=?, waktu=?, lokasi=?, isi=?, foto=?, longitude=?, latitude=? WHERE id_lapor=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(10, kode);
            perintah.setString(1, p1);
            perintah.setString(2, nullKosong(p2));
            perintah.setString(3, nullKosong(p3));
            perintah.setString(4, p4);
            perintah.setString(5, nullKosong(p5));
            perintah.setString(6, p6);
            perintah.setString(7, nullKosong(p7));
            perintah.setString(8, nullKosong(p8));
            perintah.setString(9, nullKosong(p9));
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    

    public void simpanKategori(String kode, String p1, String p2){
        
        try {
            String sqlSimpan ="insert into kategori (id_kategori,id_instansi,kategori)"
                    + "value(?,?,?)";
            
            String duplikasi="SELECT*FROM kategori WHERE id_kategori=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_DATA=new String[]{
                    data.getString("id_instansi"),
                    data.getString("kategori")
                };
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kode);
                perintah.setString(2, nullKosong(p1));
                perintah.setString(3, p2);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusKategori(String kode){
        
        try {
            String sqlHapus ="delete from kategori where id_kategori = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahKategori(String kode, String p1, String p2){
        try {
            String sqlUbah ="UPDATE kategori SET id_instansi=?, kategori=? WHERE id_kategori=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(3, kode);
            perintah.setString(1, nullKosong(p1));
            perintah.setString(2, p2);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    

    public void simpanInstansi(String kode, String p1, String p2, String p3, String p4, String p5, String p6, String p7){
        
        try {
            String sqlSimpan ="insert into instansi (id_instansi,nama_instansi,alamat,profil,telp,username,password,id_kategori)"
                    + "value(?,?,?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM instansi WHERE id_instansi=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_DATA=new String[]{
                    data.getString("nama_instansi"),
                    data.getString("alamat"),
                    data.getString("profil"),
                    data.getString("telp"),
                    data.getString("username"),
                    data.getString("password"),
                    data.getString("id_kategori")
                };
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kode);
                perintah.setString(2, p1);
                perintah.setString(3, nullKosong(p2));
                perintah.setString(4, nullKosong(p3));
                perintah.setString(5, nullKosong(p4));
                perintah.setString(6, nullKosong(p5));
                perintah.setString(7, nullKosong(p6));
                perintah.setString(8, nullKosong(p7));
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusInstansi(String kode){
        
        try {
            String sqlHapus ="delete from instansi where id_instansi = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahInstansi(String kode, String p1, String p2, String p3, String p4, String p5, String p6, String p7){
        try {
            String sqlUbah ="UPDATE instansi SET nama_instansi=?, alamat=?, profil=?, telp=?, username=?, password=?, id_kategori=? WHERE id_instansi=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(8, kode);
            perintah.setString(1, p1);
            perintah.setString(2, nullKosong(p2));
            perintah.setString(3, nullKosong(p3));
            perintah.setString(4, nullKosong(p4));
            perintah.setString(5, nullKosong(p5));
            perintah.setString(6, nullKosong(p6));
            perintah.setString(7, nullKosong(p7));
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    

    public void simpanTindakLanjut(String kode, String p1, String p2, String p3, String p4, String p5){
        
        try {
            String sqlSimpan ="insert into tindak_lanjut (id_tindak_lanjut,id_laporan,id_instansi,penyelesaian,status,foto)"
                    + "value(?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM tindak_lanjut WHERE id_tindak_lanjut=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_DATA=new String[]{
                    data.getString("id_laporan"),
                    data.getString("id_instansi"),
                    data.getString("penyelesaian"),
                    data.getString("status"),
                    data.getString("foto")
                };
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kode);
                perintah.setString(2, nullKosong(p1));
                perintah.setString(3, nullKosong(p2));
                perintah.setString(4, nullKosong(p3));
                perintah.setString(5, nullKosong(p4));
                perintah.setString(6, nullKosong(p5));
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusTindakLanjut(String kode){
        
        try {
            String sqlHapus ="delete from tindak_lanjut where id_tindak_lanjut = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahTindakLanjut(String kode, String p1, String p2, String p3, String p4, String p5){
        try {
            String sqlUbah ="UPDATE tindak_lanjut SET id_laporan=?, id_instansi=?, penyelesaian=?, status=?, foto=? WHERE id_tindak_lanjut=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(6, kode);
            perintah.setString(1, nullKosong(p1));
            perintah.setString(2, nullKosong(p2));
            perintah.setString(3, nullKosong(p3));
            perintah.setString(4, nullKosong(p4));
            perintah.setString(5, nullKosong(p5));
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    

    public void simpanAdmin(String kode, String p1, String p2, String p3){
        
        try {
            String sqlSimpan ="insert into admin (username,password,nama,lembaga)"
                    + "value(?,?,?,?)";
            
            String duplikasi="SELECT*FROM admin WHERE username=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_DATA=new String[]{
                    data.getString("password"),
                    data.getString("nama"),
                    data.getString("lembaga")
                };
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kode);
                perintah.setString(2, p1);
                perintah.setString(3, p2);
                perintah.setString(4, p3);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusAdmin(String kode){
        
        try {
            String sqlHapus ="delete from admin where username = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahAdmin(String kode, String p1, String p2, String p3){
        try {
            String sqlUbah ="UPDATE admin SET password=?, nama=?, lembaga=? WHERE username=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(4, kode);
            perintah.setString(1, p1);
            perintah.setString(2, p2);
            perintah.setString(3, p3);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    

    public void simpanPimpinan(String kode, String p1){
        
        try {
            String sqlSimpan ="insert into pimpinan (username,password)"
                    + "value(?,?)";
            
            String duplikasi="SELECT*FROM pimpinan WHERE username=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kode);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_DATA=new String[]{
                    data.getString("password")
                };
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kode);
                perintah.setString(2, p1);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusPimpinan(String kode){
        
        try {
            String sqlHapus ="delete from pimpinan where username = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kode);
        
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahPimpinan(String kode, String p1){
        try {
            String sqlUbah ="UPDATE pimpinan SET password=? WHERE username=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(2, kode);
            perintah.setString(1, p1);
            perintah.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
}
