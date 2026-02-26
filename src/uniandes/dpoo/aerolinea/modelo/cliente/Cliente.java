package uniandes.dpoo.aerolinea.modelo.cliente;

import java.util.ArrayList;
import java.util.Collection;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;

public abstract class Cliente {
	
	protected String identificador;
	protected Collection<Tiquete> tiquetes;

	
	public Cliente(String identificador)
    {
        this.identificador = identificador;
        this.tiquetes = new ArrayList<>();
    }

    public String getIdentificador()
    {
        return identificador;
    }
    
    public abstract String getTipoCliente();
    
    public void agregarTiquete(Tiquete tiquete)
    {
        tiquetes.add(tiquete);
    }
    
    public int calcularValorTotalTiquetes()
    {
        int total = 0;
        for (Tiquete t : tiquetes)
        {
            total += t.getTarifa();
        }
        return total;
    }
        
    public void usarTiquetes(Vuelo vuelo)
    {
        for (Tiquete t : tiquetes)
        {
            if (t.getVuelo().equals(vuelo))
            {
                t.marcarComoUsado();
            }
        }
    }
    }