import json
from pathlib import Path
from shapely.geometry import shape

root = Path(__file__).resolve().parents[1]
adm1 = json.loads((root / "data-source" / "adm1.geojson").read_text(encoding="utf-8"))
adm2 = json.loads((root / "data-source" / "adm2.geojson").read_text(encoding="utf-8"))

aliases = {"Pinar del Rio": "Pinar del Río", "Havana": "La Habana", "Isle of Youth": "Isla de la Juventud", "Camaguey": "Camagüey", "Sancti Spiritus": "Sancti Spíritus"}
province_shapes = []
for feature in adm1["features"]:
    name = feature["properties"].get("shapeName") or feature["properties"].get("shapeName_EN")
    province_shapes.append((aliases.get(name, name), shape(feature["geometry"])))

for feature in adm2["features"]:
    geom = shape(feature["geometry"])
    point = geom.representative_point()
    matches = [name for name, polygon in province_shapes if polygon.covers(point)]
    if not matches:
        matches = [name for name, polygon in province_shapes if polygon.intersects(geom)]
    if not matches:
        raise RuntimeError(f"No se pudo asignar provincia al municipio: {feature['properties']}")
    feature["properties"]["parentName"] = matches[0]
    raw = feature["properties"].get("shapeName") or feature["properties"].get("shapeName_EN") or "Sin nombre"
    feature["properties"]["displayName"] = aliases.get(raw, raw)

output = root / "app" / "src" / "main" / "assets" / "data"
output.mkdir(parents=True, exist_ok=True)
payload = {"provinces": adm1, "municipalities": adm2}
serialized = json.dumps(payload, ensure_ascii=False, separators=(",", ":"))
(output / "cuba.json").write_text(serialized, encoding="utf-8")
(output / "cuba.js").write_text("window.CUBA_DATA = " + serialized + ";", encoding="utf-8")
print(f"Preparadas {len(adm1['features'])} unidades provinciales y {len(adm2['features'])} municipios.")
