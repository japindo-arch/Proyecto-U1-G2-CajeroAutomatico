# 🏧 Cajero Automático Simplificado

Sistema de escritorio en **Java (NetBeans + Maven)** con arquitectura **Modelo–Vista–Controlador**. Cada operación del cajero plantea un problema de **teoría combinatoria** o de **probabilidad discreta** y lo resuelve en pantalla, paso a paso.

| | |
|---|---|
| **Universidad** | Universidad de las Fuerzas Armadas ESPE – Sede Santo Domingo |
| **Departamento** | Ciencias de la Computación – DCCOSS |
| **Asignatura** | Modelos Discretos de la Ingeniería |
| **Proyecto** | Proyecto ABP mejorado – Unidad 2: Combinatoria y probabilidad discreta |
| **Grupo** | Grupo 2 – Pérez Derlys, Pindo Alejandro |
| **NRC** | 32798 – 3trc ITIN |
| **Docente** | Ing. Javier Cevallos |
| **Periodo** | Septiembre 2026 – Febrero 2027 |

> La versión de la Unidad 1 se conserva en el historial: [ver el código de la Unidad 1](https://github.com/japindo-arch/Proyecto-U1-G2-CajeroAutomatico/tree/c6ce468).

---

## 📌 Problema que resuelve

Muchas personas no tapan el teclado o usan claves fáciles porque nadie les muestra, con números, cuánto aumenta el riesgo.

| Situación | Probabilidad de adivinar el PIN en 3 intentos |
|---|---|
| El ladrón no vio nada | 3/10000 = **0.03 %** |
| El ladrón vio las 4 teclas (distintas), pero no el orden | 3/24 = **12.50 %** |

**Solución:** un cajero que calcula el riesgo, explica cada resultado en cinco pasos y lo comprueba con una simulación.

---

## 🔄 Mejora frente a la Unidad 1

| Antes (Unidad 1) | Después (Unidad 2) |
|---|---|
| ![Retiro en la Unidad 1](capturas/c06_retiro_aprobado.png) | ![Retiro en la Unidad 2](capturas/u2_retiro.png) |

| Aspecto | Antes | Después | Por qué es más útil |
|---|---|---|---|
| **Ingreso** | Bloqueaba al tercer PIN incorrecto | Además muestra la probabilidad de acertar en cada intento | Explica por qué existe el bloqueo |
| **Seguridad del PIN** | No existía | Cinco ejercicios y una simulación de 100 000 robos | Muestra el riesgo de no tapar el teclado |
| **Retiro** | Solo descontaba el saldo | Indica los billetes y en cuántos órdenes pueden salir | Se parece más a un cajero real |
| **Depósito** | Solo aumentaba el saldo | Entrega un comprobante y analiza su probabilidad | El usuario recibe un número de comprobante |
| **Movimientos** | Lista y condiciones lógicas | Probabilidad de rechazo con los datos de la sesión | Permite ver qué tan seguido falla una operación |
| **Interfaz** | Formularios simples | Teclado en pantalla y montos rápidos | Es más fácil de usar |

---

## 📊 Avance por módulo

| Módulo | Qué hace | Peso | Avance | Evidencia |
|---|---|:-:|:-:|---|
| Ingreso y bloqueo | Valida cuenta y PIN, y bloquea al tercer error | 15 % | 100 % | Demostración en vivo |
| Menú e interfaz | Conecta las ventanas y muestra el saldo | 5 % | 100 % | Demostración en vivo |
| Retiro | Valida el monto, entrega billetes y cuenta sus órdenes | 15 % | 100 % | Demostración en vivo |
| Depósito | Valida el monto y genera el comprobante | 10 % | 100 % | Demostración en vivo |
| Movimientos | Guarda el historial de la sesión y calcula probabilidades | 15 % | 100 % | Demostración en vivo |
| Seguridad del PIN | Resuelve cinco ejercicios y simula 100 000 robos | 20 % | 100 % | Demostración en vivo |
| Base de datos | Conservará cuentas y movimientos al cerrar | 10 % | 0 % | Pendiente |
| Cifrado del PIN | Protegerá las claves guardadas | 5 % | 0 % | Pendiente |
| PIN de 6 dígitos | Permitirá claves más largas | 5 % | 0 % | Pendiente |
| **Total ponderado** | | **100 %** | **80 %** | Meta: 70 % o más |

---

## 🧮 Temas aplicados

Las fórmulas están en `Model/Formulas.java` y las resoluciones en `Model/Ejercicio.java`.

| Tema | Fórmula | En el cajero | Resultado |
|---|---|---|---|
| Variación con repetición | VR(n,k) = nᵏ | PIN de 4 dígitos | 10 000 |
| Variación ordinaria | V(n,k) = n! / (n − k)! | PIN sin repetir dígitos | 5040 |
| Combinación ordinaria | C(n,k) = n! / (k! · (n − k)!) | Grupos de 4 teclas | 210 |
| Permutación ordinaria | P(n) = n! | Orden de 4 teclas vistas | 24 |
| Permutación con repetición | PR = n! / (n₁! · n₂! · …) | Orden de los billetes de $120 | 3 |
| Regla de Laplace | P(A) = n(A) / n(Ω) | Adivinar el PIN en 3 intentos | 0.03 % |
| Complemento | P(Aᶜ) = 1 − P(A) | No adivinar el PIN | 99.97 % |
| Regla del producto | 9999/10000 · 9998/9999 · 9997/9998 | Fallar los 3 intentos | 9997/10000 |
| Unión de eventos | P(T ∪ R) = P(T) + P(R) − P(T ∩ R) | Movimiento que es retiro o rechazado | Depende del historial |

**Cómo se elige la fórmula de conteo:**
- ¿Importa el orden? **No** → combinación.
- **Sí**, y se usan todos → permutación.
- **Sí**, y se usa solo una parte → variación. Si además se repiten → variación con repetición.

---

## 🏗️ Arquitectura MVC

```
src/main/java
├── com/mycompany/cajeroautomatico/CajeroAutomatico.java   ← main
├── Model/
│   ├── Cuenta.java        datos de la cuenta, PIN, intentos y bloqueo
│   ├── Movimiento.java    registro de cada operación
│   ├── Cajero.java        reglas de ingreso, retiro y depósito
│   ├── Formulas.java      combinatoria, probabilidad y simulación
│   └── Ejercicio.java     resolución en cinco pasos
├── View/                  JFrame Form (NetBeans GUI Builder)
│   ├── VistaLogin    ├── VistaMenu         ├── VistaRetiro
│   ├── VistaDeposito ├── VistaMovimientos  ├── VistaSeguridad
│   └── BotonCajero y Estilo (apariencia)
└── Controller/            un controlador por ventana y Teclado
```

---

## ▶️ Cómo ejecutar

**Requisitos:** JDK 17 o superior y Apache NetBeans (con soporte Maven).

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/japindo-arch/Proyecto-U1-G2-CajeroAutomatico.git
   ```
2. En NetBeans: **File → Open Project** y elegir la carpeta del repositorio.
3. Clic derecho en el proyecto → **Clean and Build** → **Run**.
4. Ingresar con una cuenta de prueba:

| Cuenta | PIN | Titular | Saldo inicial |
|---|---|---|---|
| 1001 | 1234 | Juan Pérez | $850.00 |
| 1002 | 4321 | María López | $2300.00 |

> Los datos se cargan en memoria: al cerrar el programa, todo vuelve a su estado inicial.

---

## 🧪 Casos de prueba

| Prueba | Entrada | Resultado |
|---|---|---|
| Cuenta inexistente | 000 / 1234 | Rechazado |
| PIN incorrecto ×3 | 1002 / 1111, 2222, 3333 | Cuenta bloqueada |
| Ingreso correcto | 1001 / 1234 | Abre el menú |
| Retiro válido | 120 | Aprobado, saldo $730.00 |
| Retiro no múltiplo de 10 | 125 | Rechazado |
| Retiro excesivo | 600 | Rechazado: máximo $500.00 |
| Entrada no numérica | abc | Rechazado |
| Depósito válido | 200 | Aprobado |
| Depósito excesivo | 6000 | Rechazado: máximo $5000.00 |

---

## 🖼️ Capturas

| Ingreso | Menú |
|---|---|
| ![Ingreso](capturas/u2_ingreso.png) | ![Menú](capturas/u2_menu.png) |
| **Depósito** | **Movimientos** |
| ![Depósito](capturas/u2_deposito.png) | ![Movimientos](capturas/u2_movimientos.png) |
| **Seguridad del PIN** | **Simulación** |
| ![PIN sin repetir dígitos](capturas/u2_seguridad.png) | ![Simulación](capturas/u2_simulacion.png) |

---

## 📚 Referencias

- Epp, S. S. (2012). *Matemáticas discretas con aplicaciones* (4.ª ed.). Cengage Learning.
- Grimaldi, R. P. (1998). *Matemáticas discreta y combinatoria: Una introducción con aplicaciones* (3.ª ed.). Addison-Wesley Iberoamericana.
- Johnsonbaugh, R. (2005). *Matemáticas discretas* (6.ª ed.). Pearson Educación.
- Krasner, G. E. y Pope, S. T. (1988). A cookbook for using the model-view-controller user interface paradigm in Smalltalk-80. *Journal of Object-Oriented Programming, 1*(3), 26–49.
- Rosen, K. H. (2019). *Discrete mathematics and its applications* (8.ª ed.). McGraw-Hill Education.
