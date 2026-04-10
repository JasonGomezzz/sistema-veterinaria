# 🐾 Sistema de Veterinaria — PetCare
**Curso:** Programación en Móviles | **Sección D**  
**Lenguaje:** Kotlin | **IDE:** IntelliJ IDEA

---

## ¿Qué hace este sistema?
Registra mascotas (perros y gatos) asociadas a un dueño
y calcula el costo de su consulta veterinaria.

---

## Arquitectura del sistema

### Interfaz: `Tratable`
Es un **contrato**. Cualquier clase que la implemente
está obligada a definir tres métodos:
- `diagnosticar()` → genera el diagnóstico del animal
- `calcularCostoConsulta()` → retorna el costo en soles
- `mostrarFicha()` → imprime todos los datos del animal

Esto garantiza que toda mascota, sin importar su tipo,
sepa atenderse en la clínica.

### Clase Abstracta: `Mascota`
No se puede instanciar directamente porque en la vida real
no llega "una mascota genérica" a la clínica; llega un
perro o un gato específico.

- **Atributos comunes:** `_nombre`, `_edad`, `_peso`
- **Método abstracto:** `emitirSonido()` — cada subclase
  lo define a su manera (Guau / Miau)
- Implementa la interfaz `Tratable`, heredando el contrato
  a todas sus subclases

### Subclase: `Perro`
- Atributo propio: `_raza`
- Fórmula de costo: `80.0 + peso × 2.5`
- Sobreescribe (`override`) `emitirSonido()`,
  `diagnosticar()` y `mostrarFicha()`

### Subclase: `Gato`
- Atributo propio: `_esIndoor` (Boolean)
- Fórmula de costo: `65.0 + peso × 2.0`
- El diagnóstico cambia según si es indoor o outdoor

### Clase: `Duenio` — Composición + Polimorfismo
Un `Duenio` **tiene** una lista de mascotas (`MutableList<Mascota>`).
Esto es **composición**.

El polimorfismo ocurre en `listarMascotas()`:
```kotlin
for (mascota in _mascotas) {
    mascota.mostrarFicha() // ¿Perro o Gato? Kotlin lo decide en ejecución
}
```
La lista es de tipo `Mascota` pero puede contener `Perro`
o `Gato`. Kotlin resuelve en tiempo de ejecución qué
versión de `mostrarFicha()` llamar.

---

## Conceptos POO aplicados

| Concepto | Dónde se aplica |
|---|---|   
| Encapsulamiento | Atributos privados con prefijo `_`, acceso por getters |
| Interfaz | `Tratable` define el contrato de atención |
| Clase abstracta | `Mascota` no se instancia directamente |
| Herencia | `Perro` y `Gato` heredan de `Mascota` |
| Polimorfismo | `List<Mascota>` llama métodos distintos según el tipo real |
| Composición | `Duenio` contiene una lista de `Mascota` |

---
      
## Salida esperada en consola
