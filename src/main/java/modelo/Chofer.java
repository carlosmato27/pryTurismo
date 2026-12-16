package modelo;

public class Chofer {
    private String idcod;
    private String chonom;
    private String chofin; // usar String para evitar imports
    private String chocat;
    private double chosba;

    private String direccion;
    private String telefono;
    private String email;
    private String estadoCivil;
    private String tipoVeh;
    private String disponibilidad;
    
    
    public String getIdcod() {
        return idcod;
    }

    public void setIdcod(String idcod) {
        this.idcod = idcod;
    }

    public String getChonom() {
        return chonom;
    }

    public void setChonom(String chonom) {
        this.chonom = chonom;
    }

    public String getChofin() {
        return chofin;
    }

    public void setChofin(String chofin) {
        this.chofin = chofin;
    }

    public String getChocat() {
        return chocat;
    }

    public void setChocat(String chocat) {
        this.chocat = chocat;
    }

    public double getChosba() {
        return chosba;
    }

    public void setChosba(double chosba) {
        this.chosba = chosba;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getTipoVeh() {
        return tipoVeh;
    }

    public void setTipoVeh(String tipoVeh) {
        this.tipoVeh = tipoVeh;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
    
    
}
