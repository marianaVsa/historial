import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Deque<String> historial = new ArrayDeque<>();
        historial.push("https://www.google.com");
        historial.push("https://www.canva.com");
        historial.push("https://www.github.com");

        System.out.println("Historial actual: " + historial);

        String paginaAnterior = historial.pop();
        System.out.println("Retrocediendo, se quitó: " + paginaAnterior);

        String paginaActual = historial.peek();
        System.out.println("Página actual: " + paginaActual);

        historial.push("https://www.github.com");
        System.out.println("Nueva página");

        System.out.println("Historial: " + historial);
    }
}