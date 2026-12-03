package sistemacaja;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class CommandLine {
    private Scanner sc;

    public CommandLine() {
        this.sc = new Scanner(System.in);
    }

    public String ingresarTexto(String label) {
        System.out.print(label);
        return this.sc.nextLine();
    }

    public String ingresarTextoObligatorio(String label) {
        while (true) {
            System.out.print(label);
            String text = this.sc.nextLine();
            if (text != null && !text.trim().isEmpty()) {
                return text.trim();
            }
            System.out.println("Error: El texto no puede estar vacío. Por favor, ingrese un valor válido.");
        }
    }

    public int ingresarEntero(String label) {
        while (true) {
            System.out.print(label);
            String input = this.sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Entrada inválida. Por favor, ingrese un número entero.");
            }
        }
    }

    public int ingresarEnteroPositivo(String label) {
        while (true) {
            System.out.print(label);
            String input = this.sc.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number > 0) {
                    return number;
                }
                System.out.println("Error: El número debe ser mayor que 0. Por favor, ingrese un valor válido.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Entrada inválida. Por favor, ingrese un número entero positivo.");
            }
        }
    }

    public Date ingresarFecha(String label) {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        formato.setLenient(false);
        while (true) {
            System.out.print(label);
            String fechaString = this.sc.nextLine().trim();
            ParsePosition pos = new ParsePosition(0);
            Date fecha = formato.parse(fechaString, pos);
            if (fecha != null && pos.getIndex() == fechaString.length()) {
                return fecha;
            }
            System.out.println("Error: Formato de fecha inválido. Por favor, use el formato dd/MM/yyyy.");
        }
    }

    public void imprimirDecorador() {
        System.out.println("----------------------------------------");
    }

    public void cerrar() {
        this.sc.close();
    }
}
