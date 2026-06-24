package club;

import java.util.ArrayList;
import club.Socio.Tipo;

public class Club
{
    public final static int MAXIMO_VIP = 3;
    private ArrayList<Socio> socios;

    public Club( )
    {
        socios = new ArrayList<Socio>( );
    }

    public ArrayList<Socio> darSocios( )
    {
        return socios;
    }

    public void afiliarSocio( String pCedula, String pNombre, Tipo pTipo )
    {
        Socio s = buscarSocio( pCedula );

        if( pTipo == Tipo.VIP && contarSociosVIP( ) == MAXIMO_VIP )
        {
            System.out.println("El club en el momento no acepta mas socios VIP" );
            return;
        }

        if( s == null )
        {
            Socio nuevoSocio = new Socio( pCedula, pNombre, pTipo );
            socios.add( nuevoSocio );
            System.out.println("Socio afiliado con exito: " + pNombre);
        }
        else
        {
            System.out.println( "El socio ya existe" );
        }
    }

    public Socio buscarSocio( String pCedulaSocio )
    {
        Socio elSocio = null;
        boolean encontre = false;
        int numSocios = socios.size( );
        for( int i = 0; i < numSocios && !encontre; i++ )
        {
            Socio s = socios.get( i );
            if( s.darCedula( ).equals( pCedulaSocio ) )
            {
                elSocio = s;
                encontre = true;
            }
        }
        return elSocio;
    }

    public int contarSociosVIP( )
    {
        int conteo = 0;
        for( Socio socio : socios )
        {
            if( socio.darTipo( ) == Tipo.VIP )
            {
                conteo++;
            }
        }
        return conteo;
    }

    public ArrayList<String> darAutorizadosSocio( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );
        ArrayList<String> autorizados = new ArrayList<String>( );
        if (s != null) {
            autorizados.add( s.darNombre( ) );
            autorizados.addAll( s.darAutorizados( ) );
        }
        return autorizados;
    }

    public void agregarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s != null) {
            s.agregarAutorizado( pNombreAutorizado );
        } else {
            System.out.println("Socio no encontrado.");
        }
    }

    public void eliminarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s != null) {
            s.eliminarAutorizado( pNombreAutorizado );
        } else {
            System.out.println("Socio no encontrado.");
        }
    }

    public void registrarConsumo( String pCedulaSocio, String pNombreCliente, String pConcepto, double pValor )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s != null) {
            s.registrarConsumo( pNombreCliente, pConcepto, pValor );
        } else {
            System.out.println("Socio no encontrado.");
        }
    }

    public ArrayList<Factura> darFacturasSocio( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );
        return (s != null) ? s.darFacturas( ) : null;
    }

    public void pagarFacturaSocio( String pCedulaSocio, int pFacturaIndice )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s != null) {
            s.pagarFactura( pFacturaIndice );
        } else {
            System.out.println("Socio no encontrado.");
        }
    }

    public void aumentarFondosSocio( String pCedulaSocio, double pValor )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if (s != null) {
            s.aumentarFondos( pValor );
        } else {
            System.out.println("Socio no encontrado.");
        }
    }


    public double obtenerTotalConsumos( String pCedula ) throws IllegalArgumentException
    {
        Socio s = buscarSocio( pCedula );
        if( s == null )
        {
            throw new IllegalArgumentException("Condicion de no existe socio para la cedula: " + pCedula);
        }

        double total = 0;
        ArrayList<Factura> facturas = s.darFacturas( );

        for( Factura f : facturas )
        {
            total += f.darValor( );
        }

        return total;
    }


    public void sePuedeEliminarSocio( String pCedula ) throws IllegalStateException
    {
        Socio s = buscarSocio( pCedula );

        if( s == null )
        {
            throw new IllegalStateException("No existe un socio con la cedula recibida como parametro.");
        }

        if( s.darTipo( ) == Tipo.VIP )
        {
            throw new IllegalStateException("El socio es de tipo VIP. No se pueden eliminar socios de tipo VIP.");
        }

        if( s.darFacturas( ).size( ) > 0 )
        {
            throw new IllegalStateException("El socio tiene facturas pendientes de pago. No se pueden eliminar socios con facturas pendientes.");
        }

        if( s.darAutorizados( ).size( ) > 1 )
        {
            throw new IllegalStateException("El socio tiene mas de un autorizado. No se puede eliminar un socio con mas de un autorizado.");
        }

    }
}