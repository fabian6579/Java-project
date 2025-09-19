import java.io.*;
import java.util.*;

// Student class
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return id + " - " + name;
    }
}

// Room class
class Room {
    int roomNumber;
    String type;
    int capacity;
    ArrayList<Student> occupants;

    // Constructor 1
    Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.type = "Single";
        this.capacity = 1;
        this.occupants = new ArrayList<>();
    }

    // Constructor 2 (Overloaded)
    Room(int roomNumber, String type, int capacity) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.capacity = capacity;
        this.occupants = new ArrayList<>();
    }

    boolean isAvailable() {
        return occupants.size() < capacity;
    }

    void addStudent(Student s) {
        if (isAvailable()) {
            occupants.add(s);
            System.out.println(" Student " + s.name + " allotted to Room " + roomNumber);
        } else {
            System.out.println(" Room " + roomNumber + " is already full!");
        }
    }

    public String toString() {
        return "Room " + roomNumber + " (" + type + ", capacity " + capacity + ") Occupants: " + occupants;
    }
}

// Warden class
class Warden {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Student> students = new ArrayList<>();

    void addRoom(Room r) {
        rooms.add(r);
    }

    void addStudent(Student s) {
        students.add(s);
    }

    void allotRoom(int studentId) {
        Student s = null;
        for (Student st : students) {
            if (st.id == studentId) {
                s = st;
                break;
            }
        }
        if (s == null) {
            System.out.println(" Student not found!");
            return;
        }
        for (Room r : rooms) {
            if (r.isAvailable()) {
                r.addStudent(s);
                return;
            }
        }
        System.out.println(" No rooms available!");
    }

    void showOccupancyReport() {
        System.out.println("\n Occupancy Report:");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    void saveReportToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("occupancy_report.txt"))) {
            for (Room r : rooms) {
                bw.write(r.toString());
                bw.newLine();
            }
            System.out.println(" Report saved to occupancy_report.txt");
        } catch (IOException e) {
            System.out.println(" Error saving file: " + e.getMessage());
        }
    }
}

// Main class
public class HostelAllocationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Warden warden = new Warden();

        System.out.print("Enter number of rooms: ");
        int roomCount = sc.nextInt();
        for (int i = 0; i < roomCount; i++) {
            System.out.print("Enter room number: ");
            int rno = sc.nextInt();
            System.out.print("Enter type (Single/Double/Triple): ");
            String type = sc.next();
            System.out.print("Enter capacity: ");
            int cap = sc.nextInt();
            warden.addRoom(new Room(rno, type, cap));
        }

        System.out.print("\nEnter number of students: ");
        int stuCount = sc.nextInt();
        sc.nextLine(); // consume newline
        for (int i = 0; i < stuCount; i++) {
            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            warden.addStudent(new Student(id, name));
        }

        // Menu-driven system
        int choice;
        do {
            System.out.println("\n===== Hostel Allocation Menu =====");
            System.out.println("1. Allot Room to Student");
            System.out.println("2. Show Occupancy Report");
            System.out.println("3. Save Report to File");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID to allot: ");
                    int sid = sc.nextInt();
                    warden.allotRoom(sid);
                    break;
                case 2:
                    warden.showOccupancyReport();
                    break;
                case 3:
                    warden.saveReportToFile();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println(" Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
