# Juego de Dados en Java 🎲

Este proyecto es un juego de dados para dos jugadores, desarrollado en Java. Los jugadores lanzan dos dados por ronda, acumulan puntos y compiten para ver quién gana más rondas.

## 📝 Características

- Juego para dos jugadores.
- Cada jugador lanza dos dados por ronda.
- Se registra el total de puntos y la cantidad de rondas ganadas.
- Se puede decidir continuar jugando o terminar después de cada ronda.
- Al final, se muestra un resumen completo y el ganador del juego.

### ⚙️ Estructura del proyecto
```
src/
├── Game.java     // Clase principal que controla la lógica del juego
├── Player.java   // Clase que representa a cada jugador
└── Main.java     // Clase para iniciar el juego
```


## ▶️ Cómo jugar

- Ejecuta la clase Main. 
- Ingresa los nombres de los jugadores. 
- Cada jugador lanzará sus dados automáticamente en cada ronda. 
- Después de cada ronda, se preguntará si deseas continuar:
  - Ingresa S para seguir jugando. 
  - Ingresa N para terminar el juego.
- Al finalizar, se mostrará el resumen de rondas y puntos, y se anunciará el ganador del juego.

## 🛠 Tecnologías

- Java 8+ 
- Programación orientada a objetos 
- Uso de Scanner para entradas del usuario

## 💡 Notas

- El juego utiliza switch y validación de entradas para asegurar que solo se acepte "S" o "N". 
- Se pueden agregar mejoras como:
  - Mostrar marcador después de cada ronda. 
  - Permitir más de dos jugadores. 
  - Ajustar cantidad de dados o número de caras.