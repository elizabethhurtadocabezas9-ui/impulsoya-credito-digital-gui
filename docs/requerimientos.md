1. Requerimientos Funcionales (RF)
Aquí se describe lo que el sistema hace en el día a día cuando alguien lo usa:
  RF-01 — Inicio de sesión y control de acceso: Al abrir la aplicación, el sistema debe revisar que el usuario sea Admin1 y la contraseña Empresa1. Si algún campo está vacío o los datos no coinciden, debe mostrar una alerta visual clara en pantalla y mantener al usuario en el login sin abrir la ventana principal.
  RF-02 — Navegación con tres pestañas: Una vez adentro, la ventana principal debe mostrar tres pestañas alineadas arriba a la izquierda, en este orden exacto: quienes somos, solicitud de préstamo y cerrar sesión.
  RF-03 — Pestaña quienes somos: Debe presentar la misión y la visión de ImpulsoYa Crédito Digital S.A.S., además de un botón o enlace para abrir el video corporativo en YouTube y los accesos a redes sociales.
  RF-04 — Registro de datos del solicitante: En solicitud de préstamo, la persona debe poder escribir su primer nombre, elegir su fecha de nacimiento en un calendario, indicar su profesión y registrar los valores de sus últimos tres salarios en pesos colombianos (COP).
  RF-05 — Cálculo del promedio y decisión crediticia: Con los tres salarios ingresados, el sistema calcula su promedio en COP y lo compara con el límite de $3.000.000 COP:
    Si el promedio supera los $3.000.000 COP, el préstamo queda Aprobado y se activa una alerta o celda verde parpadeante.
    Si el promedio es igual o menor a $3.000.000 COP, el préstamo queda Rechazado y el resultado se muestra en rojo o naranja.
  RF-06 — Guardado en 4 vectores paralelos: Cuando se guarda una solicitud válida, el sistema registra los datos en cuatro vectores paralelos alineados por el mismo índice (nombre, fecha de nacimiento, profesión y promedio salarial en COP) y muestra la información guardada en la pantalla.
 RF-07 — Cierre de sesión limpio: Al elegir la pestaña cerrar sesión, el sistema debe detener los procesos o temporizadores activos de la ventana principal, cerrarla sin dejar residuos y volver a la ventana de inicio de sesión.

2. Requerimientos No Funcionales (RNF)
Aquí se recoge cómo debe comportarse la aplicación por dentro para que sea confiable y fácil de trabajar:
  RNF-01 — Rapidez en la respuesta: Validar credenciales, calcular promedios, cambiar de pestaña o guardar registros debe ocurrir al instante (en menos de 1 segundo) para que la experiencia no se sienta pesada.
  RNF-02 — Manejo seguro de errores al digitar: Si alguien escribe letras donde van salarios, deja campos en blanco o ingresa montos negativos, el programa no debe caerse; debe avisar de forma clara qué corregir.
  RNF-03 — Código ordenado por capas: El proyecto debe dividirse en paquetes (modelo, logica y vista) para que sea sencillo leerlo, probarlo y hacer ajustes sin revolver todo en un mismo lugar.
  RNF-04 — Ejecución en equipos estándar: La aplicación debe poder compilarse y correrse en entornos normales de Java de escritorio sin depender de herramientas externas complicadas.

3. Requerimientos de Dominio (RD)
Aquí se reflejan las reglas propias del negocio y la forma de operar de la empresa:
  RD-01 — Empresa 100 % digital: Todos los mensajes, textos institucionales y recorridos dentro del sistema deben ser coherentes con que ImpulsoYa Crédito Digital S.A.S. funciona sin oficinas físicas ni filas presenciales.
  RD-02 — Evaluación en pesos colombianos (COP): Los salarios y promedios se trabajan en pesos colombianos (COP), tomando $3.000.000 COP como referencia para decidir automáticamente el estudio de crédito.
  RD-03 — Correspondencia exacta por índice: Cada posición en los cuatro vectores paralelos representa a un mismo solicitante, asegurando que su nombre, fecha de nacimiento, profesión y promedio siempre correspondan a la misma persona.

4. Requerimientos de Interfaz (RI)
Aquí se define cómo se ve la aplicación y qué señales visuales recibe quien la utiliza:
  RI-01 — Estilo visual de la marca: Respetar los colores de ImpulsoYa Crédito Digital S.A.S. —verde  (#145A32), dorado (#D4AC0D), blanco (#FFFFFF) y gris  (#F8F9F9)—, junto con los dos logos y el eslogan "Tu impulso financiero, sin filas ni oficinas físicas."
  RI-02 — Orden visual de las ventanas: Mantener pantallas limpias, legibles y bien distribuidas, con las tres pestañas ubicadas arriba a la izquierda en la ventana principal.
  RI-03 — Señales visuales en pantalla: Dar respuesta visual al pasar el mouse por los botones principales (efecto hover), mostrar una alerta visible si el login falla y hacer parpadear en verde la celda o indicador cuando el promedio supera los $3.000.000 COP.
