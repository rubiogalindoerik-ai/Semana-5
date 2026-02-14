# Ejercicios Prácticos - POO Intermedia

Estos ejercicios te permitirán practicar los conceptos de Programación Orientada a
Objetos: constructores, encapsulación, relaciones entre clases y flujos de
llamadas
---

## Ejercicio 1: Sistema de Gestión de Veterinaria

### Enunciado del Problema

Una veterinaria necesita un programa para gestionar las mascotas que atienden, los
servicios que ofrecen y los veterinarios que trabajan ahí. La información que se
registra es la siguiente:
**Mascotas:** Nombre, especie (perro, gato, etc.), edad y peso. Cada mascota tiene
un dueño asociado.
**Dueños:** Nombre, RFC y teléfono. Un dueño puede tener varias mascotas.
**Veterinarios:** Nombre, número de empleado, especialidad y años de experiencia.
**Servicios:** Nombre del servicio, precio y duración en minutos.
**Consultas:** Cada consulta es realizada por un veterinario a una mascota,
utilizando un servicio específico. Cada consulta tiene una fecha y un costo total.

### Requisitos del Ejercicio

1. **Modela las clases** necesarias con sus atributos y relaciones:

- Una Mascota **pertenece a** un Dueño (asociación)
- Un Veterinario **realiza** Consultas (asociación)
- Una Mascota **recibe** Consultas (asociación)
- Una Consulta **incluye** un Servicio (dependencia)

1. **Identifica el tipo de relación** entre cada par de clases y justifícalo.
2. **Crea el diagrama de secuencia** que muestre cómo se crea una consulta.
3. **Implementa las clases** en Java con:

- Constructor por defecto
- Constructor con parámetros
- Constructor de copia
- Getters y setters
- Métodos funcionales necesarios

1. **Crea un programa** donde se demuestre la creación de objetos.
**Codigo**

```java
import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

class Owner {
  private String name;
  private String rfc;
  private String cellphone;

  public Owner() {
  }

  public Owner(String name, String rfc, String cellphone) {
    this.name = name;
    this.rfc = rfc;
    this.cellphone = cellphone;
  }

  public Owner(Owner d) {
    this.name = d.name;
    this.rfc = d.rfc;
    this.cellphone = d.cellphone;
  }

  public String getName() {
    return name;
  }

  public String getRfc() {
    return rfc;
  }

  public String getCellphone() {
    return cellphone;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setRfc(String rfc) {
    this.rfc = rfc;
  }

  public void setCellphone(String cellphone) {
    this.cellphone = cellphone;
  }
}

class Pet {
  private String name;
  private String spiece;
  private int age;
  private double weight;
  private Owner owner;

  public Pet() {
  }

  public Pet(String name, String spiece, int age, double weight, Owner owner) {
    this.name = name;
    this.spiece = spiece;
    this.age = age;
    this.weight = weight;
    this.owner = owner;
  }

  public Pet(Pet m) {
    this.name = m.name;
    this.spiece = m.spiece;
    this.age = m.age;
    this.weight = m.weight;
    this.owner = new Owner(m.owner);
  }

  public String getName() {
    return name;
  }

  public String getSpiece() {
    return spiece;
  }

  public int getAge() {
    return age;
  }

  public double getWeight() {
    return weight;
  }

  public Owner getOwner() {
    return owner;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setSpiece(String spiece) {
    this.spiece = spiece;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public void setWeight(double weight) {
    this.weight = weight;
  }

  public void setOwner(Owner owner) {
    this.owner = owner;
  }
}

class Vet {
  private String name;
  private String employeNum;
  private String speciality;
  private int expYears;

  public Vet() {
  }

  public Vet(String name, String employeNum, String speciality, int expYears) {
    this.name = name;
    this.employeNum = employeNum;
    this.speciality = speciality;
    this.expYears = expYears;
  }

  public Vet(Vet v) {
    this.name = v.name;
    this.employeNum = v.employeNum;
    this.speciality = v.speciality;
    this.expYears = v.expYears;
  }

  public String getName() {
    return name;
  }

  public String getEmployeNum() {
    return employeNum;
  }

  public String getSpeciality() {
    return speciality;
  }

  public int getExpYears() {
    return expYears;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setEmployeNum(String employeNum) {
    this.employeNum = employeNum;
  }

  public void setSpeciality(String speciality) {
    this.speciality = speciality;
  }

  public void setExpYears(int expYears) {
    this.expYears = expYears;
  }
}

class Service {
  private String name;
  private double price;
  private int minLong;

  public Service() {
  }

  public Service(String name, double price, int minLong) {
    this.name = name;
    this.price = price;
    this.minLong = minLong;
  }

  public Service(Service s) {
    this.name = s.name;
    this.price = s.price;
    this.minLong = s.minLong;
  }

  public String getName() {
    return name;
  }

  public double getPrice() {
    return price;
  }

  public int getMinLong() {
    return minLong;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public void setMinLong(int minLong) {
    this.minLong = minLong;
  }
}

class Appointment {
  private String date;
  private Pet pet;
  private Vet vet;
  private Service service;
  private double totalCost;

  public Appointment() {
  }

  public Appointment(String date, Pet pet, Vet vet, Service service) {
    this.date = date;
    this.pet = pet;
    this.vet = vet;
    this.service = service;
    this.totalCost = service.getPrice();
  }

  public Appointment(Appointment a) {
    this.date = a.date;
    this.pet = new Pet(a.pet);
    this.vet = new Vet(a.vet);
    this.service = new Service(a.service);
    this.totalCost = a.totalCost;
  }

  public String getDate() {
    return date;
  }

  public Pet getPet() {
    return pet;
  }

  public Vet getVet() {
    return vet;
  }

  public Service getService() {
    return service;
  }

  public double getTotalCost() {
    return totalCost;
  }

  public void setDate(String date) {
    this.date = date;
  }

  public void setPet(Pet pet) {
    this.pet = pet;
  }

  public void setVet(Vet vet) {
    this.vet = vet;
  }

  public void setService(Service service) {
    this.service = service;
    this.totalCost = service.getPrice();
  }
}

public class Ejercicio1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Vet vet = new Vet("Dra. García", "EMP001", "Medicina General", 5);
    Service service = new Service("Vacunación", 350.00, 30);
    LocalDate today = LocalDate.now();
    ArrayList<Owner> owners = new ArrayList<>();
    ArrayList<Pet> pets = new ArrayList<>();
    ArrayList<Appointment> appointments = new ArrayList<>();
    int op = 0;
    while (op != 5) {
      System.out.println("-----Menu-----");
      System.out.println("1. Ingresar nuevo cliente");
      System.out.println("2. Registar mascota");
      System.out.println("3. Agendar cita");
      System.out.println("4. Mostrar citas");
      System.out.println("5. Salir");
      op = sc.nextInt();
      sc.nextLine();
      switch (op) {
        case 1:
          System.out.println("Ingresa el nombre del cliente: ");
          String name = sc.nextLine();
          System.out.println("Ingresa el RFC del cliente: ");
          String rfc = sc.nextLine();
          System.out.println("Ingresa el telefono del cliente: ");
          String phone = sc.nextLine();
          Owner owner = new Owner(name, rfc, phone);
          owners.add(owner);
          System.out.println("CLiente registrado correctamente");
          break;
        case 2:
          System.out.println("Ingresa el nombre de la mascota: ");
          String namePet = sc.nextLine();
          System.out.println("Ingresa la especie: ");
          String spiece = sc.nextLine();
          System.out.println("Ingresa la edad: ");
          int age = sc.nextInt();
          sc.nextLine();
          System.out.println("Ingresa el peso: ");
          double weight = sc.nextDouble();
          sc.nextLine();
          System.out.println("Ingresa el número del dueño: ");
          if (owners.isEmpty()) {
            System.out.println("No hay dueños registrados");
            break;
          } else {
            for (int i = 0; i < owners.size(); i++) {
              System.out.println((i + 1) + ". " + owners.get(i).getName());
            }

          }
          int ownerNum = sc.nextInt();
          sc.nextLine();
          Owner selectedOwner = owners.get(ownerNum - 1);
          Pet pet = new Pet(namePet, spiece, age, weight, selectedOwner);
          pets.add(pet);
          System.out.println("Mascota registrada correctamente");
          break;
        case 3:
          System.out.println("Ingresa la fecha en formato (YYYY-MM-DD)");
          String appointday = sc.nextLine();
          try {
            LocalDate userDate = LocalDate.parse(appointday);
            if (userDate.isBefore(today)) {
              System.out.println("La fecha ingresada es en el pasado");
            } else {
              System.out.println("Fecha ingresada valida");
              System.out.println("Selecciona la mascota: ");
              if (pets.isEmpty()) {
                System.out.println("No hay mascotas registadas");
              } else {
                for (int i = 0; i < pets.size(); i++) {
                  System.out.println((i + 1) + ". " + pets.get(i).getName());
                }
                int petNum = sc.nextInt();
                sc.nextLine();
                Pet selectedPet = pets.get(petNum - 1);
                Appointment appointment = new Appointment(userDate.toString(), selectedPet, vet, service);
                appointments.add(appointment);
                System.out.println("Cita agedada correctamente");
              }
            }
          } catch (DateTimeParseException e) {
            System.out.println("Formato invalido");
          }
          break;
        case 4:
          if (appointments.isEmpty()) {
            System.out.println("No hay citas registradas.");
          } else {
            for (Appointment a : appointments) {
              System.out.println("Fecha: " + a.getDate());
              System.out.println("Mascota: " + a.getPet().getName());
              System.out.println("Dueño: " + a.getPet().getOwner().getName());
              System.out.println("Veterinario: " + a.getVet().getName());
              System.out.println("Servicio: " + a.getService().getName());
              System.out.println("Costo: $" + a.getTotalCost());
              System.out.println("---------------------------");
            }
          }
          break;
        case 5:
          System.out.println("Saliendo...");
          break;
        default:
          System.out.println("Opcion no valida");
      }
    }
  }
}
```

### Ejemplo de Salida Esperada

---

![](img/ejercicio1.png)
---

## Ejercicio 2: Sistema de Gimnasio (Código Incompleto)

### Enunciado del Problema

Un gimnasio necesita un sistema para administrar sus instalaciones, entrenadores y
miembros. Los requisitos son:
**Miembros:** Nombre, edad, membresía (básica, premium) y el plan de entrenamiento
que siguen.
**Entrenadores:** Nombre, especialidad y certificación. Un entrenador puede atender
a varios miembros.
**Planes de Entrenamiento:** Nombre del plan, objetivo (pérdida de peso,
musculación, etc.) y ejercicios asignados. Cada plan tiene exactamente 5
ejercicios.
**Ejercicios:** Nombre, series, repeticiones y duración en minutos.

### Instrucciones

Completa el código base que se proporciona a continuación. Debes:

- Completar los constructores faltantes
- Implementar los getters y setters
- Completar los métodos funcionales
- Añadir validación en los setters
- Crear el menú interactivo
**Código Base (COMPLETAR):**

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
* Clase Ejercicio - Representa un ejercicio físico
*
* COMPLETA:
* - Constructor por defecto
* - Constructor con parámetros
* - Constructor de copia
* - Getters y setters
* - Método para mostrar información
*/
public class Ejercicio {
private String nombre;
private int series;
private int repeticiones;
private int duracionMinutos;
// =====================================================
// CONSTRUCTOR POR DEFECTO (COMPLETAR)
// Inicializa con valores predeterminados
// =====================================================
public Ejercicio() {
// TODO: Inicializar atributos con valores por defecto
// nombre = "Sin nombre"
// series = 0
// repeticiones = 0
// duracionMinutos = 0
}
// =====================================================
// CONSTRUCTOR CON PARÁMETROS (COMPLETAR)
// Inicializa con valores específicos
// =====================================================
public Ejercicio(String nombre, int series, int repeticiones, int
duracionMinutos) {
// TODO: Asignar parámetros a atributos usando this
}
// =====================================================
// CONSTRUCTOR DE COPIA (COMPLETAR)
// Crea una copia de otro objeto Ejercicio
// =====================================================
public Ejercicio(Ejercicio otro) {
// TODO: Copiar los valores del objeto otro
}
// =====================================================
// GETTERS Y SETTERS (COMPLETAR)
// =====================================================
public String getNombre() {
// TODO: Retornar nombre
}
public void setNombre(String nombre) {
// TODO: Asignar nombre con validación (no null, no vacío)
}
public int getSeries() {
// TODO: Retornar series
}
public void setSeries(int series) {
// TODO: Asignar series con validación (debe ser mayor a 0)
}
public int getRepeticiones() {
// TODO: Retornar repeticiones
}
public void setRepeticiones(int repeticiones) {
// TODO: Asignar repeticiones con validación (debe ser mayor a 0)
}
public int getDuracionMinutos() {
// TODO: Retornar duracionMinutos
}
public void setDuracionMinutos(int duracionMinutos) {
// TODO: Asignar duracionMinutos con validación (debe ser mayor a 0)
}
// =====================================================
// MÉTODO FUNCIONAL (COMPLETAR)
// Calcula la duración total del ejercicio (series * repeticiones * 1 min)
// =====================================================
public int getDuracionTotal() {
// TODO: Calcular duración total
return 0; // Modificar
}
// =====================================================
// MÉTODO PARA MOSTRAR INFORMACIÓN (COMPLETAR)
// =====================================================
public void mostrarInfo() {
// TODO: Imprimir información del ejercicio formateada
}
}
/**
* Clase PlanEntrenamiento - Representa un plan de entrenamiento
*
* Características:
* - Tiene exactamente 5 ejercicios (COMPOSICIÓN)
* - Un Plan pertenece a un Miembro
*/
class PlanEntrenamiento {
private String nombrePlan;
private String objetivo;
private List<Ejercicio> ejercicios; // Exactly 5 ejercicios
private Miembro miembro; // ASOCIACIÓN: Plan pertenece a un Miembro
// =====================================================
// CONSTRUCTORES (COMPLETAR)
// =====================================================
public PlanEntrenamiento() {
// TODO: Inicializar lista vacía, nombre y objetivo por defecto
}
public PlanEntrenamiento(String nombrePlan, String objetivo, Miembro miembro) {
// TODO: Asignar parámetros e inicializar lista con capacidad para 5
}
public PlanEntrenamiento(PlanEntrenamiento otro) {
// TODO: Copiar todos los atributos (incluir copiar cada ejercicio)
}
// =====================================================
// MÉTODO PARA AGREGAR EJERCICIO (COMPLETAR)
// Agrega un ejercicio a la lista (máximo 5)
// =====================================================
public void agregarEjercicio(Ejercicio e) {
// TODO: Agregar ejercicio a la lista si hay menos de 5
}
// =====================================================
// MÉTODO FUNCIONAL (COMPLETAR)
// Calcula la duración total de todos los ejercicios
// =====================================================
public int getDuracionTotalPlan() {
// TODO: Sumar duraciones de todos los ejercicios
return 0; // Modificar
}
// =====================================================
// GETTERS Y SETTERS (COMPLETAR)
// =====================================================
public String getNombrePlan() {
// TODO
}
public void setNombrePlan(String nombrePlan) {
// TODO
}
public String getObjetivo() {
// TODO
}
public void setObjetivo(String objetivo) {
// TODO
}
public List<Ejercicio> getEjercicios() {
// TODO
}
public Miembro getMiembro() {
// TODO
}
public void setMiembro(Miembro miembro) {
// TODO
}
public void mostrarInfoPlan() {
// TODO: Mostrar información completa del plan
}
}
/**
* Clase Miembro - Representa un miembro del gimnasio
*/
class Miembro {
private String nombre;
private int edad;
private String tipoMembresia; // "básica" o "premium"
private PlanEntrenamiento plan; // ASOCIACIÓN: Miembro tiene un Plan
// Constructores
public Miembro() {
this.nombre = "Sin nombre";
this.edad = 0;
this.tipoMembresia = "básica";
}
public Miembro(String nombre, int edad, String tipoMembresia) {
this.nombre = nombre;
this.edad = edad;
this.tipoMembresia = tipoMembresia;
}
public Miembro(Miembro otro) {
this.nombre = otro.nombre;
this.edad = otro.edad;
this.tipoMembresia = otro.tipoMembresia;
// No copiamos el plan (cada miembro tiene su propio plan)
}
// Getters y setters
public String getNombre() {
return nombre;
}
public void setNombre(String nombre) {
this.nombre = nombre;
}
public int getEdad() {
return edad;
}
public void setEdad(int edad) {
if (edad < 0 || edad > 120) {
throw new IllegalArgumentException("Edad no válida");
}
this.edad = edad;
}
public String getTipoMembresia() {
return tipoMembresia;
}
public void setTipoMembresia(String tipoMembresia) {
if (!tipoMembresia.equals("básica") && !tipoMembresia.equals("premium")) {
throw new IllegalArgumentException("Tipo de membresía inválido");
}
this.tipoMembresia = tipoMembresia;
}
public PlanEntrenamiento getPlan() {
return plan;
}
public void setPlan(PlanEntrenamiento plan) {
this.plan = plan;
}
// Método funcional
public boolean tienePlanActivo() {
return plan != null;
}
public void mostrarInfo() {
System.out.println("=== Datos del Miembro ===");
System.out.println("Nombre: " + nombre);
System.out.println("Edad: " + edad);
System.out.println("Membresía: " + tipoMembresia);
if (plan != null) {
System.out.println("Plan: " + plan.getNombrePlan());
}
}
}
/**
* Clase Entrenador - Representa un entrenador del gimnasio
*/
class Entrenador {
private String nombre;
private String especialidad;
private String certificacion;
// Constructores
public Entrenador() {
this.nombre = "Sin nombre";
this.especialidad = "General";
this.certificacion = "Ninguna";
}
public Entrenador(String nombre, String especialidad, String certificacion) {
this.nombre = nombre;
this.especialidad = especialidad;
this.certificacion = certificacion;
}
public Entrenador(Entrenador otro) {
this.nombre = otro.nombre;
this.especialidad = otro.especialidad;
this.certificacion = otro.certificacion;
}
// Getters y setters
public String getNombre() {
return nombre;
}
public void setNombre(String nombre) {
this.nombre = nombre;
}
public String getEspecialidad() {
return especialidad;
}
public void setEspecialidad(String especialidad) {
this.especialidad = especialidad;
}
public String getCertificacion() {
return certificacion;
}
public void setCertificacion(String certificacion) {
this.certificacion = certificacion;
}
public void mostrarInfo() {
System.out.println("=== Datos del Entrenador ===");
System.out.println("Nombre: " + nombre);
System.out.println("Especialidad: " + especialidad);
System.out.println("Certificación: " + certificacion);
}
}
/**
* Menú Interactivo - Completa este método
*/
class MenuGimnasio {
private static Scanner sc = new Scanner(System.in);
public static void main(String[] args) {
int opcion;
do {
mostrarMenu();
opcion = sc.nextInt();
sc.nextLine(); // Limpiar buffer
switch (opcion) {
case 1:
// TODO: Crear y mostrar un miembro
break;
case 2:
// TODO: Crear y mostrar un ejercicio
break;
case 3:
// TODO: Crear un plan y agregar ejercicios
break;
case 4:
// TODO: Crear un entrenador
break;
case 5:
System.out.println("Saliendo del programa...");
break;
default:
System.out.println("Opción inválida");
}
} while (opcion != 5);
}
public static void mostrarMenu() {
System.out.println("\n=== MENÚ GIMNASIO ===");
System.out.println("1. Crear miembro");
System.out.println("2. Crear ejercicio");
System.out.println("3. Crear plan de entrenamiento");
System.out.println("4. Crear entrenador");
System.out.println("5. Salir");
System.out.print("Elige una opción: ");
}
}
```

### Menú del Programa Esperado

```
=== MENÚ GIMNASIO ===
1. Crear miembro
2. Crear ejercicio
3. Crear plan de entrenamiento
4. Crear entrenador
5. Salir
Elige una opción: 1
=== CREAR MIEMBRO ===
Nombre: Ana García
Edad: 25
Tipo de membresía (básica/premium): premium
Miembro creado exitosamente:
=== Datos del Miembro ===
Nombre: Ana García
Edad: 25
Membresía: premium
Plan: Sin asignar
```

### Ejemplo de Ejecución Completa

```
=== MENÚ GIMNASIO ===
1. Crear miembro
2. Crear ejercicio
3. Crear plan de entrenamiento
4. Crear entrenador
5. Salir
Elige una opción: 1
=== CREAR MIEMBRO ===
Nombre: Carlos Ruiz
Edad: 30
Tipo de membresía (básica/premium): premium
Miembro creado exitosamente.
=== MENÚ GIMNASIO ===
1. Crear miembro
2. Crear ejercicio
3. Crear plan de entrenamiento
4. Crear entrenador
5. Salir
Elige una opción: 2
=== CREAR EJERCICIO ===
Nombre del ejercicio: Sentadillas
Número de series: 4
Número de repeticiones: 12
Duración por serie (min): 2
Ejercicio creado exitosamente.
=== MENÚ GIMNASIO ===
1. Crear miembro
2. Crear ejercicio
3. Crear plan de entrenamiento
4. Crear entrenador
5. Salir
Elige una opción: 3
=== CREAR PLAN DE ENTRENAMIENTO ===
Nombre del plan: Plan de Fuerza
Objetivo: Musculación
=== AGREGAR EJERCICIOS (máx 5) ===
Ejercicio 1:
Nombre: Press Banca
Series: 4
Repeticiones: 10
Duración: 2
Ejercicio 2:
Nombre: Sentadillas
Series: 4
Repeticiones: 12
Duración: 2
... (agregar hasta 5 ejercicios)
Plan creado exitosamente:
=== Plan de Fuerza ===
Objetivo: Musculación
Duración total: XX minutos
Ejercicios:
1. Press Banca - 4x10 (XX min)
2. Sentadillas - 4x12 (XX min)
...
=== MENÚ GIMNASIO ===
1. Crear miembro
2. Crear ejercicio
3. Crear plan de entrenamiento
4. Crear entrenador
5. Salir
Elige una opción: 5
Saliendo del programa...
```

### Ayuda para Completar el Ejercicio

**Pistas para los constructores:**

```java
// Constructor por defecto de Ejercicio
public Ejercicio() {
this.nombre = "Sin nombre";
this.series = 0;
this.repeticiones = 0;
this.duracionMinutos = 0;
}
// Constructor con parámetros
public Ejercicio(String nombre, int series, int repeticiones, int duracionMinutos)
{
this.nombre = nombre;
this.series = series;
this.repeticiones = repeticiones;
this.duracionMinutos = duracionMinutos;
}
// Constructor de copia
public Ejercicio(Ejercicio otro) {
this.nombre = otro.nombre;
this.series = otro.series;
this.repeticiones = otro.repeticiones;
this.duracionMinutos = otro.duracionMinutos;
}
```

**Pistas para validación de setters:**

```java
public void setNombre(String nombre) {
if (nombre == null || nombre.trim().isEmpty()) {
throw new IllegalArgumentException("El nombre no puede estar vacío");
}
this.nombre = nombre;
}
public void setSeries(int series) {
if (series <= 0) {
throw new IllegalArgumentException("Las series deben ser mayor a 0");
}
this.series = series;
}
```

**Pista para duración total:**

```java
public int getDuracionTotal() {
// Cada repetición toma aproximadamente 1 minuto
return series * repeticiones;
}
```

---

## Solución del Ejercicio 1 (Referencia)

### Diagrama de Clases

```
┌───────────────┐ ┌───────────────┐
│ Dueño │ 1 │ Mascota │
├───────────────┤◄───────┤├───────────────┤
│ - nombre │ * │ - nombre │
│ - rfc │ │ - especie │
│ - telefono │ │ - edad │
└───────────────┘ │ - peso │
│ - dueño │────► Dueño
└───────────────┘
│
│ realiza
▼
┌───────────────┐
│ Consulta │
├───────────────┤
│ - fecha │
│ - costoTotal │
│ - mascota │
│ - veterinario │
│ - servicio │
└───────────────┘
│
┌──────────────────────┼──────────────────────┐
│ │ │
▼ ▼ ▼
┌───────────────┐ ┌───────────────┐ ┌───────────────┐
│ Veterinario │ │ Servicio │ │ Mascota │
├───────────────┤ ├───────────────┤ ├───────────────┤
│ - nombre │ │ - nombre │ │ (ya definido) │
│ - numEmpleado │ │ - precio │ │ │
│ - especialidad│ │ - duracion │ │ │
│ - experiencia │ └───────────────┘ └───────────────┘
└───────────────┘
```

### Tipo de Relaciones

| Relación | Tipo | Justificación |
|----------|------|---------------|
| Mascota-Dueño | Asociación | La Mascota conoce a su Dueño, pero pueden existir
independientemente |
| Consulta-Mascota | Asociación | Una Consulta es de una Mascota específica |
| Consulta-Veterinario | Asociación | Un Veterinario realiza varias Consultas |
| Consulta-Servicio | Dependencia | El Servicio se pasa como parámetro, no se
guarda |

### Diagrama de Secuencia (Crear Consulta)

```
┌───────────────┐ ┌────────┐ ┌─────────┐ ┌───────────┐ ┌─────────┐
│ main() │ │Dueño │ │Mascota │ │Veterinario│ │Servicio │
├───────────────┤ ├────────┤ ├─────────┤ ├───────────┤ ├─────────┤
│ │ │ │ │ │ │ │ │ │
│ new Dueño() │─►│ │ │ │ │ │ │ │
│ │ │ │ │ │ │ │ │ │
│ new Mascota() │──────────►│ | │ │ │ │ │
│ │ │ │ │ │ │ │ │ │
│ new Vet() │──────────────────────────►│ │ │ │
│ │ │ │ │ │ │ │ │ │
│ new Servicio()│────────────────────────────────────────►│ │
│ │ │ │ │ │ │ │ │ │
│ new Consulta()│──────────────────────────────────────────────────►│
│ (masc,v,ser)││ │ │ │ │ │ │ │
│ │ │ │ │ │ │ │ │ │
│ consul.mostrar│──────────────────────────────────────────────────►│
└───────────────┘ └────────┘ └─────────┘ └───────────┘ └─────────┘
```  

**Codigo**

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Exercise {
  private String name;
  private int sets;
  private int reps;
  private int durationMinutes;

  public Exercise() {
    this.name = "Sin nombre";
    this.sets = 0;
    this.reps = 0;
    this.durationMinutes = 0;
  }

  public Exercise(String name, int sets, int reps, int durationMinutes) {
    setName(name);
    setSets(sets);
    setReps(reps);
    setDurationMinutes(durationMinutes);
  }

  public Exercise(Exercise other) {
    this.name = other.name;
    this.sets = other.sets;
    this.reps = other.reps;
    this.durationMinutes = other.durationMinutes;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    if (name == null || name.trim().isEmpty())
      throw new IllegalArgumentException("El nombre no puede estar vacío");
    this.name = name;
  }

  public int getSets() {
    return sets;
  }

  public void setSets(int sets) {
    if (sets <= 0)
      throw new IllegalArgumentException("Las series deben ser mayor a 0");
    this.sets = sets;
  }

  public int getReps() {
    return reps;
  }

  public void setReps(int reps) {
    if (reps <= 0)
      throw new IllegalArgumentException("Las repeticiones deben ser mayor a 0");
    this.reps = reps;
  }

  public int getDurationMinutes() {
    return durationMinutes;
  }

  public void setDurationMinutes(int durationMinutes) {
    if (durationMinutes <= 0)
      throw new IllegalArgumentException("La duración debe ser mayor a 0");
    this.durationMinutes = durationMinutes;
  }

  public int getTotalDuration() {
    return sets * reps;
  }

  public void showInfo() {
    System.out.println(name + " - " + sets + "x" + reps +
        " (" + getTotalDuration() + " min)");
  }
}

class TrainingPlan {
  private String planName;
  private String goal;
  private List<Exercise> exercises;
  private Member member;

  public TrainingPlan() {
    this.planName = "Sin nombre";
    this.goal = "General";
    this.exercises = new ArrayList<>();
  }

  public TrainingPlan(String planName, String goal, Member member) {
    this.planName = planName;
    this.goal = goal;
    this.member = member;
    this.exercises = new ArrayList<>(5);
  }

  public TrainingPlan(TrainingPlan other) {
    this.planName = other.planName;
    this.goal = other.goal;
    this.member = other.member;
    this.exercises = new ArrayList<>();
    for (Exercise e : other.exercises) {
      this.exercises.add(new Exercise(e));
    }
  }

  public void addExercise(Exercise e) {
    if (exercises.size() < 5) {
      exercises.add(new Exercise(e));
    } else {
      System.out.println("Ya hay 5 ejercicios en el plan.");
    }
  }

  public int getTotalPlanDuration() {
    int total = 0;
    for (Exercise e : exercises) {
      total += e.getTotalDuration();
    }
    return total;
  }

  public String getPlanName() {
    return planName;
  }

  public void setPlanName(String planName) {
    this.planName = planName;
  }

  public String getGoal() {
    return goal;
  }

  public void setGoal(String goal) {
    this.goal = goal;
  }

  public List<Exercise> getExercises() {
    return exercises;
  }

  public Member getMember() {
    return member;
  }

  public void setMember(Member member) {
    this.member = member;
  }

  public void showPlanInfo() {
    System.out.println("=== " + planName + " ===");
    System.out.println("Objetivo: " + goal);
    System.out.println("Duración total: " + getTotalPlanDuration() + " minutos");
    System.out.println("Ejercicios:");
    int i = 1;
    for (Exercise e : exercises) {
      System.out.print(i + ". ");
      e.showInfo();
      i++;
    }
  }
}

class Member {
  private String name;
  private int age;
  private String membershipType;
  private TrainingPlan plan;

  public Member() {
    this.name = "Sin nombre";
    this.age = 0;
    this.membershipType = "basica";
  }

  public Member(String name, int age, String membershipType) {
    this.name = name;
    setAge(age);
    setMembershipType(membershipType);
  }

  public Member(Member other) {
    this.name = other.name;
    this.age = other.age;
    this.membershipType = other.membershipType;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    if (name == null || name.trim().isEmpty())
      throw new IllegalArgumentException("Nombre inválido");
    this.name = name;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    if (age < 0 || age > 120)
      throw new IllegalArgumentException("Edad no válida");
    this.age = age;
  }

  public String getMembershipType() {
    return membershipType;
  }

  public void setMembershipType(String membershipType) {
    if (!membershipType.equals("basica") && !membershipType.equals("premium"))
      throw new IllegalArgumentException("Tipo inválido");
    this.membershipType = membershipType;
  }

  public TrainingPlan getPlan() {
    return plan;
  }

  public void setPlan(TrainingPlan plan) {
    this.plan = plan;
  }

  public void showInfo() {
    System.out.println("=== Datos del Miembro ===");
    System.out.println("Nombre: " + name);
    System.out.println("Edad: " + age);
    System.out.println("Membresía: " + membershipType);
    System.out.println("Plan: " + (plan != null ? plan.getPlanName() : "Sin asignar"));
  }
}

class Trainer {
  private String name;
  private String specialty;
  private String certification;

  public Trainer() {
    this.name = "Sin nombre";
    this.specialty = "General";
    this.certification = "Ninguna";
  }

  public Trainer(String name, String specialty, String certification) {
    this.name = name;
    this.specialty = specialty;
    this.certification = certification;
  }

  public void showInfo() {
    System.out.println("=== Datos del Entrenador ===");
    System.out.println("Nombre: " + name);
    System.out.println("Especialidad: " + specialty);
    System.out.println("Certificación: " + certification);
  }
}

public class Ejercicio2 {
  private static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {

    int option;

    do {
      showMenu();
      option = sc.nextInt();
      sc.nextLine();

      switch (option) {
        case 1:
          createMember();
          break;
        case 2:
          createExercise();
          break;
        case 3:
          createPlan();
          break;
        case 4:
          createTrainer();
          break;
        case 5:
          System.out.println("Saliendo del programa...");
          break;
        default:
          System.out.println("Opción inválida");
      }

    } while (option != 5);
  }

  public static void showMenu() {
    System.out.println("\n=== MENÚ GIMNASIO ===");
    System.out.println("1. Crear miembro");
    System.out.println("2. Crear ejercicio");
    System.out.println("3. Crear plan de entrenamiento");
    System.out.println("4. Crear entrenador");
    System.out.println("5. Salir");
    System.out.print("Elige una opción: ");
  }

  public static void createMember() {
    System.out.println("=== CREAR MIEMBRO ===");
    System.out.print("Nombre: ");
    String name = sc.nextLine();
    System.out.print("Edad: ");
    int age = sc.nextInt();
    sc.nextLine();
    System.out.print("Tipo de membresía (basica/premium): ");
    String type = sc.nextLine();

    Member m = new Member(name, age, type);
    System.out.println("Miembro creado exitosamente:");
    m.showInfo();
  }

  public static void createExercise() {
    System.out.println("=== CREAR EJERCICIO ===");
    System.out.print("Nombre: ");
    String name = sc.nextLine();
    System.out.print("Series: ");
    int sets = sc.nextInt();
    System.out.print("Repeticiones: ");
    int reps = sc.nextInt();
    System.out.print("Duración (min): ");
    int duration = sc.nextInt();
    sc.nextLine();

    Exercise e = new Exercise(name, sets, reps, duration);
    System.out.println("Ejercicio creado:");
    e.showInfo();
  }

  public static void createPlan() {

    System.out.println("=== CREAR PLAN ===");
    System.out.print("Nombre del plan: ");
    String name = sc.nextLine();
    System.out.print("Objetivo: ");
    String goal = sc.nextLine();

    TrainingPlan plan = new TrainingPlan();
    plan.setPlanName(name);
    plan.setGoal(goal);

    for (int i = 1; i <= 5; i++) {
      System.out.println("Ejercicio " + i + ":");
      System.out.print("Nombre: ");
      String n = sc.nextLine();
      System.out.print("Series: ");
      int s = sc.nextInt();
      System.out.print("Repeticiones: ");
      int r = sc.nextInt();
      System.out.print("Duración: ");
      int d = sc.nextInt();
      sc.nextLine();

      plan.addExercise(new Exercise(n, s, r, d));
    }

    System.out.println("Plan creado exitosamente:");
    plan.showPlanInfo();
  }

  public static void createTrainer() {

    System.out.println("=== CREAR ENTRENADOR ===");
    System.out.print("Nombre: ");
    String name = sc.nextLine();
    System.out.print("Especialidad: ");
    String specialty = sc.nextLine();
    System.out.print("Certificación: ");
    String certification = sc.nextLine();

    Trainer t = new Trainer(name, specialty, certification);
    t.showInfo();
  }
}
```

**Salida esperada**  
---

![](img/ejercicio2.png)
