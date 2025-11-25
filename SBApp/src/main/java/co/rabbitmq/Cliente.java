package co.rabbitmq;

import java.io.Serializable;

public class Cliente implements Serializable {
    private String idCliente;
    private String nombre;
    private String origen;
    private String destino;
    private String estado;
    private String zona;

    public Cliente() {}

    public Cliente(String idCliente, String nombre, String origen, String destino, String estado, String zona) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.origen = origen;
        this.destino = destino;
        this.estado = estado;
        this.zona = zona;
    }

    public String getId() { return idCliente; }
    public void setId(String idCliente) { this.idCliente = idCliente; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getOrigen() { return origen; }
    public void setOrigen(String origen) { this.origen = origen; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente='" + idCliente + '\'' +
                ", nombre='" + nombre + '\'' +
                ", origen='" + origen + '\'' +
                ", destino='" + destino + '\'' +
                ", estado='" + estado + '\''  +
                ", zona='" + zona + '\'' +
                '}';
    }
}
