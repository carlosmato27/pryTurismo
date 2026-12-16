package control;

import util.MySQLConexion;
import modelo.Pasajero;
import modelo.Chofer;
import modelo.Viaje;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import modelo.Usuario;

public class Negocio {

    public List<Pasajero> lisPasajerosPorViaje(String vianro) {
        List<Pasajero> lis = new ArrayList<>();
        String sql = "SELECT BOLNRO, VIANRO, Nom_pas, Nro_asi, tipo, pago FROM pasajeros WHERE VIANRO = ?";
        try (Connection cn = MySQLConexion.getConexion();
             PreparedStatement st = cn.prepareStatement(sql)) {
            st.setString(1, vianro);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    Pasajero p = new Pasajero();
                    p.setBolnro(rs.getString(1));
                    p.setVianro(rs.getString(2));
                    p.setNom_pas(rs.getString(3));
                    p.setNro_asi(rs.getInt(4));
                    p.setTipo(rs.getString(5));
                    p.setPago(rs.getDouble(6));
                    lis.add(p);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lis;
    }

    public List<Chofer> lisChofer() {
        List<Chofer> lis = new ArrayList<>();
        String sql = "SELECT IDCOD, CHONOM, DATE_FORMAT(CHOFIN, '%Y-%m-%d') AS CHOFIN, CHOCAT, CHOSBA FROM CHOFER";
        try (Connection cn = MySQLConexion.getConexion();
             PreparedStatement st = cn.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                Chofer c = new Chofer();
                c.setIdcod(rs.getString(1));
                c.setChonom(rs.getString(2));
                c.setChofin(rs.getString(3));
                c.setChocat(rs.getString(4));
                c.setChosba(rs.getDouble(5));
                lis.add(c);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lis;
    }

    public List<Viaje> lisViajesPorChofer(String idcod) {
        List<Viaje> lis = new ArrayList<>();
        String sql = "SELECT VIANRO, BUSNRO, RUTCOD, IDCOD, VIAHRS, DATE_FORMAT(VIAFCH, '%Y-%m-%d') AS VIAFCH, COSVIA FROM VIAJE WHERE IDCOD = ?";
        try (Connection cn = MySQLConexion.getConexion();
             PreparedStatement st = cn.prepareStatement(sql)) {
            st.setString(1, idcod);
            try (ResultSet rs = st.executeQuery()) {
                while (rs.next()) {
                    Viaje v = new Viaje();
                    v.setVianro(rs.getString(1));
                    v.setBusnro(rs.getInt(2));
                    v.setRutcod(rs.getString(3));
                    v.setIdcod(rs.getString(4));
                    v.setViahrs(rs.getString(5));
                    v.setViafch(rs.getString(6));
                    v.setCosvia(rs.getDouble(7));
                    lis.add(v);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lis;    
    }
    public List<Viaje> lisViajesPorRuta(String rutcod) {
    List<Viaje> lis = new ArrayList<>();
    String sql = "SELECT VIANRO, BUSNRO, RUTCOD, IDCOD, VIAHRS, DATE_FORMAT(VIAFCH, '%Y-%m-%d') AS VIAFCH, COSVIA FROM VIAJE WHERE RUTCOD = ?";
    try (Connection cn = MySQLConexion.getConexion();
         PreparedStatement st = cn.prepareStatement(sql)) {
        st.setString(1, rutcod);
        try (ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                Viaje v = new Viaje();
                v.setVianro(rs.getString(1));
                v.setBusnro(rs.getInt(2));
                v.setRutcod(rs.getString(3));
                v.setIdcod(rs.getString(4));
                v.setViahrs(rs.getString(5));
                v.setViafch(rs.getString(6));
                v.setCosvia(rs.getDouble(7));
                lis.add(v);
            }
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return lis;
}

// Devuelve un viaje por su número (para obtener el COSVIA)
public Viaje getViaje(String vianro) {
    String sql = "SELECT VIANRO, BUSNRO, RUTCOD, IDCOD, VIAHRS, DATE_FORMAT(VIAFCH, '%Y-%m-%d') AS VIAFCH, COSVIA FROM VIAJE WHERE VIANRO = ?";
    try (Connection cn = MySQLConexion.getConexion();
         PreparedStatement st = cn.prepareStatement(sql)) {
        st.setString(1, vianro);
        try (ResultSet rs = st.executeQuery()) {
            if (rs.next()) {
                Viaje v = new Viaje();
                v.setVianro(rs.getString(1));
                v.setBusnro(rs.getInt(2));
                v.setRutcod(rs.getString(3));
                v.setIdcod(rs.getString(4));
                v.setViahrs(rs.getString(5));
                v.setViafch(rs.getString(6));
                v.setCosvia(rs.getDouble(7));
                return v;
            }
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return null;
}
// Devuelve un Usuario por su CODE (o null si no existe)
public modelo.Usuario getUsuarioPorCode(String code) {
    String sql = "SELECT CODE, USUARIO, NOMBRE, CORREO, TELEFONO, pais FROM USUARIO WHERE CODE = ?";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql)) {
        st.setString(1, code);
        try (java.sql.ResultSet rs = st.executeQuery()) {
            if (rs.next()) {
                modelo.Usuario u = new modelo.Usuario();
                u.setCode(rs.getString("CODE"));
                u.setUsuario(rs.getString("USUARIO"));
                u.setNombre(rs.getString("NOMBRE"));
                u.setCorreo(rs.getString("CORREO"));
                u.setTelefono(rs.getString("TELEFONO"));
                u.setPais(rs.getString("pais"));
                return u;
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return null;
}

// Inserta un nuevo usuario; devuelve true si se insertó correctamente
public boolean agregarUsuario(modelo.Usuario u) {
    String sql = "INSERT INTO USUARIO (CODE, USUARIO, NOMBRE, CORREO, TELEFONO, pais) VALUES (?, ?, ?, ?, ?, ?)";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql)) {
        st.setString(1, u.getCode());
        st.setString(2, u.getUsuario());
        st.setString(3, u.getNombre());
        st.setString(4, u.getCorreo());
        st.setString(5, u.getTelefono());
        st.setString(6, u.getPais());
        int filas = st.executeUpdate();
        return filas > 0;
    } catch (java.sql.SQLIntegrityConstraintViolationException dup) {
        // código duplicado (primary key)
        System.err.println("Código ya existe: " + dup.getMessage());
        return false;
    } catch (Exception ex) {
        ex.printStackTrace();
        return false;
    }
}
// Lista rutas (RUTCOD - RUTNOM)
public java.util.List<modelo.Ruta> lisRuta() {
    java.util.List<modelo.Ruta> lis = new java.util.ArrayList<>();
    String sql = "SELECT RUTCOD, RUTNOM, pago_cho FROM RUTA ORDER BY RUTNOM";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql);
         java.sql.ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            modelo.Ruta r = new modelo.Ruta();
            r.setRutcod(rs.getString(1));
            r.setRutnom(rs.getString(2));
            r.setPago_cho(rs.getDouble(3));
            lis.add(r);
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return lis;
}

// Lista fechas (distinct VIAFCH) disponibles para una ruta
public java.util.List<String> lisFechasPorRuta(String rutcod) {
    java.util.List<String> lis = new java.util.ArrayList<>();
    String sql = "SELECT DISTINCT DATE_FORMAT(VIAFCH, '%Y-%m-%d') AS f FROM VIAJE WHERE RUTCOD = ? ORDER BY f";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql)) {
        st.setString(1, rutcod);
        try (java.sql.ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                lis.add(rs.getString(1));
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return lis;
}

// Lista viajes para una ruta y fecha
public java.util.List<modelo.Viaje> lisViajesPorRutaYFecha(String rutcod, String fecha) {
    java.util.List<modelo.Viaje> lis = new java.util.ArrayList<>();
    String sql = "SELECT VIANRO, BUSNRO, RUTCOD, IDCOD, VIAHRS, DATE_FORMAT(VIAFCH, '%Y-%m-%d') AS VIAFCH, COSVIA FROM VIAJE WHERE RUTCOD = ? AND DATE_FORMAT(VIAFCH, '%Y-%m-%d') = ?";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql)) {
        st.setString(1, rutcod);
        st.setString(2, fecha);
        try (java.sql.ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                modelo.Viaje v = new modelo.Viaje();
                v.setVianro(rs.getString(1));
                v.setBusnro(rs.getInt(2));
                v.setRutcod(rs.getString(3));
                v.setIdcod(rs.getString(4));
                v.setViahrs(rs.getString(5));
                v.setViafch(rs.getString(6));
                v.setCosvia(rs.getDouble(7));
                lis.add(v);
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return lis;
}

// Generar próximo BOLNRO (simple: max+1 padded 6)
public String generarNextBolnro() {
    String sql = "SELECT MAX(CAST(BOLNRO AS UNSIGNED)) FROM pasajeros";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql);
         java.sql.ResultSet rs = st.executeQuery()) {
        if (rs.next()) {
            int max = rs.getInt(1);
            int siguiente = max + 1;
            return String.format("%06d", siguiente);
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    // fallback
    return "000001";
}

// Inserta pasajero y devuelve true si ok
public boolean insertarPasajero(modelo.Pasajero p) {
    String sql = "INSERT INTO pasajeros (BOLNRO, VIANRO, Nom_pas, Nro_asi, tipo, pago) VALUES (?, ?, ?, ?, ?, ?)";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql)) {
        st.setString(1, p.getBolnro());
        st.setString(2, p.getVianro());
        st.setString(3, p.getNom_pas());
        st.setInt(4, p.getNro_asi());
        st.setString(5, p.getTipo());
        st.setDouble(6, p.getPago());
        int filas = st.executeUpdate();
        return filas > 0;
    } catch (Exception ex) {
        ex.printStackTrace();
        return false;
    }
}
public boolean agregarChofer(modelo.Chofer c) throws SQLException {
    String sql = "INSERT INTO CHOFER (IDCOD, CHONOM, CHOFIN, CHOCAT, CHOSBA, CHO_DIRECCION, CHO_TELEFONO, CHO_EMAIL, CHO_ESTADOCIVIL, CHO_TIPOVEH, CHO_DISPONIBILIDAD) "
               + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql)) {

        st.setString(1, c.getIdcod());
        st.setString(2, c.getChonom());

       }
        return false;
}
public List<Map<String,String>> listaChoferes() {
    List<Map<String,String>> out = new ArrayList<>();
    String sql = "SELECT IDCOD, CHONOM FROM CHOFER ORDER BY CHONOM";
    try (Connection cn = util.MySQLConexion.getConexion();
         PreparedStatement st = cn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            Map<String,String> m = new HashMap<>();
            m.put("id", rs.getString("IDCOD"));
            m.put("nombre", rs.getString("CHONOM"));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}

/** Lista de rutas: cada map tiene keys "cod" (RUTCOD) y "nombre" (RUTNOM) */
public List<Map<String,String>> listaRutas() {
    List<Map<String,String>> out = new ArrayList<>();
    String sql = "SELECT RUTCOD, RUTNOM FROM RUTA ORDER BY RUTNOM";
    try (Connection cn = util.MySQLConexion.getConexion();
         PreparedStatement st = cn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            Map<String,String> m = new HashMap<>();
            m.put("cod", rs.getString("RUTCOD"));
            m.put("nombre", rs.getString("RUTNOM"));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}

/** Para formulario de CHOFER: Número de viajes por chofer (barra) */
public List<Map<String,Object>> viajesPorChofer() {
    List<Map<String,Object>> out = new ArrayList<>();
    String sql = "SELECT c.CHONOM, COUNT(v.VIANRO) AS cnt " +
                 "FROM CHOFER c LEFT JOIN VIAJE v ON c.IDCOD = v.IDCOD " +
                 "GROUP BY c.CHONOM ORDER BY cnt DESC";
    try (Connection cn = util.MySQLConexion.getConexion();
         PreparedStatement st = cn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            Map<String,Object> m = new HashMap<>();
            m.put("label", rs.getString(1));
            m.put("value", rs.getInt(2));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}

/** Para CHOFER: Distribución por disponibilidad (torta) */
public List<Map<String,Object>> choferPorDisponibilidad() {
    List<Map<String,Object>> out = new ArrayList<>();
    String sql = "SELECT IFNULL(CHO_DISPONIBILIDAD,'ND') AS d, COUNT(*) AS cnt FROM CHOFER GROUP BY d";
    try (Connection cn = util.MySQLConexion.getConexion();
         PreparedStatement st = cn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            Map<String,Object> m = new HashMap<>();
            m.put("label", rs.getString(1));
            m.put("value", rs.getInt(2));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}

/** Para CHOFER: Ingresos (suma COSVIA o suma pagos) por mes para un chofer y año (lineal) 
 *  Usamos VIAJE.COSVIA sumado por mes donde VIAJE.IDCOD = idcod y YEAR(VIAFCH)=anio.
 */
public List<Map<String,Object>> ingresosPorMesChofer(int anio, String idcod) {
    List<Map<String,Object>> out = new ArrayList<>();
    String sql = "SELECT MONTH(VIAFCH) AS mes, COALESCE(SUM(COSVIA),0) AS total " +
                 "FROM VIAJE WHERE IDCOD = ? AND YEAR(VIAFCH) = ? GROUP BY MONTH(VIAFCH) ORDER BY mes";
    try (Connection cn = util.MySQLConexion.getConexion();
         PreparedStatement st = cn.prepareStatement(sql)) {
        st.setString(1, idcod);
        st.setInt(2, anio);
        try (ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                Map<String,Object> m = new HashMap<>();
                m.put("label", rs.getInt("mes")); // mes como número, en la vista lo convertirás
                m.put("value", rs.getDouble("total"));
                out.add(m);
            }
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}
public java.util.List<java.util.Map<String,Object>> pasajerosPorRuta() {
    java.util.List<java.util.Map<String,Object>> out = new java.util.ArrayList<>();
    String sql = "SELECT r.RUTNOM AS label, COUNT(p.BOLNRO) AS value " +
                 "FROM RUTA r " +
                 "LEFT JOIN VIAJE v ON r.RUTCOD = v.RUTCOD " +
                 "LEFT JOIN pasajeros p ON v.VIANRO = p.VIANRO " +
                 "GROUP BY r.RUTNOM ORDER BY value DESC";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql);
         java.sql.ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            java.util.Map<String,Object> m = new java.util.HashMap<>();
            m.put("label", rs.getString("label"));
            m.put("value", rs.getInt("value"));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}

// Ingresos totales por ruta (label = RUTNOM, value = suma de pago)
public java.util.List<java.util.Map<String,Object>> ingresosPorRuta() {
    java.util.List<java.util.Map<String,Object>> out = new java.util.ArrayList<>();
    String sql = "SELECT r.RUTNOM AS label, COALESCE(SUM(p.pago),0) AS value " +
                 "FROM RUTA r " +
                 "LEFT JOIN VIAJE v ON r.RUTCOD = v.RUTCOD " +
                 "LEFT JOIN pasajeros p ON v.VIANRO = p.VIANRO " +
                 "GROUP BY r.RUTNOM ORDER BY value DESC";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql);
         java.sql.ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            java.util.Map<String,Object> m = new java.util.HashMap<>();
            m.put("label", rs.getString("label"));
            m.put("value", rs.getDouble("value"));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}

// Ingresos por fecha de todos los viajes (label = VIAFCH (yyyy-MM-dd), value = suma pago)
public java.util.List<java.util.Map<String,Object>> ingresosPorFecha() {
    java.util.List<java.util.Map<String,Object>> out = new java.util.ArrayList<>();
    String sql = "SELECT v.VIAFCH AS f, COALESCE(SUM(p.pago),0) AS total " +
                 "FROM VIAJE v LEFT JOIN pasajeros p ON v.VIANRO = p.VIANRO " +
                 "GROUP BY v.VIAFCH ORDER BY v.VIAFCH";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql);
         java.sql.ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            java.util.Map<String,Object> m = new java.util.HashMap<>();
            java.sql.Date d = rs.getDate("f");
            String label = (d == null) ? "SIN_FECHA" : d.toString();
            m.put("label", label);
            m.put("value", rs.getDouble("total"));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}
public java.util.List<java.util.Map<String,Object>> choferesPorDisponibilidad() {
    java.util.List<java.util.Map<String,Object>> out = new java.util.ArrayList<>();
    String sql = "SELECT COALESCE(CHO_DISPONIBILIDAD,'DESCONOCIDO') AS label, COUNT(*) AS value " +
                 "FROM CHOFER GROUP BY CHO_DISPONIBILIDAD";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql);
         java.sql.ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            java.util.Map<String,Object> m = new java.util.HashMap<>();
            m.put("label", rs.getString("label"));
            m.put("value", rs.getInt("value"));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}
public java.util.List<java.util.Map<String,Object>> pasajerosPorTipo() {
    java.util.List<java.util.Map<String,Object>> out = new java.util.ArrayList<>();
    String sql = "SELECT tipo, COUNT(*) AS cnt FROM pasajeros GROUP BY tipo";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql);
         java.sql.ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            String t = rs.getString("tipo");
            String label = "Desconocido";
            if ("A".equalsIgnoreCase(t)) label = "Adulto";
            else if ("E".equalsIgnoreCase(t)) label = "Estudiante";
            else if ("N".equalsIgnoreCase(t)) label = "Niño";
            java.util.Map<String,Object> m = new java.util.HashMap<>();
            m.put("label", label);
            m.put("value", rs.getInt("cnt"));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}

// 2) Conteo de pasajeros por viaje (label = VIANRO, value = cantidad) ordenado desc (top 20)
public java.util.List<java.util.Map<String,Object>> pasajerosPorViaje() {
    java.util.List<java.util.Map<String,Object>> out = new java.util.ArrayList<>();
    String sql = "SELECT p.VIANRO AS vianro, COUNT(*) AS cnt " +
                 "FROM pasajeros p GROUP BY p.VIANRO ORDER BY cnt DESC LIMIT 20";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql);
         java.sql.ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            java.util.Map<String,Object> m = new java.util.HashMap<>();
            m.put("label", rs.getString("vianro"));
            m.put("value", rs.getInt("cnt"));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}
public java.util.List<java.util.Map<String,Object>> pasajerosPorFecha() {
    java.util.List<java.util.Map<String,Object>> out = new java.util.ArrayList<>();
    String sql = "SELECT v.VIAFCH AS f, COUNT(p.BOLNRO) AS cnt " +
                 "FROM VIAJE v LEFT JOIN pasajeros p ON v.VIANRO = p.VIANRO " +
                 "GROUP BY v.VIAFCH ORDER BY v.VIAFCH";
    try (java.sql.Connection cn = util.MySQLConexion.getConexion();
         java.sql.PreparedStatement st = cn.prepareStatement(sql);
         java.sql.ResultSet rs = st.executeQuery()) {
        while (rs.next()) {
            java.util.Map<String,Object> m = new java.util.HashMap<>();
            java.sql.Date d = rs.getDate("f");
            String label = (d == null) ? "SIN_FECHA" : d.toString();
            m.put("label", label);
            m.put("value", rs.getInt("cnt"));
            out.add(m);
        }
    } catch (Exception ex) { ex.printStackTrace(); }
    return out;
}
}
