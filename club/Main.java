package club;

import java.util.ArrayList;
import java.util.Scanner;
import club.Socio.Tipo;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int op;
        Club c = new Club();

        // Precarga de datos iniciales para agilizar el testeo
        c.afiliarSocio("123", "Ricardo Ibujes", Tipo.REGULAR);
        c.afiliarSocio("456", "Luis Paredes", Tipo.VIP);

        do {
            System.out.println("\n========= MENU ADMINISTRACION CLUB =========");
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Ver facturas y pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio.");
            System.out.println("5. Aumentar fondos de la cuenta de un socio.");
            System.out.println("6. Obtener total de consumos de un socio");
            System.out.println("7. Validar si se puede eliminar un socio");
            System.out.println("8. Salir");
            System.out.print("Ingrese una opcion: ");

            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                op = -1; // Fuerza la entrada al default si el usuario digita letras en el menú principal
            }

            switch (op) {
                case 1: {
                    try {
                        System.out.print("Ingrese la cédula del nuevo socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese el nombre completo: ");
                        String nombre = sc.nextLine();
                        System.out.print("Seleccione tipo de suscripcion (1. VIP, 2. REGULAR): ");

                        int t = Integer.parseInt(sc.nextLine());
                        Tipo tipo = (t == 1) ? Tipo.VIP : Tipo.REGULAR;

                        c.afiliarSocio(cedula, nombre, tipo);
                    } catch (NumberFormatException e) {
                        System.out.println("Error de entrada: Debe ingresar un numero entero para seleccionar el tipo.");
                    } catch (Exception e) {
                        System.out.println("Error inesperado al afiliar socio: " + e.getMessage());
                    }
                } break;

                case 2: {
                    try {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese el nombre completo de la persona a autorizar: ");
                        String autorizado = sc.nextLine();

                        c.agregarAutorizadoSocio(cedula, autorizado);
                    } catch (Exception e) {
                        System.out.println("Error al agregar autorizado: " + e.getMessage());
                    }
                } break;

                case 3: {
                    try {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.nextLine();

                        ArrayList<Factura> facturas = c.darFacturasSocio(cedula);
                        if (facturas == null) {
                            System.out.println("El socio no existe.");
                        } else if (facturas.isEmpty()) {
                            System.out.println("El socio no presenta facturas pendientes por pagar.");
                        } else {
                            System.out.println("--- Facturas pendientes ---");
                            for (int i = 0; i < facturas.size(); i++) {
                                System.out.println("[" + i + "] " + facturas.get(i).toString());
                            }
                            System.out.print("Ingrese el indice de la factura que desea pagar: ");
                            int indice = Integer.parseInt(sc.nextLine());

                            c.pagarFacturaSocio(cedula, indice);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error de entrada: El indice de la factura debe ser un numero entero.");
                    } catch (Exception e) {
                        System.out.println("Error en el proceso de pago: " + e.getMessage());
                    }
                } break;

                case 4: {
                    try {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese el nombre de quien consume (Socio o Autorizado): ");
                        String cliente = sc.nextLine();
                        System.out.print("Ingrese el concepto del consumo: ");
                        String concepto = sc.nextLine();
                        System.out.print("Ingrese el valor del consumo: ");

                        double valor = Double.parseDouble(sc.nextLine());
                        c.registrarConsumo(cedula, cliente, concepto, valor);
                    } catch (NumberFormatException e) {
                        System.out.println("Error de entrada: El valor del consumo debe ser un numero decimal valido.");
                    } catch (Exception e) {
                        System.out.println("Error al registrar consumo: " + e.getMessage());
                    }
                } break;

                case 5: {
                    try {
                        System.out.print("Ingrese la cédula del socio: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese el valor a aumentar a los fondos: ");

                        double aumento = Double.parseDouble(sc.nextLine());
                        c.aumentarFondosSocio(cedula, aumento);
                    } catch (NumberFormatException e) {
                        System.out.println("Error de entrada: El monto de aumento debe ser un numero valido.");
                    } catch (Exception e) {
                        System.out.println("Error al modificar fondos: " + e.getMessage());
                    }
                } break;

                case 6: {
                    try {
                        System.out.print("Ingrese la cedula del socio para ver sus consumos: ");
                        String cedula = sc.nextLine();

                        double total = c.obtenerTotalConsumos(cedula);
                        System.out.println("El valor total de consumos del socio es: $" + total);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Excepcion del Sistema -> " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Error general: " + e.getMessage());
                    }
                } break;

                case 7: {
                    try {
                        System.out.print("Ingrese la cedula del socio a evaluar para eliminacion: ");
                        String cedula = sc.nextLine();

                        c.sePuedeEliminarSocio(cedula);
                        System.out.println("El socio cumple con todas las condiciones puede ser eliminado.");
                    } catch (IllegalStateException e) {
                        System.out.println("Excepcion de Eliminacion -> " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Error general: " + e.getMessage());
                    }
                } break;

                case 8: {
                    System.out.println("¡Gracias por usar la aplicacion!");
                } break;

                default:
                    System.out.println("Opcion invalida, intente de nuevo.");
            }

        } while (op != 8);
    }
}