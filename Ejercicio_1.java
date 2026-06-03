/**
 * Nombre del programa: Ejercicio 1
 * Autor: Diego De La Cruz 
 */

import java.util.Scanner; 

// Interface que obliga a implementar el método comunicarse()
interface IMamiferos {

    void comunicarse();

}

// Clase padre que contiene los atributos y métodos comunes
class Mamifero {

    // Atributos protegidos para que las clases hijas puedan acceder a ellos
    protected String nombre;
    protected String raza;
    protected String tipoAnimal;
    protected String fechaNacimiento;
    protected float peso;

    // Constructor que inicializa los atributos del mamífero
    public Mamifero(String nombre, String raza, String tipoAnimal,
                    String fechaNacimiento, float peso) {

        this.nombre = nombre;
        this.raza = raza;
        this.tipoAnimal = tipoAnimal;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    // Método que muestra que el mamífero está comiendo
    public void comer() {
        System.out.println(nombre + " esta comiendo.");
    }

    // Método para mostrar los datos del mamífero
    public void mostrarDatos() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Raza: " + raza);
        System.out.println("Tipo Animal: " + tipoAnimal);
        System.out.println("Fecha Nacimiento: " + fechaNacimiento);
        System.out.println("Peso: " + peso);
    }
}

// Clase hija Perro que hereda de Mamifero
// e implementa la interfaz IMamiferos
class Perro extends Mamifero implements IMamiferos {

    // Atributo exclusivo del perro
    private String lugarEntrenamiento;

    // Constructor del perro
    public Perro(String nombre, String raza, String tipoAnimal,
                 String fechaNacimiento, float peso,
                 String lugarEntrenamiento) {

        // Llama al constructor de la clase padre
        super(nombre, raza, tipoAnimal, fechaNacimiento, peso);

        // Inicializa el atributo propio del perro
        this.lugarEntrenamiento = lugarEntrenamiento;
    }

    // Implementación obligatoria del método comunicarse()
    @Override
    public void comunicarse() {
        System.out.println("Guau Guau");
    }

    // Sobrescribe mostrarDatos para agregar el dato extra
    @Override
    public void mostrarDatos() {

        // Muestra primero los datos heredados
        super.mostrarDatos();

        // Muestra el atributo propio del perro
        System.out.println("Lugar de entrenamiento: "
                + lugarEntrenamiento);
    }
}

// Clase hija Gato que hereda de Mamifero
class Gato extends Mamifero implements IMamiferos {

    // Atributo exclusivo del gato
    private double alturaSalto;

    // Constructor del gato
    public Gato(String nombre, String raza, String tipoAnimal,
                String fechaNacimiento, float peso,
                double alturaSalto) {

        // Llama al constructor de la clase padre
        super(nombre, raza, tipoAnimal, fechaNacimiento, peso);

        // Inicializa el atributo propio del gato
        this.alturaSalto = alturaSalto;
    }

    // Implementación obligatoria del método comunicarse()
    @Override
    public void comunicarse() {
        System.out.println("Miau Miau");
    }

    // Sobrescribe mostrarDatos para agregar el dato extra
    @Override
    public void mostrarDatos() {

        // Muestra primero los datos heredados
        super.mostrarDatos();

        // Muestra el atributo propio del gato
        System.out.println("Altura de salto: "
                + alturaSalto + " metros");
    }
}

// Clase principal donde inicia la ejecución del programa
public class Ejercicio_1 {

    public static void main(String[] args) {

        // Objeto Scanner para capturar datos del teclado
        Scanner teclado = new Scanner(System.in);

        // CAPTURA DE DATOS DEL PERRO
        System.out.println("=== DATOS DEL PERRO ===");

        System.out.print("Nombre: ");
        String nombreP = teclado.nextLine();

        System.out.print("Raza: ");
        String razaP = teclado.nextLine();

        System.out.print("Tipo Animal: ");
        String tipoP = teclado.nextLine();

        System.out.print("Fecha Nacimiento: ");
        String fechaP = teclado.nextLine();

        System.out.print("Peso: ");
        float pesoP = teclado.nextFloat();

        // Limpia el salto de línea pendiente
        teclado.nextLine();

        System.out.print("Lugar de entrenamiento: ");
        String lugar = teclado.nextLine();

        // Crea el objeto perro con los datos ingresados
        Perro perro = new Perro(nombreP, razaP, tipoP,
                fechaP, pesoP, lugar);

        // CAPTURA DE DATOS DEL GATO
        System.out.println("\n=== DATOS DEL GATO ===");

        System.out.print("Nombre: ");
        String nombreG = teclado.nextLine();

        System.out.print("Raza: ");
        String razaG = teclado.nextLine();

        System.out.print("Tipo Animal: ");
        String tipoG = teclado.nextLine();

        System.out.print("Fecha Nacimiento: ");
        String fechaG = teclado.nextLine();

        System.out.print("Peso: ");
        float pesoG = teclado.nextFloat();

        System.out.print("Altura de salto: ");
        double salto = teclado.nextDouble();

        // Crea el objeto gato con los datos ingresados
        Gato gato = new Gato(nombreG, razaG, tipoG,
                fechaG, pesoG, salto);

        // MOSTRAR DATOS DEL PERRO
        System.out.println("\n=== INFORMACION DEL PERRO ===");

        perro.mostrarDatos(); // Muestra los datos del perro
        perro.comer();        // Ejecuta el método comer()
        perro.comunicarse();  // Ejecuta el método comunicarse()

        // MOSTRAR DATOS DEL GATO
        System.out.println("\n=== INFORMACION DEL GATO ===");

        gato.mostrarDatos();  // Muestra los datos del gato
        gato.comer();         // Ejecuta el método comer()
        gato.comunicarse();   // Ejecuta el método comunicarse()

        // Cierra el Scanner
        teclado.close();
    }
}