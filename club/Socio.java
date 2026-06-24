package club;

import java.util.ArrayList;

public class Socio
{
    public enum Tipo
    {
        VIP,
        REGULAR
    }

    public final static double FONDOS_INICIALES_REGULARES = 50;
    public final static double FONDOS_INICIALES_VIP = 100;
    public final static double MONTO_MAXIMO_REGULARES = 1000;
    public final static double MONTO_MAXIMO_VIP = 5000;

    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipoSubscripcion;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    public Socio( String pCedula, String pNombre, Tipo pTipo )
    {
        cedula = pCedula;
        nombre = pNombre;
        tipoSubscripcion = pTipo;

        switch( tipoSubscripcion )
        {
            case VIP:
                fondos = FONDOS_INICIALES_VIP;
                break;
            default:
                fondos = FONDOS_INICIALES_REGULARES;
        }

        facturas = new ArrayList<Factura>( );
        autorizados = new ArrayList<String>( );
    }

    public String darNombre( )
    {
        return nombre;
    }

    public String darCedula( )
    {
        return cedula;
    }

    public double darFondos( )
    {
        return fondos;
    }

    public Tipo darTipo( )
    {
        return tipoSubscripcion;
    }

    public ArrayList<Factura> darFacturas( )
    {
        return facturas;
    }

    public ArrayList<String> darAutorizados( )
    {
        return autorizados;
    }

    private boolean existeAutorizado( String pNombreAutorizado )
    {
        boolean encontro = false;
        for( int i = 0; i < autorizados.size( ) && !encontro; i++ )
        {
            String a = autorizados.get( i );
            if( a.equalsIgnoreCase( pNombreAutorizado ) )
            {
                encontro = true;
            }
        }
        return encontro;
    }

    private boolean tieneFacturaAsociada( String pNombreAutorizado)
    {
        boolean tiene = false;
        for( int i = 0; i < facturas.size( ) && !tiene; i++ )
        {
            Factura factura = facturas.get( i );
            if( factura.darNombre( ).equalsIgnoreCase( pNombreAutorizado ) )
            {
                tiene = true;
            }
        }
        return tiene;
    }

    public void aumentarFondos( double pFondos )
    {
        if( tipoSubscripcion == Tipo.VIP && pFondos + fondos > MONTO_MAXIMO_VIP )
        {
            System.out.println("Con este monto se excederian los fondos maximos de un socio VIP, ingrese una cantidad menor" );
        }
        else if( tipoSubscripcion == Tipo.REGULAR && pFondos + fondos > MONTO_MAXIMO_REGULARES )
        {
            System.out.println( "Con este monto se excederian los fondos maximos de un socio regular, ingrese una cantidad menor" );
        }
        else
        {
            fondos = fondos + pFondos;
            System.out.println("Fondos aumentados con exito. Nuevo saldo: $" + fondos);
        }
    }

    public void registrarConsumo( String pNombre, String pConcepto, double pValor )
    {
        if( pValor > fondos )
        {
            System.out.println( "El socio no posee fondos suficientes para este consumo" );
        }
        else
        {
            Factura nuevaFactura = new Factura( pNombre, pConcepto, pValor );
            facturas.add( nuevaFactura );
            System.out.println("Consumo registrado de forma exitosa.");
        }
    }

    public void agregarAutorizado( String pNombreAutorizado )
    {
        if( pNombreAutorizado.equalsIgnoreCase( darNombre( ) ) )
        {
            System.out.println( "No puede agregar al socio como autorizado." );
            return;
        }

        if( fondos == 0 )
        {
            System.out.println( "El socio no tiene fondos para financiar un nuevo autorizado." );
            return;
        }

        if( !existeAutorizado( pNombreAutorizado ) )
        {
            autorizados.add( pNombreAutorizado );
            System.out.println("Autorizado '" + pNombreAutorizado + "' agregado exitosamente.");
        }
        else
        {
            System.out.println("El autorizado ya existe." );
        }
    }

    public void eliminarAutorizado( String pNombreAutorizado )
    {
        if( tieneFacturaAsociada( pNombreAutorizado ) )
        {
            System.out.println( pNombreAutorizado + " tiene una factura sin pagar y no se puede remover.");
            return;
        }

        boolean encontro = false;
        for( int i = 0; i < autorizados.size( ) && !encontro; i++ )
        {
            if( autorizados.get( i ).equalsIgnoreCase( pNombreAutorizado ) )
            {
                autorizados.remove( i );
                encontro = true;
                System.out.println("Autorizado removido.");
            }
        }
        if(!encontro) {
            System.out.println("No se encontro al autorizado.");
        }
    }

    public void pagarFactura( int pIndiceFactura )
    {
        if (pIndiceFactura < 0 || pIndiceFactura >= facturas.size()) {
            System.out.println("Indice de factura invalido.");
            return;
        }

        Factura factura = facturas.get( pIndiceFactura );
        if( factura.darValor( ) > fondos )
        {
            System.out.println( "El socio no posee fondos suficientes para pagar esta factura" );
        }
        else
        {
            fondos = fondos - factura.darValor( );
            facturas.remove( pIndiceFactura );
            System.out.println("Factura pagada correctamente. Fondos restantes: $" + fondos);
        }
    }

    @Override
    public String toString( )
    {
        return cedula + " - " + nombre + " (" + tipoSubscripcion + ")";
    }
}