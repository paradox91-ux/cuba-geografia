# Cuba Geografía

Aplicación Android offline para aprender la división político-administrativa de Cuba mediante un mapa vectorial interactivo.

## Funciones

- Mapa político con las 15 provincias y el municipio especial Isla de la Juventud.
- Consulta de los municipios al tocar una provincia.
- Juego para localizar provincias en el mapa.
- Juego para identificar la provincia a la que pertenece un municipio.
- Datos geográficos empaquetados dentro de la APK: no se necesita conexión durante el uso.

## Datos geográficos

Los límites se obtienen de geoBoundaries (gbOpen), niveles ADM1 y ADM2. El flujo de compilación descarga los GeoJSON, determina la relación municipio-provincia mediante geometrías y genera el paquete local de datos. Ver [LICENSE-DATA.md](LICENSE-DATA.md) para atribución y licencia.

## Compilar

La compilación está automatizada en GitHub Actions. Cada push a `main` genera una APK de depuración como artefacto. Para publicar una versión en GitHub Releases, crear y subir un tag `v*` (por ejemplo, `v1.0.0`).

También se puede compilar con JDK 17, Gradle 8.9, Python 3.12 y Shapely:

```bash
pip install shapely
mkdir -p data-source
# Descargar ADM1 y ADM2 desde los enlaces indicados en .github/workflows/android.yml
python scripts/prepare_data.py
gradle assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`.
