package uniandes.dpoo.aerolinea.modelo;

import java.util.ArrayList;
import java.util.Collection;

import uniandes.dpoo.aerolinea.exceptions.VueloSobrevendidoException;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.tarifas.CalculadoraTarifas;
import uniandes.dpoo.aerolinea.tiquetes.GeneradorTiquetes;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;

public class Vuelo {
	private String fecha;
    private Ruta ruta;
    private Avion avion;
    private Collection<Tiquete> tiquetes;
    
    
    public Vuelo(Ruta ruta, String fecha, Avion avion)
    {
        this.ruta = ruta;
        this.fecha = fecha;
        this.avion = avion;
        this.tiquetes = new ArrayList<>();
    }
    
    public Ruta getRuta()
    {
        return ruta;
    }

    public String getFecha()
    {
        return fecha;
    }

    public Avion getAvion()
    {
        return avion;
    }

    public Collection<Tiquete> getTiquetes()
    {
        return tiquetes;
    }
    
    public int venderTiquetes(Cliente cliente, CalculadoraTarifas calculadora, int cantidad)
            throws VueloSobrevendidoException
    {
        int disponibles = avion.getCapacidad() - tiquetes.size();

        if (cantidad > disponibles)
        {
            throw new VueloSobrevendidoException(this);
        }

        int valorTotal = 0;

        for (int i = 0; i < cantidad; i++)
        {
            int tarifa = calculadora.calcularTarifa(this, cliente);

            Tiquete tiquete = GeneradorTiquetes.generarTiquete(this, cliente, tarifa);

            tiquetes.add(tiquete);
            valorTotal += tarifa;
        }

        return valorTotal;
    }

    
    public boolean equals(Object obj)
    {
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Vuelo otro = (Vuelo) obj;

        return fecha.equals(otro.fecha) && ruta.equals(otro.ruta);
    }
}
