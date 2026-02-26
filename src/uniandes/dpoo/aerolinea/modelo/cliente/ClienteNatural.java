package uniandes.dpoo.aerolinea.modelo.cliente;

public class ClienteNatural extends Cliente{
	
	public static final String NATURAL = "Natural";
	private String nombre;
	
	public ClienteNatural(String identificador, String nombre)
    {
        super(identificador);
        this.nombre = nombre;
    }


    public String getTipoCliente()
    {
        return NATURAL;
    }

    public String getIdentificador()
    {
        return super.getIdentificador();
    }
}


