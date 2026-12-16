Sistema de Gestión de Viajes y Turismo (pryTurismo)

Aplicación de escritorio desarrollada en Java (Swing) bajo el patrón Modelo-Vista-Controlador (MVC) con Apache Maven y persistencia en MySQL. El sistema administra de forma integral las operaciones de una empresa de transporte interprovincial y turismo: gestión de flota y conductores, programación de salidas, venta de boletos con facturación automática y reportes gráficos estadísticos.

Arquitectura del Proyecto (MVC)

El código está organizado en paquetes independientes para separar la interfaz gráfica, la lógica de negocio y el acceso a datos:
• FinalPOO (PryTurismo.java): Punto de entrada principal de la aplicación.
• modelo (Bus, Chofer, Pasajero, Ruta, Usuario, Viaje): Entidades del dominio que encapsulan los datos de flota, conductores, boletos, tarifas, rutas y programación de viajes.
• control (Negocio.java): Capa de lógica de negocio encargada de las transacciones CRUD, generación de correlativos y consultas SQL parametrizadas.
• util (MySQLConexion.java): Gestión de conexión JDBC con la base de datos MySQL (bdviajes).
• vista (formMenu, formUsuario, formChofer, formRegistroViaje, formPasajeros, formRutas, formViajesChofer, frmGraficoPasajerosSimple, frmGraficoRutasSimple): Interfaces gráficas desarrolladas en Java Swing para cada módulo operativo y de reportes.

Funcionalidades Destacadas

• Venta de Boletos y Facturación Automática (formRegistroViaje): Selección encadenada de Ruta, Fecha y Viaje desde la base de datos. Calcula el precio final según el tipo de pasajero (Adulto tarifa base, Estudiante 30% de descuento, Niño 40% de descuento) y método de pago (Efectivo y Transferencia sin recargo, Tarjeta con 9% de recargo). Genera automáticamente el número correlativo de boleto (BOLNRO a 6 dígitos) y emite el comprobante en pantalla.
• Gestión de Conductores con Validaciones (formChofer): Validación de formatos mediante Expresiones Regulares (Regex) para DNI, teléfono y correo electrónico, junto con normalización automática de fechas.
• Consultas Maestro-Detalle y Liquidación (formRutas y formPasajeros): Visualización interactiva de viajes por ruta, listado de pasajeros por unidad, cálculo de recaudación total por viaje y simulación de tarifas.
• Interfaz Fluida con Concurrencia (SwingWorker): Ejecución de consultas e inserciones a MySQL en hilos en segundo plano para evitar bloqueos en la interfaz gráfica.
• Analítica Visual y Reportes Gráficos: Consultas SQL agregadas (COUNT, SUM, GROUP BY) para visualizar pasajeros e ingresos por ruta, evolución por fechas, rendimiento mensual por chofer y disponibilidad de flota.
• Seguridad en Base de Datos: Uso estricto de PreparedStatement y try-with-resources para prevenir inyección SQL y asegurar el cierre óptimo de conexiones.

Tecnologías Utilizadas

• Lenguaje: Java (JDK)
• Interfaz Gráfica: Java Swing (JFrame, JTable, JMenuBar, SwingWorker)
• Base de Datos: MySQL (bdviajes.sql incluido en el repositorio) y Driver JDBC (mysql-connector-j)
• Gestor de Proyecto: Apache Maven (pom.xml)
• IDE: Apache NetBeans

Cómo ejecutar el proyecto en local

1. Importar la base de datos: Abre MySQL Workbench o phpMyAdmin y ejecuta el script bdviajes.sql ubicado en la raíz de este repositorio para crear el esquema bdviajes y sus tablas.
2. Clonar el repositorio: Ejecuta git clone https://github.com/carlosmato27/pryTurismo.git en tu terminal.
3. Verificar credenciales de conexión: Revisa el archivo src/main/java/util/MySQLConexion.java y ajusta el usuario (usr) o contraseña (psw) si difieren de tu configuración local de MySQL (root / root).
4. Compilar y ejecutar: Abre el proyecto en Apache NetBeans (Maven descargará las dependencias automáticamente) y ejecuta formMenu.java o PryTurismo.java.
