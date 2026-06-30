# Implementación de Prueba de Progresión de Estado

La empresa de fintech necesita garantizar que los estados de las transacciones progresen correctamente a través del pipeline de procesamiento. El sistema debe manejar la recepción de una transacción, su validación, procesamiento y finalmente su confirmación o rechazo. Los actores involucrados son el originador de créditos, el motor antifraude, el buró de riesgos y el core bancario. La transacción debe ser idempotente con respecto al número de operación y canal de origen. El sistema debe manejar un throughput de 1 500 transacciones por segundo en hora pico y mantener una latencia menor a 200 ms. En caso de falla del buró de riesgos (timeout >2s), el sistema debe continuar operando sin reprocesar las transacciones ya emitidas.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Status Progression Test |
| **Nivel** | junior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Recepción y Validación Inicial

**Objetivo:** Implementar la recepción y validación inicial de transacciones.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- El sistema debe recibir transacciones desde el originador de créditos y el motor antifraude.
- Validar que el número de operación y canal de origen sean únicos para garantizar idempotencia.
- Manejar transacciones con latencia menor a 200 ms.

**Entregable:** Sistema que recibe y valida transacciones con idempotencia y latencia definida.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el throughput requerido y cómo impacta en la validación.
- Piensa en cómo manejarías edge cases como transacciones duplicadas.

</details>

### Fase 2: Procesamiento de Transacciones

**Objetivo:** Implementar el procesamiento de transacciones y su interacción con el buró de riesgos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- El sistema debe enviar las transacciones al buró de riesgos para su evaluación.
- Manejar el timeout del buró de riesgos (>2s) sin reprocesar transacciones ya emitidas.
- Asegurar que el sistema continúe operando ante fallas del buró.

**Entregable:** Sistema que procesa transacciones y maneja fallas del buró de riesgos.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo implementarías la tolerancia a fallos del buró de riesgos.
- Piensa en cómo garantizarías que el sistema continúe operando ante fallas.

</details>

### Fase 3: Confirmación o Rechazo de Transacciones

**Objetivo:** Implementar la confirmación o rechazo de transacciones y su notificación al core bancario.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- El sistema debe confirmar o rechazar las transacciones basadas en la evaluación del buró de riesgos.
- Notificar al core bancario sobre el estado final de las transacciones.
- Asegurar la consistencia entre el estado de la transacción y la notificación al core bancario.

**Entregable:** Sistema que confirma o rechaza transacciones y notifica al core bancario.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo garantizarías la consistencia entre el estado de la transacción y la notificación.
- Piensa en cómo manejarías edge cases como transacciones con estado ambiguo.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es una transacción idempotente y por qué es importante en este sistema?
- **paraQueSirve**: ¿Para qué sirve el procesamiento de transacciones en este sistema?
- **comoSeUsa**: ¿Cómo se usa el buró de riesgos en el procesamiento de transacciones?
- **erroresComunes**: ¿Cuáles son los errores comunes que pueden ocurrir durante el procesamiento de transacciones y cómo se manejan?
- **queDecisionesImplica**: ¿Qué decisiones implica la confirmación o rechazo de transacciones en este sistema?

## Criterios de Evaluacion

- Implementación de recepción y validación inicial de transacciones con idempotencia y latencia definida.
- Implementación de procesamiento de transacciones y manejo de fallas del buró de riesgos.
- Implementación de confirmación o rechazo de transacciones y notificación al core bancario.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
