public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("--- Movimientos del Alfil ---");
        
        // 1. Leemos la entrada (Ejemplo: "d5")
        String posicion = System.console().readLine("Introduce la posición del alfil (ej. d5): ");
        
        // Validación básica de seguridad
        if (posicion.length() != 2) {
            System.out.println("Error: Formato incorrecto. Usa una letra y un número (ej. d5)");
            return;
        }

        // 2. Desglosamos la entrada en Columna y Fila numéricas
        // 'charAt(0)' saca la letra (ej. 'd')
        char columnaLetra = posicion.charAt(0); 
        // Convertimos la letra a número: 'a'->1, 'b'->2, etc.
        int columna = (int)columnaLetra - 'a' + 1; 

        // Convertimos el segundo caracter a número entero
        int fila = Character.getNumericValue(posicion.charAt(1));

        // Verificamos que esté dentro del tablero
        if (columna < 1 || columna > 8 || fila < 1 || fila > 8) {
            System.out.println("Error: Posición fuera del tablero.");
            return;
        }

        System.out.println("El alfil en " + posicion + " puede moverse a:");
        System.out.print("[ ");

        // --- LÓGICA DE MOVIMIENTOS ---

        // DIRECCIÓN 1: Arriba - Derecha (Fila aumenta, Columna aumenta)
        for (int f = fila + 1, c = columna + 1; f <= 8 && c <= 8; f++, c++) {
            // Convertimos el número de columna de vuelta a letra (ej. 1 -> 'a')
            char letra = (char)('a' + c - 1);
            System.out.print(letra + "" + f + " ");
        }

        // DIRECCIÓN 2: Arriba - Izquierda (Fila aumenta, Columna disminuye)
        for (int f = fila + 1, c = columna - 1; f <= 8 && c >= 1; f++, c--) {
            char letra = (char)('a' + c - 1);
            System.out.print(letra + "" + f + " ");
        }

        // DIRECCIÓN 3: Abajo - Derecha (Fila disminuye, Columna aumenta)
        for (int f = fila - 1, c = columna + 1; f >= 1 && c <= 8; f--, c++) {
            char letra = (char)('a' + c - 1);
            System.out.print(letra + "" + f + " ");
        }

        // DIRECCIÓN 4: Abajo - Izquierda (Fila disminuye, Columna disminuye)
        for (int f = fila - 1, c = columna - 1; f >= 1 && c >= 1; f--, c--) {
            char letra = (char)('a' + c - 1);
            System.out.print(letra + "" + f + " ");
        }

        System.out.println("]");
    }
}
