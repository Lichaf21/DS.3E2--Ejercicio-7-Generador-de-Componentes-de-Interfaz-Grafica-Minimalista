// Archivo: Main.java
// 1. Interfaz del Producto
interface ComponenteGrafico {
    void renderizar();
    void responderInteraccion(String evento);
}

// 2. Productos Concretos para Modo Escritorio
class BotonEscritorio implements ComponenteGrafico {
    private String texto;

    public BotonEscritorio(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[BOTÓN ESCRITORIO] Renderizando botón '" + texto + "' (Geometría: 150x40px, Borde Fino, Cursor Puntero).");
    }

    @Override
    public void responderInteraccion(String evento) {
        System.out.println("[EVENTO ESCRITORIO] Botón '" + texto + "' procesó evento de mouse: " + evento);
    }
}

class EtiquetaEscritorio implements ComponenteGrafico {
    private String texto;

    public EtiquetaEscritorio(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[ETIQUETA ESCRITORIO] Renderizando texto '" + texto + "' (Fuente: Segoe UI 14pt, Alineación Izquierda).");
    }

    @Override
    public void responderInteraccion(String evento) {
        System.out.println("[EVENTO ESCRITORIO] Etiqueta '" + texto + "' reaccionó a hover de cursor: " + evento);
    }
}

// 3. Productos Concretos para Modo Dispositivo Móvil
class BotonMovil implements ComponenteGrafico {
    private String texto;

    public BotonMovil(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[BOTÓN MÓVIL] Renderizando botón '" + texto + "' (Geometría: 320x60px, Área Táctil Ampliada, Esquinas Redondeadas).");
    }

    @Override
    public void responderInteraccion(String evento) {
        System.out.println("[EVENTO MÓVIL] Botón '" + texto + "' procesó gesto táctil: " + evento);
    }
}

class EtiquetaMovil implements ComponenteGrafico {
    private String texto;

    public EtiquetaMovil(String texto) {
        this.texto = texto;
    }

    @Override
    public void renderizar() {
        System.out.println("[ETIQUETA MÓVIL] Renderizando texto '" + texto + "' (Fuente: Roboto 18pt Touch, Alineación Centrada).");
    }

    @Override
    public void responderInteraccion(String evento) {
        System.out.println("[EVENTO MÓVIL] Etiqueta '" + texto + "' reaccionó a toque en pantalla: " + evento);
    }
}

// 4. Creador Abstracto (Factory Method)
abstract class CreadorUI {
    // Métodos Fábrica Abstractos
    public abstract ComponenteGrafico crearBoton(String texto);
    public abstract ComponenteGrafico crearEtiqueta(String texto);

    // Lógica de negocio para coordinar la pantalla
    public void renderizarPantalla(String textoBoton, String textoEtiqueta, String eventoPrueba) {
        System.out.println("[SISTEMA GRÁFICO] Construyendo pantalla con coherencia estética...");
        ComponenteGrafico etiqueta = crearEtiqueta(textoEtiqueta);
        ComponenteGrafico boton = crearBoton(textoBoton);
        etiqueta.renderizar();
        boton.renderizar();
        etiqueta.responderInteraccion(eventoPrueba);
        boton.responderInteraccion(eventoPrueba);
        System.out.println("[SISTEMA GRÁFICO] Pantalla renderizada con éxito.\n");
    }
}

// 5. Creadores Concretos
class CreadorUIEscritorio extends CreadorUI {
    @Override
    public ComponenteGrafico crearBoton(String texto) {
        return new BotonEscritorio(texto);
    }

    @Override
    public ComponenteGrafico crearEtiqueta(String texto) {
        return new EtiquetaEscritorio(texto);
    }
}

class CreadorUIMovil extends CreadorUI {
    @Override
    public ComponenteGrafico crearBoton(String texto) {
        return new BotonMovil(texto);
    }

    @Override
    public ComponenteGrafico crearEtiqueta(String texto) {
        return new EtiquetaMovil(texto);
    }
}

// 6. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println(" GENERADOR DE COMPONENTES DE INTERFAZ GRÁFICA ");
        System.out.println("==================================================\n");

        CreadorUI creadorEscritorio = new CreadorUIEscritorio();
        CreadorUI creadorMovil = new CreadorUIMovil();

        System.out.println("--- Modo 1: Renderizado para Monitor de Escritorio ---");
        creadorEscritorio.renderizarPantalla("Guardar Cambios", "Bienvenido al Sistema", "Clic Izquierdo");

        System.out.println("--- Modo 2: Renderizado para Dispositivo Móvil ---");
        creadorMovil.renderizarPantalla("Iniciar Sesión", "Ingresa tus Datos", "Tap Doble");
    }
}
