# Cek versi plugin di libs.versions.toml; jika tidak ada di repositori Maven, ganti dengan versi rilis terbaru.
import re, urllib.request, xml.etree.ElementTree as ET
TOML = "gradle/libs.versions.toml"
checks = {
    "agp": "https://dl.google.com/dl/android/maven2/com/android/tools/build/gradle/maven-metadata.xml",
    "kotlin": "https://repo1.maven.org/maven2/org/jetbrains/kotlin/kotlin-gradle-plugin/maven-metadata.xml",
    "googleDevtoolsKsp": "https://repo1.maven.org/maven2/com/google/devtools/ksp/symbol-processing-gradle-plugin/maven-metadata.xml",
    "secretsGradlePlugin": "https://plugins.gradle.org/m2/com/google/android/libraries/mapsplatform/secrets-gradle-plugin/com.google.android.libraries.mapsplatform.secrets-gradle-plugin.gradle.plugin/maven-metadata.xml",
    "googleServices": "https://dl.google.com/dl/android/maven2/com/google/gms/google-services/maven-metadata.xml",
    "roomRuntime": "https://dl.google.com/dl/android/maven2/androidx/room/room-runtime/maven-metadata.xml",
}
stable = re.compile(r"^\d+(\.\d+)+$")
def key(v): return [int(x) for x in v.split(".")]
s = open(TOML).read()
for name, url in checks.items():
    cur = re.search(rf'^{name} = "([^"]+)"', s, re.M).group(1)
    try:
        vers = [v.text for v in ET.fromstring(urllib.request.urlopen(url, timeout=60).read()).iter("version")]
    except Exception as e:
        print(f"{name}: {cur} (tidak bisa dicek: {e})"); continue
    ok = cur in vers
    rel = sorted([v for v in vers if stable.match(v)], key=key)
    print(f"{name}: {cur} {'OK' if ok else 'TIDAK ADA'} | terbaru stabil: {rel[-1] if rel else '?'}")
    if not ok and rel:
        s = re.sub(rf'^{name} = "[^"]+"', f'{name} = "{rel[-1]}"', s, flags=re.M)
        if name == "roomRuntime":
            s = re.sub(r'^(roomKtx|roomCompiler) = "[^"]+"', lambda m: f'{m.group(1)} = "{rel[-1]}"', s, flags=re.M)
open(TOML, "w").write(s)
