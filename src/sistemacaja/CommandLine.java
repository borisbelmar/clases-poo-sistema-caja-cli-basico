package sistemacaja;

import java.text.ParseException;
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
        System.out.print(label);
        String text = this.sc.nextLine();
        if (text == null || text.trim().isEmpty()) {
            System.out.println("Error: El texto no puede estar vacío. Por favor, ingrese un valor válido.");
            return ingresarTextoObligatorio(label);
        }
        return text;
    }

    public int ingresarEnteroPositivo(String label) {
        while (true) {
            System.out.print(label);
            String input = this.sc.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number >= 0) {
                    return number;
                }
                System.out.println("Error: El número debe ser positivo. Por favor, ingrese un valor válido.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Entrada inválida. Por favor, ingrese un número entero positivo.");
            }
        }
    }

    public Date ingresarFecha(String label) {
        System.out.print(label);
        String fechaString = this.sc.nextLine();
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date fecha = formato.parse(fechaString);
            return fecha;
        } catch (ParseException e) {
            System.out.println("Error: Formato de fecha inválido. Por favor, use el formato dd/MM/yyyy.");
            return ingresarFecha(label);
        }
    }

    public void imprimirDecorador() {
        System.out.println("----------------------------------------");
    }
}
