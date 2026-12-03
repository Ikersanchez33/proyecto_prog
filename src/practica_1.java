
import java.util.Scanner;

public class practica_1 {
    static void main() {

        Scanner sc = new Scanner(System.in);
        double aPagar = 0.0; // La cantidad que se va a tener que pagar
        boolean pagado = false; // Variable usada para confirmar que se ha pagado y volver al menu para hacer otro pago

        System.out.println(" ");
        while (aPagar != -1) {
            System.out.println("******************************\n*   BIENVENIDO A PAYSARELA   *\n******************************");
            System.out.print("Introduce el importe a pagar(ej: 125,50):");
            aPagar = sc.nextDouble();
            System.out.println(" ");
            pagado = false;
            while (!pagado) { //Mientras que no este pagado no se va a hacer otro pago
                if (aPagar > 0) {
                    System.out.println("_________________________________\nSelecciona el método de pago(" + aPagar + "€)\n---------------------------------\n");
                    System.out.println("1. Efectivo");
                    System.out.println("2. Tarjeta");
                    System.out.println("3. Cuenta bancaria\n");

                    System.out.print("Opción:");
                    int opcion = sc.nextInt();
                    System.out.println(" ");

                    if (opcion == 1) {
                        System.out.print("Introduce la cantidad a entregar:");
                        float cantidadPagar = sc.nextFloat(); // Lo que vas a dar para pagar
                        System.out.println(" ");
                        if (cantidadPagar >= aPagar) { //Verifica que lo que se va a dar es lo mismo o superior para que no se pueda pagar faltando dinero
                            System.out.println("SU CAMBIO\n---------");
                            double cambio = cantidadPagar - aPagar;
                            int euroCincuenta = 0;
                            int euroVeinte = 0;
                            int euroDiez = 0;
                            int euroCinco = 0;
                            int euroUno = 0;
                            double cent = 0;
                            for (int i = 0; i < cambio; ) {
                                if (cambio >= 50) {
                                    euroCincuenta++;
                                    cambio -= 50;
                                } else if (cambio >= 20) {
                                    euroVeinte++;
                                    cambio -= 20;
                                } else if (cambio >= 10) {
                                    euroDiez++;
                                    cambio -= 10;
                                } else if (cambio >= 5) {
                                    euroCinco++;
                                    cambio -= 5;
                                } else if (cambio >= 1) {
                                    euroUno++;
                                    cambio -= 1;
                                } else {
                                    cent = cambio;
                                    cambio -= cambio;
                                }
                            }
                            System.out.println("50€   " + euroCincuenta + " billete(s)");
                            System.out.println("20€   " + euroVeinte + " billete(s)");
                            System.out.println("10€   " + euroDiez + " billete(s)");
                            System.out.println("5€   " + euroCinco + " billete(s)");
                            System.out.println("1€   " + euroUno + " euros(s)");
                            System.out.println("cent   " + cent + " centimos(s)");
                            System.out.println(" ");
                            pagado = true; //Confirma que está pagado y te devuelve al menu para hacer otro pago
                        } else { // Si no es una cantidad válida te vuelve al menu para seleccionar método de pago
                            System.out.println("Cantidad errónea, vuelva a intentarlo mas tarde");
                        }
                    } else if (opcion == 2) {
                        System.out.print("Introduce tu tarjeta de crédito:");
                        sc.nextLine();
                        String tarjeta = sc.nextLine();
                        tarjeta = tarjeta.trim();   //tarjeta ya sin espacios
                        String tarjetaBuena = ""; // Almacena la tarjeta ya limpia en esta variable más adelante
                        String tipoTarjeta = ""; // Luego se usara para determinar que tipo de tarjeta es
                        for (int i = 0; i < tarjeta.length(); i++) {  // Bucle para lo que no sea un número no lo escriba en la variable
                            if (tarjeta.charAt(i) >= 48 && tarjeta.charAt(i) <= 57) { //48 -> 57 == 0 -> 9
                                tarjetaBuena += tarjeta.charAt(i);
                            }
                        }
                        if (tarjetaBuena.length() != 16) {
                            System.out.println("Tarjeta no valida(la longitud tiene que ser de 16 y solo se aceptan números)");
                        } else {
                            if (tarjetaBuena.charAt(0) == '3') {      //Determina el tipo de tarjeta
                                tipoTarjeta = "American Express";
                            } else if (tarjetaBuena.charAt(0) == '4') {
                                tipoTarjeta = "Visa";
                            } else if (tarjetaBuena.charAt(0) == '5') {
                                tipoTarjeta = "MasterCard";
                            }
                            int compTarjeta = 0;
                            for (int i = 0; i < tarjetaBuena.length(); i++) {
                                if (i % 2 == 0) { // Si el numero de la tarjeta es par se hará las operaciones correspondientes
                                    int num1 = Integer.parseInt(tarjetaBuena.charAt(i) + ""); // Pasa el carácter de la tarjeta a número entero
                                    num1 = num1 * 2;
                                    if (num1 > 9) {
                                        num1 = num1 - 9;
                                        compTarjeta += num1;
                                    } else {
                                        compTarjeta += num1;
                                    }
                                } else { // Si el numero no es par se añade directamente
                                    int num2 = Integer.parseInt(tarjetaBuena.charAt(i) + "");
                                    compTarjeta += num2;
                                }
                            }
                            System.out.println("Su tarjeta de crédito: " + tarjetaBuena);
                            System.out.println("Tipo de tarjeta: " + tipoTarjeta);
                            if (compTarjeta % 10 == 0 && compTarjeta < 150) { // Si cumple con las condiciones para que sea válida la tarjeta se imprimirá lo siguiente
                                System.out.println("Su cuenta tarjeta " + tarjetaBuena + " es valida");
                                System.out.println("Se le ha cobrado " + aPagar + "€");
                                System.out.println("! Gracias por su compra ¡");
                                pagado = true;
                            } else { // Muestra lo siguiente cuando la tarjeta no es válida
                                System.out.println("Su cuenta tarjeta " + tarjetaBuena + " no es valida");
                            }
                        }
                    } else if (opcion == 3) {
                        System.out.print("Introduce tu número de cuenta corriente (20 números):");
                        sc.nextLine();
                        String ccc = sc.nextLine();
                        String cccBuena = ""; // Cuenta bancaria lista para operar
                        for (int i = 0; i < ccc.length(); i++) { // Bucle para lo que no sea un número no lo escriba en la variable
                            if (ccc.charAt(i) >= 48 && ccc.charAt(i) <= 57) {
                                cccBuena += ccc.charAt(i);
                            }
                        }
                        if (cccBuena.length() != 20) { // Si la longitud de la cuenta bancaria es distinta a 20 es incorrecta
                            System.out.println("Formato incorrecto");
                        } else {
                            System.out.println("Núm. CCC:" + cccBuena);
                            String codCont = cccBuena.substring(8, 10); //Coge el código de control sin verificar
                            String opera1 = "00" + cccBuena.substring(0, 8); //Coger los 8 primeros dígitos y les añade al principio 00
                            String opera2 = cccBuena.substring(10); // Coger los últimos 10 dígitos
                            int cont1 = 0; // Suma total de los 10 primeros dígitos
                            int cont2 = 0; // Suma total de los 10 últimos dígitos
                            for (int i = 0; i < opera1.length(); i++) { // Pasa cada dígito a entero luego hace la multiplicación según la posición y lo suma al total de los 10 primeros dígitos
                                int num1 = Integer.parseInt(opera1.charAt(i) + "");
                                num1 = num1 * (Math.powExact(2, i) % 11);
                                cont1 += num1;
                            }
                            int cdc1 = 11 - (cont1 % 11); // Primer digito del código de control verificado
                            if (cdc1 == 10) { // Si el dígito es 10 pasa a valer 1
                                cdc1 = 1;
                            } else if (cdc1 == 11) { // Si el dígito es 11 pasa a valer 0
                                cdc1 = 0;
                            }
                            for (int i = 0; i < opera2.length(); i++) { // Repite lo mismo del bucle anterior pero con los últimos 10 dígitos de la ccb
                                int num2 = Integer.parseInt(opera2.charAt(i) + "");
                                num2 = num2 * (Math.powExact(2, i) % 11);
                                cont2 += num2;
                            }
                            int cdc2 = 11 - (cont2 % 11);
                            if (cdc2 == 10) {
                                cdc2 = 1;
                            } else if (cdc2 == 11) {
                                cdc2 = 0;
                            }
                            String codCont2 = cdc1 + "" + cdc2; // Junta los dos dígitos de control ya calculados
                            if (codCont.equals(codCont2)) { // Si el dígito de control del principio es igual al calculado entonces la ccb es correcta
                                System.out.println("Su cuenta " + cccBuena + " es correcta. DC:" + codCont + " = " + codCont2);
                                System.out.println("Se le ha cobrado " + aPagar + "€");
                                System.out.println("!GRACIAS POR SU COMPRA¡");
                                pagado = true;
                            } else { // Si no es erróneo
                                System.out.println("Su cuenta " + cccBuena + " no es correcta. DC:" + codCont + " = " + codCont2);
                            }
                        }

                    } else { // Si la opción de método de pago no es correcta vuelve al preguntar
                        System.out.println("Opción incorrecta, escoja otra");
                    }

                } else if (aPagar == -1) { // Si aPagar es -1 se acaba el programa
                    System.out.println("Saliendo del programa");
                    pagado = true;
                } else { // Si aPagar es no es correcta mostrar pedir otra cantidad de pago
                    System.out.println("Opción incorrecta, escoja otra");
                    System.out.println(" ");
                    pagado = true;
                }
            }
        }
    }
}
