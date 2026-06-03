/**
 * Nombre del programa: Ejercicio 3
 * Autor: Diego De La Cruz 
 */


// Clase abstracta (no se pueden crear objetos directamente de ella)
abstract class Mamifero {

    // Atributos comunes para todos los mamíferos
    protected String nombre;
    protected String raza;
    protected String tipoAnimal;
    protected String fechaNacimiento;
    protected float peso;

    // Constructor que inicializa los datos del mamífero
    public Mamifero(String nombre, String raza, String tipoAnimal,
                    String fechaNacimiento, float peso) {

        this.nombre = nombre;
        this.raza = raza;
        this.tipoAnimal = tipoAnimal;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    // Método que muestra que el animal está comiendo
    public void comer() {
        System.out.println(nombre + " esta comiendo.");
    }

    // Método que muestra los datos generales del mamífero
    public void mostrarDatos() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Raza: " + raza);
        System.out.println("Tipo Animal: " + tipoAnimal);
        System.out.println("Fecha Nacimiento: " + fechaNacimiento);
        System.out.println("Peso: " + peso);
    }

    // Método abstracto.
    // Obliga a las clases hijas a definir cómo se comunica el animal.
    public abstract void comunicarse();
}

// Clase Perro que hereda de Mamifero
class Perro extends Mamifero {

    // Atributo propio del perro
    private String lugarEntrenamiento;

    // Constructor del perro
    public Perro(String nombre, String raza, String tipoAnimal,
                 String fechaNacimiento, float peso,
                 String lugarEntrenamiento) {

        // Llama al constructor de la clase padre
        super(nombre, raza, tipoAnimal, fechaNacimiento, peso);

        // Guarda el lugar de entrenamiento
        this.lugarEntrenamiento = lugarEntrenamiento;
    }

    // Implementación del método abstracto comunicarse()
    @Override
    public void comunicarse() {
        System.out.println("Guau Guau");
    }

    // Muestra los datos del perro
    @Override
    public void mostrarDatos() {

        // Muestra los datos heredados de Mamifero
        super.mostrarDatos();

        // Muestra el dato propio del perro
        System.out.println("Lugar de entrenamiento: "
                + lugarEntrenamiento);
    }
}

// Clase Gato que hereda de Mamifero
class Gato extends Mamifero {

    // Atributo propio del gato
    private double alturaSalto;

    // Constructor del gato
    public Gato(String nombre, String raza, String tipoAnimal,
                String fechaNacimiento, float peso,
                double alturaSalto) {

        // Llama al constructor de la clase padre
        super(nombre, raza, tipoAnimal, fechaNacimiento, peso);

        // Guarda la altura de salto
        this.alturaSalto = alturaSalto;
    }

    // Implementación del método abstracto comunicarse()
    @Override
    public void comunicarse() {
        System.out.println("Miau Miau");
    }

    // Muestra los datos del gato
    @Override
    public void mostrarDatos() {

        // Muestra los datos heredados de Mamifero
        super.mostrarDatos();

        // Muestra el dato propio del gato
        System.out.println("Altura de salto: "
                + alturaSalto + " metros");
    }
}

// Clase principal
public class Ejercicio_3 {

    public static void main(String[] args) {

        // Arreglo de tipo Mamifero para guardar diferentes animales
        Mamifero[] animales = new Mamifero[2];

        // Crear un objeto Perro y guardarlo en la posición 0
        animales[0] = new Perro(
                "Rocky",
                "Pastor Aleman",
                "Perro",
                "10/05/2022",
                25.5f,
                "Escuela K9");

        // Crear un objeto Gato y guardarlo en la posición 1
        animales[1] = new Gato(
                "Michi",
                "Siames",
                "Gato",
                "15/02/2023",
                4.2f,
                1.8);

        // Título de salida
        System.out.println("=== LISTA DE MAMIFEROS ===\n");

        // Recorrer todos los animales del arreglo
        for (Mamifero animal : animales) {

            // Mostrar datos del animal
            animal.mostrarDatos();

            // Mostrar que está comiendo
            animal.comer();

            // Mostrar cómo se comunica
            animal.comunicarse();

            // Línea separadora
            System.out.println("-------------------");
        }
    }
}