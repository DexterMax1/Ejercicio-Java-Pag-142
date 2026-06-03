/**
 * Nombre del programa: Ejercicio 2
 * Autor: Diego De La Cruz 
 */


import java.util.Scanner;

// Clase abstracta
abstract class Mamifero {

    // Atributos comunes para todos los mamíferos
    protected String nombre;
    protected String raza;
    protected String tipoAnimal;
    protected String fechaNacimiento;
    protected float peso;

    // Constructor de la clase abstracta
    public Mamifero(String nombre, String raza, String tipoAnimal,
                    String fechaNacimiento, float peso) {

        this.nombre = nombre;
        this.raza = raza;
        this.tipoAnimal = tipoAnimal;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    // Método normal heredado por las clases hijas
    public void comer() {
        System.out.println(nombre + " esta comiendo.");
    }

    // Método para mostrar información
    public void mostrarDatos() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Raza: " + raza);
        System.out.println("Tipo Animal: " + tipoAnimal);
        System.out.println("Fecha Nacimiento: " + fechaNacimiento);
        System.out.println("Peso: " + peso);
    }

    // Método abstracto
    // No tiene implementación aquí
    // Las clases hijas deben implementarlo
    public abstract void comunicarse();
}

// Clase Perro
class Perro extends Mamifero {

    private String lugarEntrenamiento;

    public Perro(String nombre, String raza, String tipoAnimal,
                 String fechaNacimiento, float peso,
                 String lugarEntrenamiento) {

        super(nombre, raza, tipoAnimal, fechaNacimiento, peso);
        this.lugarEntrenamiento = lugarEntrenamiento;
    }

    // Implementación obligatoria del método abstracto
    @Override
    public void comunicarse() {
        System.out.println("Guau Guau");
    }

    @Override
    public void mostrarDatos() {

        super.mostrarDatos();

        System.out.println("Lugar de entrenamiento: "
                + lugarEntrenamiento);
    }
}

// Clase Gato
class Gato extends Mamifero {

    private double alturaSalto;

    public Gato(String nombre, String raza, String tipoAnimal,
                String fechaNacimiento, float peso,
                double alturaSalto) {

        super(nombre, raza, tipoAnimal, fechaNacimiento, peso);
        this.alturaSalto = alturaSalto;
    }

    // Implementación obligatoria del método abstracto
    @Override
    public void comunicarse() {
        System.out.println("Miau Miau");
    }

    @Override
    public void mostrarDatos() {

        super.mostrarDatos();

        System.out.println("Altura de salto: "
                + alturaSalto + " metros");
    }
}

// Clase principal
public class Ejercicio_2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // DATOS DEL PERRO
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
        teclado.nextLine();

        System.out.print("Lugar de entrenamiento: ");
        String lugar = teclado.nextLine();

        Perro perro = new Perro(nombreP, razaP, tipoP,
                fechaP, pesoP, lugar);

        // DATOS DEL GATO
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

        Gato gato = new Gato(nombreG, razaG, tipoG,
                fechaG, pesoG, salto);

        // MOSTRAR PERRO
        System.out.println("\n=== INFORMACION DEL PERRO ===");

        perro.mostrarDatos();
        perro.comer();
        perro.comunicarse();

        // MOSTRAR GATO
        System.out.println("\n=== INFORMACION DEL GATO ===");

        gato.mostrarDatos();
        gato.comer();
        gato.comunicarse();

        teclado.close();
    }
}
