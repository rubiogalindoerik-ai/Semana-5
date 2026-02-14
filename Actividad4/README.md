# Documentacion de Actividad 4  

## Objetivo  

Aplicar los conocimientos adquiridos sobre relaciones avanzadas entre clases, creando un programa que incluya algunas relacionadas entre sí mediante composición y herencia.

## Instrucciones

1. Lee detenidamente el siguiente caso práctico:

En una escuela, los directivos necesitan crear un programa para control escolar que permita manejar profesores, alumnos, cursos y materias. Los datos que se registran para cada caso son los siguientes:

- Profesores. Nombre, número de nómina, sueldo por hora y materia que imparten. Un      profesor solo puede impartir una materia, pero puede darse de alta antes de tener una ya asignada; además, el sueldo semanal de cada docente depende del número de horas que imparte su materia, así como de su sueldo por hora.
- Alumnos. Matrícula, nombre, edad y el curso en el que está inscrito.
- Materias y cursos. Las materias cuentan con nombre, clave, número de créditos que amparan y cantidad de horas semanales que se imparten. Por su parte, cada curso tiene un nombre y está formado siempre por tres materias, cuyos créditos se suman para obtener el del curso que integran.

1. Aplica el modelado de abstracciones para diseñar la estructura de clases que debe tener el programa del caso planteado. En esta ocasión, considera que se deben tener ciertas clases con sus respectivas especificaciones: un alumno tiene un curso, un profesor imparte una materia y un curso está compuesto por tres de ellas.
2. Crea el diagrama de secuencia para la estructura que diseñaste.
3. Describe el tipo de relación que existe entre las diferentes clases: composición, agregación o dependencia.
4. Crea un programa en Java que implemente la estructura de clases que diseñaste.
5. Para cada clase, incluye un constructor por defecto, un constructor con parámetros y un constructor de copia; además, procura incorporar los métodos getters, setters y funcionales que consideres necesarios para la estructura que diseñaste.
6. Construye un programa donde se creen objetos con las clases diseñadas.

## Modelado de Abstracciones y Relaciones

Para esta actividad hay cuatro clases.

- Materia: es la clase base.
- Curso: tiene una materia de composicion con Materia. Ya que el curso esta formado por 3 materias.
- Profesor: tiene una relacion de agregación con Materia. Ya que el profesor imparte una materia.
- Alumno: tiene una relación con Curso. Ya que el alumno esta inscrito en un curso.

## Diagrama de secuencia

Proceso de calculo de creditos de un alumno:

1. Main solicita creditos totales al alumno.
2. Alumno solicita la suma de los creditos al curso.
3. Curso solicita los creditos a las 3 materias.
4. Curso suma los valores y devuelve el total al alumno.
5. Alumno entrega el resulado final a main.

## Descripcion de relaciones

- Composición (Curso - Materias)
- Agregación (Profesor - Materia)
- Agregación (Alumno - Curso)

## Programa en Java

**Codigo**

```java
import java.util.Scanner;
import java.util.ArrayList;

class Subject {
  private String name;
  private String key;
  private int credits;
  private int weekHours;

  public Subject() {
    this.name = "Sin nombre";
    this.key = "0000";
    this.credits = 0;
    this.weekHours = 0;
  }

  public Subject(String name, String key, int credits, int weekHours) {
    this.name = name;
    this.key = key;
    this.credits = credits;
    this.weekHours = weekHours;
  }

  public Subject(Subject s) {
    this.name = s.name;
    this.key = s.key;
    this.credits = s.credits;
    this.weekHours = s.weekHours;
  }

  public String getName() {
    return name;
  }

  public int getCredits() {
    return credits;
  }

  public int getWeekHours() {
    return weekHours;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setCredits(int credits) {
    this.credits = credits;
  }

  public void setWeekHours(int weekHours) {
    this.weekHours = weekHours;
  }
}

class Course {
  private String name;
  private Subject sub1, sub2, sub3;

  public Course() {
    this.name = "No name";
    this.sub1 = new Subject();
    this.sub2 = new Subject();
    this.sub3 = new Subject();
  }

  public Course(String name, Subject sub1, Subject sub2, Subject sub3) {
    this.name = name;
    this.sub1 = new Subject(sub1);
    this.sub2 = new Subject(sub2);
    this.sub3 = new Subject(sub3);
  }

  public Course(Course c) {
    this.name = c.name;
    this.sub1 = new Subject(c.sub1);
    this.sub2 = new Subject(c.sub2);
    this.sub3 = new Subject(c.sub3);
  }

  public int calcTotalCredits() {
    return sub1.getCredits() + sub2.getCredits() + sub3.getCredits();
  }

  public String getName() {
    return name;
  }

  public Subject getSub1() {
    return sub1;
  }

  public Subject getSub2() {
    return sub2;
  }

  public Subject getSub3() {
    return sub3;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setSub1(Subject sub1) {
    this.sub1 = new Subject(sub1);
  }

  public void setSub2(Subject sub2) {
    this.sub2 = new Subject(sub2);
  }

  public void setSub3(Subject sub3) {
    this.sub3 = new Subject(sub3);
  }
}

class Teacher {
  private String name;
  private String nomNum;
  private double payByHour;
  private Subject subject;

  public Teacher() {
    this.name = "Pendiente";
    this.nomNum = "0000";
    this.payByHour = 0.0;
    this.subject = null;
  }

  public Teacher(String name, String nomNum, double payByHour, Subject subject) {
    this.name = name;
    this.nomNum = nomNum;
    this.payByHour = payByHour;
    this.subject = new Subject(subject);
  }

  public Teacher(Teacher t) {
    this.name = t.name;
    this.nomNum = t.nomNum;
    this.payByHour = t.payByHour;
    this.subject = new Subject(t.subject);
  }

  public double calcWeekPay() {
    if (subject == null)
      return 0.0;
    return subject.getWeekHours() * payByHour;
  }

  public String getName() {
    return name;
  }

  public String getNomNum() {
    return nomNum;
  }

  public double getPayByHour() {
    return payByHour;
  }

  public Subject getSubject() {
    return subject;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setNomNum(String nomNum) {
    this.nomNum = nomNum;
  }

  public void setPayByHour(double payByHour) {
    this.payByHour = payByHour;
  }

  public void setSubject(Subject subject) {
    this.subject = new Subject(subject);
  }
}

class Student {
  private String enrollment;
  private String name;
  private int age;
  private Course course;

  public Student() {
    this.enrollment = "WS";
    this.name = "New student";
    this.age = 0;
    this.course = null;
  }

  public Student(String enrollment, String name, int age, Course course) {
    this.enrollment = enrollment;
    this.name = name;
    this.age = age;
    this.course = new Course(course);
  }

  public Student(Student s) {
    this.enrollment = s.enrollment;
    this.name = s.name;
    this.age = s.age;
    this.course = new Course(s.course);
  }

  public void showInfo() {
    int cred = course.calcTotalCredits();
    System.out.println("Alumno: " + name + " | Course: " + course.getName() + " | Creditos totales: " + cred);
  }
}

public class act4 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Student> students = new ArrayList<>();
    Subject sub1 = new Subject("Programacion Orienntada a Objetos", "POO1", 10, 6);
    Subject sub2 = new Subject("Sistemas Operativos", "SOP1", 8, 4);
    Subject sub3 = new Subject("Fundamentos de programcion", "FUṔ1", 12, 5);
    Course ids = new Course("Ingenieria en Desarollo de Software", sub1, sub2, sub3);
    Teacher teach1 = new Teacher("Ricardo Alfredo Monroy Rodríguez", "PROF1", 250.0, sub1);
    Teacher teach2 = new Teacher("Ana Bertha Cruz Martinez", "PROF2", 250.0, sub2);
    Teacher teach3 = new Teacher("Alberto Lemus Mera", "PROF2", 250.0, sub3);
    Student stu1 = new Student("A2025", "Erick Rubio Lugo Galindo", 18, ids);
    students.add(stu1);
    System.out.println("--- Reporte de Control Escolar ---");
    stu1.showInfo();
    System.out.println("Sueldo Semanal del Prof: " + teach1.getName() + ": $" + teach1.calcWeekPay());
    Student stu2 = new Student(stu1);
    System.out.println("Copia de Alumno creada exitosamente: ");
    stu2.showInfo();
    System.out.println("¿Desea ingresar un nuevo alumno a ids?(s/n): ");
    char op = sc.nextLine().charAt(0);
    if (op == 's') {
      System.out.println("Ingrese el nombre del alumno: ");
      String name = sc.nextLine();
      System.out.println("Ingrese la matricula: ");
      String enrollment = sc.nextLine();
      System.out.println("Ingrese la edad: ");
      int age = sc.nextInt();
      sc.nextLine();
      Student newStudent = new Student(enrollment, name, age, ids);
      students.add(newStudent);
      System.out.println("Nuevo estudiante agregado correctamente");
      System.out.println("Mostrando la nueva lista de estudiantes registrados en ids");
      for (int i = 0; i < students.size(); i++) {
        students.get(i).showInfo();
      }
    } else {
      System.out.println("Saliendo...");
    }
  }
}
```

**Salida en consola**
![](ejercicio2.png)
