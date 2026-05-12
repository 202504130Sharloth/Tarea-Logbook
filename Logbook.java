import java.util.GregorianCalendar;

/**
 * Clase que implementa el TDA Logbook (Libro de registro mensual).
 * Permite almacenar y consultar un valor entero para cada día de un mes específico.
 */
public class Logbook { 
    // Miembros de datos 
    private int logMonth;                  // Mes del libro de registro (1-12)
    private int logYear;                   // Año del libro de registro 
    private int[] entry = new int[31];     // Arreglo de entradas (días del 1 al 31)
    private GregorianCalendar logCalendar; // Clase Calendar integrada de Java 

    /**
     * Constructor que inicializa el libro de registro para un mes y año dados.
     */
    public Logbook(int month, int year) { 
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Mes inválido. Debe estar entre 1 y 12.");
        }
        this.logMonth = month;
        this.logYear = year;
        this.logCalendar = new GregorianCalendar(year, month - 1, 1);
        
        // Inicializar el arreglo de entradas en cero
        for (int i = 0; i < entry.length; i++) {
            entry[i] = 0;
        }
    } 

    /**
     * Almacena un valor en una posición o día específico del mes.
     */
    public void putEntry(int day, int value) { 
        if (day < 1 || day > daysInMonth()) {
            throw new IllegalArgumentException("Día inválido para este mes.");
        }
        entry[day - 1] = value; 
    } 

    /**
     * Devuelve el valor almacenado en un día específico del mes.
     */
    public int getEntry(int day) { 
        if (day < 1 || day > daysInMonth()) {
            throw new IllegalArgumentException("Día inválido para este mes.");
        }
        return entry[day - 1];
    } 

    public int month() { 
        return this.logMonth;
    } 

    public int year() { 
        return this.logYear;
    } 

    /**
     * Calcula dinámicamente el número de días que tiene el mes actual.
     */
    public int daysInMonth() { 
        switch (logMonth) {
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return leapYear() ? 29 : 28;
            default:
                return 31;
        }
    } 

    /**
     * Método auxiliar privado para evaluar si el año asignado es bisiesto.
     */
    private boolean leapYear() { 
        return logCalendar.isLeapYear(logYear);
    } 

    // =========================================================================
    // MÉTODO MAIN: EJECUCIÓN UNIFICADA DE AMBOS PLANES DE PRUEBAS
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("=======================================================");
        System.out.println("        EJECUTANDO PLAN DE PRUEBAS PARTE 1             ");
        System.out.println("=======================================================");

        probarDias("Mes ejemplo", 1, 2002);
        probarDias("Mes en el pasado", 7, 1998);
        probarDias("Mes en futuro", 12, 2022);
        probarDias("Mes actual", 5, 2026);
        probarDias("Febrero para un año no bisiesto", 2, 2021);
        probarDias("Febrero para año bisiesto", 2, 2000);

        try {
            System.out.print("Caso: Mes invalido (13 2021) -> ");
            Logbook lbInvalido = new Logbook(13, 2021);
            System.out.println("Días: " + lbInvalido.daysInMonth());
        } catch (IllegalArgumentException e) {
            System.out.println("VERIFICADO (Excepción capturada correctamente: " + e.getMessage() + ")");
        }

        System.out.println("\n=======================================================");
        System.out.println("        EJECUTANDO PLAN DE PRUEBAS PARTE 2             ");
        System.out.println("=======================================================");

        Logbook miBitacora = new Logbook(5, 2026); // Mayo 2026

        // Prueba 1: Registro día 1 y 15
        miBitacora.putEntry(1, 100);
        miBitacora.putEntry(15, 200);
        System.out.printf("Registro día 1 y 15   -> Día 1: %d | Día 15: %d%n", 
                          miBitacora.getEntry(1), miBitacora.getEntry(15));

        // Prueba 2: Primer y último día del mes
        miBitacora.putEntry(1, 500);
        miBitacora.putEntry(31, 800);
        System.out.printf("Registro día 1 y 31   -> Día 1: %d | Día 31: %d%n", 
                          miBitacora.getEntry(1), miBitacora.getEntry(31));

        // Prueba 3: Todos los viernes del mes (Mayo 2026: 1, 8, 15, 22, 29)
        int[] viernes = {1, 8, 15, 22, 29};
        for (int dia : viernes) {
            miBitacora.putEntry(dia, 10);
        }
        System.out.print("Registro de viernes   -> Valores en días [1, 8, 15, 22, 29]: ");
        for (int dia : viernes) {
            System.out.print(miBitacora.getEntry(dia) + " ");
        }
        System.out.println();

        // Prueba 4: Actualizar la entrada para el primer día
        miBitacora.putEntry(1, 100);
        miBitacora.putEntry(1, 300);
        System.out.printf("Actualizar primer día -> Nuevo valor Día 1: %d%n", miBitacora.getEntry(1));
        System.out.println("=======================================================");
    }

    private static void probarDias(String nombre, int m, int a) {
        Logbook lb = new Logbook(m, a);
        System.out.printf("Caso: %-32s | Entrada: %02d %d | Días: %d%n", 
                          nombre, m, a, lb.daysInMonth());
    }
}
