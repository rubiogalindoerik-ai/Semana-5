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
    System.out.println("Copia de Alumno creada exitosamente: " + stu2.getClass().getSimpleName());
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
