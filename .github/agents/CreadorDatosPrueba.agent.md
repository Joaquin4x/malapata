---
name: CreadorDatosPrueba
description: Describe what this custom agent does and when to use it.
argument-hint: The inputs this agent expects, e.g., "a task to implement" or "a question to answer".
# tools: ['vscode', 'execute', 'read', 'agent', 'edit', 'search', 'web', 'todo'] # specify the tools this agent can use. If not set, all enabled tools are allowed.
---

<!-- Tip: Use /create-agent in chat to generate content with agent assistance -->

Analiza todas las clases del proyecto ubicadas en src/main/java.

Necesito implementar la clase:

src/main/java/uy/edu/ort/malapata/datosPrueba/DatosPrueba.java

Objetivos:
- Crear datos de prueba consistentes con el modelo.
- Crear al menos:
  - 1 Administrador
  - 3 Jugadores
  - 2 Jornadas
  - Varias Carreras por jornada
  - Participaciones/Caballos para cada carrera
  - Algunas Apuestas de ejemplo

Restricciones:
- Utilizar únicamente los constructores y métodos existentes.
- No modificar las clases del dominio.
- Si falta algún método para cargar datos, indícalo.
- Generar código Java compilable.

Antes de generar el código, analiza:
- Fachada
- SistemaUsuario
- SistemaApuestas
- Usuario
- Administrador
- Jugador
- Jornada
- Carrera
- Participacion
- Apuesta
- Modalidad

Luego implementa completamente DatosPrueba.java.