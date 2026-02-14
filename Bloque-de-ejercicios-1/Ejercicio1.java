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
