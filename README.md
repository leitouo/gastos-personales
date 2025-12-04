# Sistema de Control de Gastos Personales

Aplicación de escritorio en Java con interfaz gráfica Swing para gestionar gastos personales, categorías y generar reportes estadísticos.

## Características

- ✅ **Gestión de Gastos**: Registrar, editar y eliminar gastos con fecha, monto, categoría y descripción
- ✅ **Categorías Personalizadas**: Crear y gestionar categorías con colores personalizados
- ✅ **Filtros Avanzados**: Filtrar gastos por fecha y/o categoría
- ✅ **Reportes Gráficos**: Visualizar gastos con gráficos de barras por categoría
- ✅ **Estadísticas**: Ver totales, promedios y distribución de gastos
- ✅ **Persistencia de Datos**: Guardar y cargar datos automáticamente
- ✅ **Interfaz en Español**: Todas las opciones y mensajes en español
- ✅ **Sin Dependencias Externas**: Usa solo componentes nativos de Java Swing

## Requisitos

- **Java JDK 8 o superior**

## Instalación y Ejecución

### Compilación y Ejecución

1. Ejecute `compilar.bat` para compilar el proyecto
2. Ejecute `ejecutar.bat` para iniciar la aplicación

### Compilación Manual

```batch
# Compilar
javac -d bin -encoding UTF-8 src\modelo\*.java src\persistencia\*.java src\util\*.java src\vista\*.java src\Main.java

# Ejecutar
java -cp bin Main
```

## Estructura del Proyecto

```
Proyecto/
├── src/
│   ├── modelo/
│   │   ├── Categoria.java       # Clase de categoría
│   │   ├── Gasto.java            # Clase de gasto
│   │   └── GestorGastos.java    # Lógica de negocio (Singleton)
│   ├── persistencia/
│   │   └── PersistenciaDatos.java # Guardar/cargar datos
│   ├── util/
│   │   ├── Utilidades.java       # Métodos auxiliares
│   │   └── GraficoBarras.java    # Componente gráfico
│   ├── vista/
│   │   ├── VentanaPrincipal.java # Ventana principal
│   │   ├── PanelGastos.java      # Panel de gastos
│   │   ├── PanelCategorias.java  # Panel de categorías
│   │   └── PanelReportes.java    # Panel de reportes
│   └── Main.java                  # Clase principal
├── datos/                         # Archivos de datos (generado)
├── compilar.bat                   # Script de compilación
└── ejecutar.bat                   # Script de ejecución
```

## Uso de la Aplicación

### Pestaña Gastos
1. Seleccione la fecha usando el selector de fecha
2. Ingrese el monto del gasto
3. Seleccione una categoría
4. Agregue una descripción (opcional)
5. Haga clic en **Agregar** para registrar
6. Seleccione un gasto de la tabla para **Editar** o **Eliminar**
7. Use los filtros para buscar gastos específicos

### Pestaña Categorías
1. Ingrese nombre y descripción
2. Seleccione un color para la categoría
3. Haga clic en **Agregar** para crear la categoría
4. Seleccione una categoría de la lista para editarla
5. Las categorías con gastos asociados no pueden eliminarse

### Pestaña Reportes
1. Seleccione el período a analizar (Mes Actual, Últimos 3 Meses, Año Actual, etc.)
2. Visualice el gráfico de barras con la distribución de gastos
3. Consulte la tabla resumen con totales por categoría
4. Revise las estadísticas: total gastado, promedio y número de gastos

## Principios de Programación Orientada a Objetos

El proyecto implementa los siguientes principios POO:

- **Encapsulación**: Todos los atributos son privados con getters/setters públicos
- **Abstracción**: Separación clara entre modelo, vista y lógica de negocio
- **Herencia**: Los paneles extienden JPanel, la ventana extiende JFrame
- **Polimorfismo**: Implementación de interfaces (Serializable, Comparable)
- **Patrón Singleton**: GestorGastos garantiza una única instancia
- **Separación de Responsabilidades**: Cada clase tiene una responsabilidad específica

## Datos Persistentes

Los datos se guardan automáticamente en la carpeta `datos/`:
- `gastos.dat` - Lista de gastos serializados
- `categorias.dat` - Lista de categorías serializadas
- `config.dat` - Configuración del sistema (IDs)

## Atajos de Teclado

- **Ctrl + S**: Guardar datos manualmente
- **F5**: Actualizar todos los paneles
- **Alt + F4**: Salir de la aplicación

## Componentes de la Interfaz

- **JSpinner**: Selector de fechas nativo
- **JTable**: Visualización de gastos
- **JComboBox**: Selección de categorías
- **JTabbedPane**: Navegación entre secciones
- **Graphics2D**: Gráficos personalizados

## Autor

Desarrollado con Java Swing siguiendo principios de Programación Orientada a Objetos.

## Licencia

Proyecto educativo - Libre uso
