package uniandes.dpoo.aerolinea.tiquetes;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class Tiquete {
	private String codigo;
    private int tarifa;
    private boolean usado;
    
    private Vuelo vuelo;
    private Cliente clienteComprador;
    
    public Tiquete(String codigo, Vuelo vuelo, Cliente clienteComprador, int tarifa)
    {
        this.codigo = codigo;
        this.vuelo = vuelo;
        this.clienteComprador = clienteComprador;
        this.tarifa = tarifa;
        this.usado = false;
    }

	public String getCodigo() {
		return codigo;
	}

	public int getTarifa() {
		return tarifa;
	}

	public boolean esUsado() {
		return usado;
	}

	public Vuelo getVuelo() {
		return vuelo;
	}

	public Cliente getClienteComprador() {
		return clienteComprador;
	}
	public void marcarComoUsado()
    {
        usado = true;
    }
    
}
