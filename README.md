# DS.3E2--Ejercicio-7-Generador-de-Componentes-de-Interfaz-Grafica-Minimalista

Explicación y Razonamiento de la Solución

En este ejercicio, el framework gráfico necesita renderizar componentes de interfaz como botones y etiquetas adaptados a dos modos de pantalla: Escritorio y Dispositivo Móvil. Para asegurar que todos los elementos creados mantengan propiedades geométricas homogéneas y una coherencia visual según el entorno activo, utilicé el patrón Factory Method.

El razonamiento de la solución fue el siguiente:

* La interfaz (ComponenteGrafico): Establece un contrato estricto de renderizado con los métodos renderizar y responderInteraccion. De este modo, la aplicación trata a cualquier elemento visual de forma polimórfica sin importar en qué resolución se dibuje.
* Los productos concretos (BotonEscritorio, EtiquetaEscritorio, BotonMovil y EtiquetaMovil): Implementan la interfaz definiendo propiedades geométricas y eventos específicos de cada entorno. El modo escritorio maneja dimensiones fijas y eventos de clic de mouse, mientras que el modo móvil utiliza áreas táctiles ampliadas y gestos de touch.
* El Creador Abstracto (CreadorUI): Declara los métodos de fábrica crearBoton y crearEtiqueta, e incluye el método renderizarPantalla que coordina la construcción y presentación de la interfaz sin acoplarse a clases concretas.
* Las factorías concretas (CreadorUIEscritorio y CreadorUIMovil): Sobrescriben los métodos de fábrica para instanciar únicamente los componentes correspondientes a su modo de pantalla, garantizando la compatibilidad estética y geométrica entre los elementos generados.

Con esta estructura se logra que el sistema cliente construya pantallas completas indicando únicamente la factoría del entorno deseado, evitando bloques condicionales en el código principal.

<img width="1176" height="630" alt="image" src="https://github.com/user-attachments/assets/b011694d-5e47-49d1-966f-06910e75427b" />
