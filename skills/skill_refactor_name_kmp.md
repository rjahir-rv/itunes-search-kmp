# Skill: Renombrado y rebranding de proyectos Kotlin Multiplatform (KMP)

## Objetivo
Esta skill guía a un agente para renombrar un proyecto KMP/Compose Multiplatform de forma segura cuando cambia el nombre de producto, branding, paquete base, theme o identificadores visibles.

Está pensada para proyectos con una estructura similar a esta:
- módulo compartido `:kmp`
- app Android en `:androidApp`
- app iOS en `iosApp/`
- UI compartida con Compose Multiplatform
- recursos gestionados por Compose Resources (`Res`)

---

## Cuándo usar esta skill
Usa esta skill cuando el usuario pida alguno de estos cambios:
- renombrar la app
- cambiar branding de `OldName` a `NewName`
- migrar paquetes como `com.old.app` a `com.new.app`
- renombrar el theme principal
- actualizar `namespace`, `applicationId`, bundle id o nombre de producto iOS
- convertir el proyecto en template base para futuros proyectos

No la uses para cambios puramente visuales aislados si no hay rebranding estructural.

---

## Resultado esperado
Al terminar, el proyecto debe quedar consistente en estas capas:
1. nombre visible del producto
2. nombre del proyecto Gradle
3. paquetes Kotlin y carpetas físicas
4. namespaces y `applicationId`
5. theme principal
6. recursos Compose (`Res`) e imports asociados
7. configuración iOS (`PRODUCT_NAME`, bundle identifier, `.app`)
8. documentación técnica para futuras sesiones

---

## Mapa de superficies a renombrar

### 1) Branding visible
Revisar:
- `settings.gradle.kts` → `rootProject.name`
- `androidApp/src/main/AndroidManifest.xml` → `android:label`
- strings visibles en Compose (`Text("...")`)
- `iosApp/Configuration/Config.xcconfig` → `PRODUCT_NAME`
- `iosApp/iosApp.xcodeproj/project.pbxproj` → referencias a `*.app`

### 2) Paquetes y carpetas Kotlin
Revisar y alinear:
- `kmp/src/commonMain/kotlin/com/...`
- `kmp/src/iosMain/kotlin/com/...`
- `androidApp/src/main/kotlin/com/...`

Cuando se cambia el paquete:
- mover archivos físicamente
- actualizar `package ...`
- actualizar imports
- eliminar carpetas antiguas si ya no se usan

### 3) Configuración Android
Revisar:
- `androidApp/build.gradle.kts`
  - `namespace`
  - `applicationId`
- `kmp/build.gradle.kts`
  - `android { namespace = ... }`
- `androidApp/src/main/AndroidManifest.xml`
  - nombre de activity si depende del paquete

### 4) Configuración iOS
Revisar:
- `iosApp/Configuration/Config.xcconfig`
  - `PRODUCT_NAME`
  - `PRODUCT_BUNDLE_IDENTIFIER`
- `iosApp/iosApp.xcodeproj/project.pbxproj`
  - `OldName.app` → `NewName.app`
- `iosApp/iosApp/iOSApp.swift`
  - nombre del struct `App`
- `iosApp/iosApp/ContentView.swift`
  - asegurar que sigue resolviendo `MainViewController`

### 5) Shared UI / theme
Revisar:
- `kmp/src/commonMain/kotlin/.../App.kt`
- `kmp/src/commonMain/kotlin/.../ui/theme/Theme.kt`
- `kmp/src/commonMain/kotlin/.../screens/`

Recomendación:
- renombrar el theme a algo limpio como `PaletteTheme`
- si el usuario no quiere tocar `screens`, dejar wrapper temporal para compatibilidad

Ejemplo:
- `fun PaletteTheme(...)`
- wrapper legado opcional: ``fun `Old-Theme`(...) = PaletteTheme(...)``

### 6) Compose Resources
Este es uno de los puntos más delicados.

Revisar:
- imports tipo `some.package.generated.resources.Res`
- imports de drawables: `...generated.resources.ic_*`
- `kmp/build.gradle.kts`
  - `compose.resources { packageOfResClass = ... }`

Regla:
- si cambias paquetes/imports de `Res`, debes mantener sincronizado `packageOfResClass`
- si no quieres tocar `screens` aún, puedes fijar temporalmente el paquete viejo
- si ya migraste imports, actualiza `packageOfResClass` al paquete nuevo

Ejemplo seguro:
```kotlin
compose.resources {
    packageOfResClass = "palette.kmp.generated.resources"
}
```

---

## Orden recomendado de trabajo
Sigue este orden para minimizar roturas:

1. **Auditoría**
   - buscar `OldName`, `oldname`, `com.old`, `old.generated.resources`
   - ignorar directorios `build/`

2. **Branding base**
   - `rootProject.name`
   - `android:label`
   - `PRODUCT_NAME`
   - `.app` de iOS

3. **Paquetes y carpetas**
   - mover fuentes en `commonMain`, `iosMain` y `androidApp`
   - actualizar `package` e imports

4. **Namespaces e IDs**
   - `namespace`
   - `applicationId`
   - bundle id iOS

5. **Theme y shared entry points**
   - `App.kt`
   - `Theme.kt`
   - wrappers de compatibilidad si hace falta

6. **Compose resources**
   - `packageOfResClass`
   - imports de `Res`

7. **Limpieza**
   - eliminar carpetas fuente antiguas
   - revisar documentación

8. **Validación final**
   - compilar Android
   - compilar shared/JVM
   - revisar iOS config

---

## Checklist operativa para el agente

### Auditoría inicial
- [ ] Buscar `OldName`
- [ ] Buscar `oldname`
- [ ] Buscar `com.old`
- [ ] Buscar `old.generated.resources`
- [ ] Identificar theme actual
- [ ] Identificar paquete actual en Android, KMP e iOS

### Shared KMP
- [ ] Actualizar `package` en `App.kt`
- [ ] Actualizar `screens`
- [ ] Actualizar `components`
- [ ] Actualizar `ui/theme`
- [ ] Mover carpetas físicas al nuevo paquete
- [ ] Verificar imports cruzados

### Android
- [ ] Actualizar `namespace`
- [ ] Actualizar `applicationId`
- [ ] Mover `MainActivity.kt`
- [ ] Verificar `AndroidManifest.xml`
- [ ] Revisar nombre visible de la app

### iOS
- [ ] Actualizar `PRODUCT_NAME`
- [ ] Actualizar `PRODUCT_BUNDLE_IDENTIFIER`
- [ ] Actualizar referencias `*.app` en `project.pbxproj`
- [ ] Revisar `iOSApp.swift`
- [ ] Confirmar que `ContentView.swift` sigue compilando

### Compose resources
- [ ] Confirmar el paquete esperado de `Res`
- [ ] Ajustar `compose.resources.packageOfResClass`
- [ ] Actualizar imports de recursos
- [ ] Regenerar y recompilar

### Limpieza y documentación
- [ ] Eliminar carpetas antiguas ya migradas
- [ ] Actualizar `AGENTS.md` o guía interna
- [ ] Crear nota/skill reusable si el proyecto será template

---

## Riesgos frecuentes

### 1) Imports de `Res` rotos
Síntoma:
- `Unresolved reference: Res`
- `Unresolved reference: old.generated.resources`

Causa probable:
- cambió el nombre del proyecto o paquete, pero no `packageOfResClass`
- o se migró `packageOfResClass` sin migrar los imports

### 2) Carpetas físicas y `package` desalineados
Síntoma:
- el IDE resuelve raro los archivos
- aparecen imports rotos después del move

Causa probable:
- se cambió `package` pero no la ruta física
- o quedaron duplicados en `com/old/...` y `com/new/...`

### 3) Branding mixto
Síntoma:
- proyecto compila pero aún aparecen nombres viejos en UI o docs

Causa probable:
- se cambió solo configuración técnica
- o se dejó wrapper legado sin plan de limpieza

### 4) Falsos positivos en búsquedas
Síntoma:
- aún aparecen nombres viejos después del refactor

Causa probable:
- resultados dentro de `build/` o archivos generados

Regla:
- nunca usar `build/` como fuente de verdad
- usar los archivos fuente y luego recompilar

---

## Política para carpetas generadas
No editar manualmente:
- `build/`
- fuentes generadas por Compose resources
- manifests mergeados/intermedios

Siempre cambiar la configuración fuente y luego recompilar.

---

## Comandos recomendados de validación (Windows / PowerShell)
Ejecutar desde la raíz del proyecto.

### Validación mínima
```powershell
Set-Location "C:\ruta\al\proyecto"
.\gradlew.bat clean :androidApp:assembleDebug :kmp:jvmJar --no-daemon
```

### Validación shared completa
```powershell
Set-Location "C:\ruta\al\proyecto"
.\gradlew.bat :kmp:build --no-daemon
```

### Validación Android instalable
```powershell
Set-Location "C:\ruta\al\proyecto"
.\gradlew.bat :androidApp:installDebug --no-daemon
```

### Validación desktop/shared si aplica
```powershell
Set-Location "C:\ruta\al\proyecto"
.\gradlew.bat :kmp:jvmRun --no-daemon
```

### Validación iOS
- abrir `iosApp/iosApp.xcodeproj`
- compilar target iOS
- revisar nombre visible, bundle id y carga del framework `kmp`

---

## Patrón de ejecución recomendado para agentes
1. Leer primero configuración y estructura real del proyecto.
2. Hacer búsquedas globales del branding viejo.
3. Cambiar primero configuración base, luego paquetes, luego resources.
4. Si el usuario pide “no tocar screens”, dejar wrappers temporales.
5. Después de cada cambio importante, validar archivos editados.
6. Al final, ejecutar una compilación real.
7. Reportar por separado:
   - cambios estructurales
   - compatibilidades temporales
   - deuda pendiente de limpieza visual

---

## Plantilla de decisión rápida
Cuando el usuario pida rebranding, decidir explícitamente esto:

- Nombre visible nuevo: `NewName`
- Proyecto Gradle: `NewName`
- Shared package: `com.new.kmp`
- Android package: `com.new.app`
- Theme nuevo: `NewNameTheme`
- Resources package: `new.kmp.generated.resources`
- ¿Se conservan wrappers temporales? `sí/no`
- ¿Se tocan textos de UI? `sí/no`
- ¿Se migra iOS bundle id? `sí/no`

---

## Criterio de terminado
La tarea se considera completa cuando:
- no quedan referencias viejas en fuentes reales
- las carpetas físicas coinciden con los paquetes
- Android compila
- shared/JVM compila
- iOS quedó alineado en nombre/configuración
- la documentación reusable quedó actualizada

