1. Requerimientos Funcionales (RF)
Definen lo que el sistema debe hacer paso a paso:
 RF-01 — Autenticación de usuario: El sistema debe validar el usuario (Admin1) y la contraseña (Empresa1) en la ventana de inicio de sesión. Si alguno es incorrecto o está vacío, debe mostrar una alerta visual clara sin abrir la ventana principal.
  RF-02 — Navegación por pestañas: La ventana principal debe contar con tres pestañas ubicadas en la parte superior izquierda en este orden: quienes somos, solicitud de préstamo y cerrar sesión.
 RF-03 — Pestaña quienes somos: Debe mostrar la misión y la visión de ImpulsoYa Crédito Digital S.A.S., un botón o enlace para abrir el video corporativo en YouTube y los accesos/íconos a redes sociales.
 RF-04 — Captura de datos del solicitante: En la pestaña solicitud de préstamo, el sistema debe permitir ingresar el primer nombre, seleccionar la fecha de nacimiento mediante un calendario, indicar la profesión y capturar los últimos tres salarios en pesos colombianos (COP).
  RF-05 — Cálculo de promedio y evaluación crediticia: El sistema debe calcular el promedio de los tres salarios en COP y evaluarlo frente al umbral de $3.000.000 COP:
   Si el promedio es mayor a $3.000.000 COP, el resultado es Aprobado y se activa la alerta/celda verde parpadeante.
   Si el promedio es menor o igual a $3.000.000 COP, el resultado es Rechazado y se muestra en tono rojo o naranja.
 RF-06 — Almacenamiento en 4 vectores paralelos: Al guardar una solicitud válida, el sistema debe almacenar los datos en cuatro vectores paralelos sincronizados por el mismo índice (nombre, fecha de nacimiento, profesión y promedio salarial en COP) y reflejar el registro en la interfaz.
 RF-07 — Cierre de sesión: Al seleccionar la pestaña cerrar sesión, el sistema debe detener los procesos/temporizadores activos de la ventana principal, cerrarla de forma limpia y regresar a la ventana de inicio de sesión.
2. Requerimientos No Funcionales (RNF)
Definen las cualidades de operación, calidad y estructura del software:
 RNF-01 — Tiempo de respuesta: Las validaciones de credenciales, cálculos de promedio, cambios de pestaña y guardado de registros deben ejecutarse de manera inmediata (en menos de 1 segundo).
  RNF-02 — Validación de entradas y estabilidad: El sistema debe impedir que valores no numéricos, textos vacíos o salarios negativos en los campos de ingreso rompan la ejecución del programa, mostrando avisos comprensibles al usuario.
  RNF-03 — Mantenibilidad y organización del código: El proyecto debe estructurarse en paquetes separados (modelo, logica y vista) para facilitar su lectura, prueba y mantenimiento.
  RNF-04 — Portabilidad: La aplicación debe compilar y ejecutarse en entornos estándar de Java en escritorio sin requerir instalaciones externas complejas.
3. Requerimientos de Dominio (RD)
Reflejan las reglas del negocio y la naturaleza de la empresa:
  RD-01 — Operación 100 % digital: Toda la identidad, textos corporativos y flujos deben reflejar que ImpulsoYa Crédito Digital S.A.S. opera de forma 100 % digital, sin filas ni oficinas físicas.
 RD-02 — Moneda local y umbral salarial: Los ingresos y promedios de los solicitantes se manejan en pesos colombianos (COP), tomando $3.000.000 COP como valor de corte para la evaluación automática del estudio crediticio.
  RD-03 — Sincronía de datos por solicitante: Cada posición (índice) en los cuatro vectores paralelos pertenece a un único solicitante, garantizando que su nombre, fecha de nacimiento, profesión y promedio no se desfasen.
4. Requerimientos de Interfaz (RI)
Definen el aspecto visual, la distribución y la respuesta gráfica de las pantallas:
 RI-01 — Identidad visual corporativa: Aplicar los colores institucionales de ImpulsoYa Crédito Digital S.A.S. —verde bosque (#145A32), dorado/ámbar (#D4AC0D), blanco (#FFFFFF) y gris perla (#F8F9F9)—, junto con los dos logotipos y el eslogan "Tu impulso financiero, sin filas ni oficinas físicas."
 RI-02 — Distribución y jerarquía de ventanas: Mantener un diseño limpio y ordenado en la ventana de inicio de sesión y en la ventana principal con las tres pestañas alineadas arriba a la izquierda.
  RI-03 — Estados visuales y retroalimentación: Incluir efecto hover al pasar el cursor sobre los botones principales, alerta visual visible cuando fallan las credenciales y parpadeo verde en la celda/indicador cuando el promedio supera $3.000.000 COP.
