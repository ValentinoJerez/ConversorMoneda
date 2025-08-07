import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class ConversorDeMoneda {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        Gson gson = new Gson();
        String API_KEY = "9905868325864f404e433d33";

        while (true) {
            System.out.println("******************************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
            System.out.println("1) Dólar =>> Peso argentino");
            System.out.println("2) Peso argentino =>> Dólar");
            System.out.println("3) Dólar =>> Real brasileño");
            System.out.println("4) Real brasileño =>> Dólar");
            System.out.println("5) Dólar =>> Peso colombiano");
            System.out.println("6) Peso colombiano =>> Dólar");
            System.out.println("7) Salir");
            System.out.print("Elija una opción válida: ");

            String opcion = lectura.nextLine();

            if (opcion.equals("7")) {
                System.out.println("Saliendo del programa...");
                break;
            }

            try {
                String monedaBase;
                String monedaDestino;
                
                System.out.print("Ingrese la cantidad a convertir: ");
                double valor = Double.parseDouble(lectura.nextLine());

                switch (opcion) {
                    case "1":
                        monedaBase = "USD";
                        monedaDestino = "ARS";
                        break;
                    case "2":
                        monedaBase = "ARS";
                        monedaDestino = "USD";
                        break;
                    case "3":
                        monedaBase = "USD";
                        monedaDestino = "BRL";
                        break;
                    case "4":
                        monedaBase = "BRL";
                        monedaDestino = "USD";
                        break;
                    case "5":
                        monedaBase = "USD";
                        monedaDestino = "COP";
                        break;
                    case "6":
                        monedaBase = "COP";
                        monedaDestino = "USD";
                        break;
                    default:
                        System.out.println("Opción inválida, por favor intente de nuevo.");
                        continue;
                }

                String direccion = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + monedaBase;

                HttpClient cliente = HttpClient.newHttpClient();
                
                HttpRequest request = HttpRequest.newBuilder().uri(URI.create(direccion)).build();

                HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
                String json = response.body();

                TasasDeCambio tasas = gson.fromJson(json, TasasDeCambio.class);

                double tasaDeCambio = tasas.getConversionRates().get(monedaDestino);
                double resultado = valor * tasaDeCambio;

                System.out.printf("El valor de %.2f %s corresponde al valor final de %.2f %s\n", valor, monedaBase, resultado, monedaDestino);
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un valor numérico válido.");
            } catch (IOException | InterruptedException e) {
                System.out.println("Error al conectar con la API: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado.");
                e.printStackTrace();
            }
        }
        lectura.close();
    }
}