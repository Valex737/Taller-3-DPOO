package uniandes.dpoo.aerolinea.persistencia;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import uniandes.dpoo.aerolinea.exceptions.AeropuertoDuplicadoException;
import uniandes.dpoo.aerolinea.exceptions.InformacionInconsistenteException;
import uniandes.dpoo.aerolinea.modelo.Aerolinea;
import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Avion;
import uniandes.dpoo.aerolinea.modelo.Ruta;

public class PersistenciaAerolineaJson implements IPersistenciaAerolinea
{
    private static final String AEROPUERTOS = "aeropuertos";
    private static final String AVIONES = "aviones";
    private static final String RUTAS = "rutas";
    private static final String VUELOS = "vuelos";

    private Map<String, Aeropuerto> mapaAeropuertos = new HashMap<>();

    @Override
    public void cargarAerolinea(String archivo, Aerolinea aerolinea)
            throws IOException, InformacionInconsistenteException
    {
        String contenido = new String(Files.readAllBytes(new File(archivo).toPath()));
        JSONObject raiz = new JSONObject(contenido);

        cargarAeropuertos(raiz.getJSONArray(AEROPUERTOS));
        cargarAviones(aerolinea, raiz.getJSONArray(AVIONES));
        cargarRutas(aerolinea, raiz.getJSONArray(RUTAS));
        cargarVuelos(aerolinea, raiz.getJSONArray(VUELOS));
    }

    private void cargarAeropuertos(JSONArray jAeropuertos) throws InformacionInconsistenteException
    {
        for (int i = 0; i < jAeropuertos.length(); i++)
        {
            JSONObject a = jAeropuertos.getJSONObject(i);

            String codigo = a.getString("codigo");
            String nombre = a.getString("nombre");
            String ciudad = a.getString("ciudad");
            double lat = a.getDouble("latitud");
            double lon = a.getDouble("longitud");

            try
            {
                Aeropuerto aeropuerto = new Aeropuerto(nombre, codigo, ciudad, lat, lon);
                mapaAeropuertos.put(codigo, aeropuerto);
            }
            catch (AeropuertoDuplicadoException e)
            {
                throw new InformacionInconsistenteException("Aeropuerto duplicado: " + codigo);
            }
        }
    }

    private void cargarAviones(Aerolinea aerolinea, JSONArray jAviones)
    {
        for (int i = 0; i < jAviones.length(); i++)
        {
            JSONObject a = jAviones.getJSONObject(i);

            String nombre = a.getString("nombre");
            int capacidad = a.getInt("capacidad");

            Avion avion = new Avion(nombre, capacidad);
            aerolinea.agregarAvion(avion);
        }
    }

    private void cargarRutas(Aerolinea aerolinea, JSONArray jRutas) throws InformacionInconsistenteException
    {
        for (int i = 0; i < jRutas.length(); i++)
        {
            JSONObject r = jRutas.getJSONObject(i);

            String codigoRuta = r.getString("codigo");
            String codOrigen = r.getString("origen");
            String codDestino = r.getString("destino");
            String horaSalida = r.getString("horaSalida");
            String horaLlegada = r.getString("horaLlegada");

            Aeropuerto origen = mapaAeropuertos.get(codOrigen);
            Aeropuerto destino = mapaAeropuertos.get(codDestino);

            if (origen == null || destino == null)
            {
                throw new InformacionInconsistenteException(
                        "Aeropuerto no encontrado para la ruta " + codigoRuta);
            }

            Ruta ruta = new Ruta(horaSalida, horaLlegada, codigoRuta, origen, destino);
            aerolinea.agregarRuta(ruta);
        }
    }

    private void cargarVuelos(Aerolinea aerolinea, JSONArray jVuelos) throws InformacionInconsistenteException
    {
        for (int i = 0; i < jVuelos.length(); i++)
        {
            JSONObject v = jVuelos.getJSONObject(i);

            String codigoRuta = v.getString("ruta");
            String fecha = v.getString("fecha");
            String nombreAvion = v.getString("avion");

            try
            {
                aerolinea.programarVuelo(fecha, codigoRuta, nombreAvion);
            }
            catch (Exception e)
            {
                throw new InformacionInconsistenteException(
                        "Error al programar vuelo " + codigoRuta + " en " + fecha + ": " + e.getMessage());
            }
        }
    }

    @Override
    public void salvarAerolinea(String archivo, Aerolinea aerolinea)
    {
        // :(
    }
}