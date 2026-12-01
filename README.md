# 🧠 CÓRTEX – Prototipo 1

**Rehabilitación cognitiva anti-IA.** App Android hecha con Kotlin y Jetpack Compose: un "gimnasio mental" para programadores que quieren recuperar la capacidad de resolver problemas sin ayuda de la IA.

## Cómo abrirla
1. Abre **Android Studio** (versión reciente, Koala o superior).
2. `File → Open…` y elige esta carpeta (`cortex-app`).
3. Espera a que termine el **Gradle Sync** (la primera vez descarga todo, necesita internet).
4. Elige un emulador o un móvil con depuración USB y pulsa ▶ **Run**.

> Si Android Studio pide un JDK, usa el 17 que trae incluido (`Settings → Build Tools → Gradle → Gradle JDK`).

## Pantallas
| Pantalla | Dónde |
|----------|-------|
| Inicio | Menú inferior |
| Entrenar (lista de problemas) | Menú inferior |
| Informe de autonomía | Menú inferior |
| Diagnóstico (formulario) | Botón en Inicio |
| Sala de Apagón | Al elegir un problema en Entrenar |
| Ajustes (preferencia: tema oscuro/claro) | Menú hamburguesa |
| Acerca de | Menú hamburguesa |
d
## Estructura
```
app/src/main/java/cortex/app/
  MainActivity.kt, CortexViewModel.kt
  modelo/   Modelos.kt, Logica.kt, Problemas.kt   (datos y reglas, sin Android)
  datos/    AjustesRepositorio.kt                 (DataStore: preferencias)
  ui/       Tema.kt, Navegacion.kt, pantallas/    (Compose)
app/src/test/        tests unitarios de la lógica
app/src/androidTest/ tests de interfaz
docs/                diseño, plan y pruebas manuales



## Alcance del prototipo
Solo datos locales: sin Firebase ni ejecución real de código (Judge0). El informe vive en memoria mientras la app está abierta; el tema, el nombre, el lenguaje y el nivel se guardan en el móvil.

*Diseñada explícitamente para volverse innecesaria. El éxito no es retenerte, es hacerte libre de la máquina.*
