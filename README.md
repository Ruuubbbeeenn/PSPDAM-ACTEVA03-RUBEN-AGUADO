PSP-DAM-ACTEVA03B

Ejercicio: Cocina concurrente (Java y Python)

Descripción:
Simula varios cocineros (hilos) procesando pedidos desde una lista compartida.
Cada pedido se registra en `log_pedidos.txt` y se muestra en consola.

Estructura:
- java/: proyecto Java simple con clases `Pedido`, `Cocinero`, `Cocina`.
- python/: script `cocina.py` con implementaciones `Pedido`, `Cocinero`, `Cocina`.

Requisitos:
- Al menos 3 cocineros y 6 pedidos.
- Uso de `synchronized` (Java) y `Lock` (Python) para sincronización.
- Archivo de registro `log_pedidos.txt` con todas las operaciones.

Cómo ejecutar (Windows PowerShell):

Java:
1. Abrir PowerShell en `java/`.
2. Compilar: javac -d out src\*.java
3. Ejecutar: java -cp out Cocina

Python:
1. Abrir PowerShell en `python/`.
2. Ejecutar: python .\cocina.py

Nota: Ambos programas crearán/añadirán a `log_pedidos.txt` en su carpeta respectiva.
