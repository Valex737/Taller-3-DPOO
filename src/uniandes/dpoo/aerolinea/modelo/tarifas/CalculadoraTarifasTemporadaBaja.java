package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteCorporativo;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteNatural;

public class CalculadoraTarifasTemporadaBaja extends CalculadoraTarifas
{
    protected static final int COSTO_POR_KM_NATURAL = 600;
    protected static final int COSTO_POR_KM_CORPORATIVO = 900;

    protected static final double DESCUENTO_PEQ = 0.02;
    protected static final double DESCUENTO_MEDIANAS = 0.1;
    protected static final double DESCUENTO_GRANDES = 0.2;

    
    protected int calcularCostoBase(Vuelo vuelo, Cliente cliente)
    {
        int distancia = calcularDistanciaVuelo(vuelo.getRuta());

        if (cliente instanceof ClienteNatural)
        {
            return distancia * COSTO_POR_KM_NATURAL;
        }
        else
        {
            return distancia * COSTO_POR_KM_CORPORATIVO;
        }
    }

    
    protected double calcularPorcentajeDescuento(Cliente cliente)
    {
        if (cliente instanceof ClienteCorporativo)
        {
            ClienteCorporativo cc = (ClienteCorporativo) cliente;

            if (cc.getTamanoEmpresa() == ClienteCorporativo.PEQUENA)
                return DESCUENTO_PEQ;
            else if (cc.getTamanoEmpresa() == ClienteCorporativo.MEDIANA)
                return DESCUENTO_MEDIANAS;
            else if (cc.getTamanoEmpresa() == ClienteCorporativo.GRANDE)
                return DESCUENTO_GRANDES;
        }

        return 0;
    }
}