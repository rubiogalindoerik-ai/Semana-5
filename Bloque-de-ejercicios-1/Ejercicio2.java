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
