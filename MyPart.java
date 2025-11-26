/* -----------------------
       Bus menu & actions (Samuel)
       ----------------------- */
    private void busMenu(Scanner sc) {
        while (true) {
            System.out.println("\nBus Menu:\n1- Add Bus\n2- Show Bus Details\n3- Show Seats\n4- Go back");
            System.out.print("Choose option: ");
            String opt = sc.nextLine().trim();
            if ("1".equals(opt)) {
                System.out.print("Bus ID: "); String bid = sc.nextLine().trim();
                System.out.print("Driver ID: "); String did = sc.nextLine().trim();
                System.out.print("Bus Number: "); String bno = sc.nextLine().trim();
                System.out.print("Capacity: ");
                int cap = safeParseInt(sc.nextLine(), 20);
                Bus b = new Bus(bid, did, bno, cap);
                buses.add(b);
                System.out.println("Bus added.");
            } else if ("2".equals(opt)) {
                if (buses.isEmpty()) System.out.println("No buses available.");
                else buses.forEach(Bus::busDetails);
            } else if ("3".equals(opt)) {
                if (buses.isEmpty()) System.out.println("No buses available.");
                else buses.forEach(Bus::showSeats);
            } else break;
        }
    }

    /* -----------------------
       Student menu & actions (Samuel)
       ----------------------- */
    private void studentMenu(Scanner sc) {
        while (true) {
            System.out.println("\nStudent Menu:\n1- Add Student\n2- Show Student Details\n3- Pay Fee\n4- Go back");
            System.out.print("Choose option: ");
            String opt = sc.nextLine().trim();
            if ("1".equals(opt)) {
                System.out.print("Student ID: "); String sid = sc.nextLine().trim();
                System.out.print("Name: "); String name = sc.nextLine().trim();
                System.out.print("Class ID: "); String cid = sc.nextLine().trim();
                System.out.print("Section: "); String sec = sc.nextLine().trim();
                System.out.print("Bus ID (or leave blank): "); String bus = sc.nextLine().trim();
                System.out.print("Level (P=Primary, H=Higher): ");
                String lvl = sc.nextLine().trim().toUpperCase(Locale.ROOT);

                Student s;
                if ("P".equals(lvl)) s = new PrimaryStudent(sid, name, cid, sec, bus);
                else s = new HigherSecondaryStudent(sid, name, cid, sec, bus);

                students.add(s);
                System.out.println("Student added successfully.");
            } else if ("2".equals(opt)) {
                if (students.isEmpty()) System.out.println("No students registered.");
                else students.forEach(Student::studentDetails);
            } else if ("3".equals(opt)) {
                if (students.isEmpty()) System.out.println("No students registered.");
                else students.forEach(Student::payFees);
            } else break;
        }
    }

    /* -----------------------
       Employee menu & actions (Samuel)
       ----------------------- */
    private void employeeMenu(Scanner sc) {
        while (true) {
            System.out.println("\nEmployee Menu:\n1- Add Teacher\n2- Add Support Staff\n3- Show All\n4- Go back");
            System.out.print("Choose option: ");
            String opt = sc.nextLine().trim();
            if ("1".equals(opt)) {
                System.out.print("Employee ID: "); String eid = sc.nextLine().trim();
                System.out.print("Name: "); String name = sc.nextLine().trim();
                System.out.print("Salary: "); double sal = safeParseDouble(sc.nextLine(), 0.0);
                System.out.print("Department ID: "); String did = sc.nextLine().trim();
                Teacher t = new Teacher(eid, name, sal, did);
                employees.add(t);
                System.out.println("Teacher added.");
            } else if ("2".equals(opt)) {
                System.out.print("Employee ID: "); String eid = sc.nextLine().trim();
                System.out.print("Name: "); String name = sc.nextLine().trim();
                System.out.print("Salary: "); double sal = safeParseDouble(sc.nextLine(), 0.0);
                System.out.print("Department ID: "); String did = sc.nextLine().trim();
                SupportStaff s = new SupportStaff(eid, name, sal, did);
                employees.add(s);
                System.out.println("Support staff added.");
            } else if ("3".equals(opt)) {
                if (employees.isEmpty()) System.out.println("No employees available.");
                else employees.forEach(Employee::employeeDetails);
            } else break;
        }
    }

     /* -----------------------
       NoticeBoard menu (Samuel)
       ----------------------- */
    private void noticeBoardMenu(Scanner sc) {
        if (noticeBoard == null) {
            System.out.println("No notice board configured.");
            return;
        }
        while (true) {
            System.out.println("\nNoticeBoard Menu:\n1- Display\n2- Add Content\n3- Go back");
            System.out.print("Choose option: ");
            String opt = sc.nextLine().trim();
            if ("1".equals(opt)) noticeBoard.display();
            else if ("2".equals(opt)) {
                System.out.print("Enter new notice: ");
                String content = sc.nextLine().trim();
                noticeBoard.addContent(content);
            } else break;
        }
    }

    /* -----------------------
       Auditorium menu (Samuel)
       ----------------------- */
    private void auditoriumMenu(Scanner sc) {
        if (auditorium == null) {
            System.out.println("No auditorium configured.");
            return;
        }
        while (true) {
            System.out.println("\nAuditorium Menu:\n1- Book Auditorium\n2- Show Event Details\n3- Show Seats\n4- Go back");
            System.out.print("Choose option: ");
            String opt = sc.nextLine().trim();
            if ("1".equals(opt)) auditorium.bookAuditorium(sc);
            else if ("2".equals(opt)) auditorium.eventDetails();
            else if ("3".equals(opt)) auditorium.displaySeats();
            else break;
        }
    }

    // Utility safe parsers
    private int safeParseInt(String s, int defaultValue) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return defaultValue; }
    }
    private double safeParseDouble(String s, double defaultValue) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return defaultValue; }
    }
}

/* ===========================
   Supporting domain classes (Samuel)
   =========================== */

/** Auditorium with simple booking features */
class Auditorium {
    private final int totalSeats;
    private int seatsOccupied;
    private String eventName;
    private String eventDate;
    private String eventTime;

    public Auditorium(int totalSeats) {
        this.totalSeats = Math.max(0, totalSeats);
        this.seatsOccupied = 0;
    }

    public void bookAuditorium(Scanner sc) {
        System.out.print("Event Name: ");
        this.eventName = sc.nextLine().trim();
        System.out.print("Event Date: ");
        this.eventDate = sc.nextLine().trim();
        System.out.print("Event Time: ");
        this.eventTime = sc.nextLine().trim();
        System.out.print("Number of participants: ");
        int requested = safeParseInt(sc.nextLine(), 0);
        if (requested <= totalSeats) {
            this.seatsOccupied = requested;
            System.out.println("Auditorium booked for " + eventName);
        } else {
            System.out.println("Not enough seats. Available: " + (totalSeats - seatsOccupied));
        }
    }

    public void eventDetails() {
        if (eventName == null || eventName.isEmpty()) System.out.println("No event booked yet.");
        else System.out.println("Event: " + eventName + " on " + eventDate + " at " + eventTime + " | Participants: " + seatsOccupied);
    }

    public void displaySeats() {
        System.out.println("Total Seats: " + totalSeats + " | Occupied: " + seatsOccupied +
                " | Available: " + (totalSeats - seatsOccupied));
    }

    private int safeParseInt(String s, int defaultValue) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return defaultValue; }
    }
}

/** Playground representation (Samuel) */
class Playground {
    private final String area;
    private boolean occupied;

    public Playground(String area) {
        this.area = area;
        this.occupied = false;
    }

    public void isOccupied() {
        System.out.println("Playground (" + area + ") is " + (occupied ? "occupied" : "free"));
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
}

/** Notice board with simple list of notices */
class NoticeBoard {
    private final List<String> newsList = new ArrayList<>();
    private final String inchargeName;

    public NoticeBoard(String inchargeName) {
        this.inchargeName = inchargeName;
    }

    public void display() {
        System.out.println("\n--- Notice Board (" + inchargeName + ") ---");
        if (newsList.isEmpty()) System.out.println("No news available.");
        else newsList.forEach(n -> System.out.println("- " + n));
    }

    public void addContent(String content) {
        if (content == null || content.isEmpty()) {
            System.out.println("Empty notice not added.");
            return;
        }
        newsList.add(content);
        System.out.println("Notice added successfully.");
    }
}

/* ===========================
   Employee hierarchy (Samuel)
   =========================== */

/** Abstract Employee */
abstract class Employee {
    private final String employeeId;
    private final String name;
    private final String departmentId;
    private double salary;

    public Employee(String employeeId, String name, double salary, String departmentId) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.departmentId = departmentId;
    }

    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getDepartmentId() { return departmentId; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    abstract void employeeDetails();
    abstract void checkIn();
    abstract void receiveSalary();
}

class Teacher extends Employee {
    public Teacher(String employeeId, String name, double salary, String departmentId) {
        super(employeeId, name, salary, departmentId);
    }

    @Override
    void employeeDetails() {
        System.out.println("Teacher: " + getName() + " | Dept: " + getDepartmentId() + " | Salary: " + getSalary());
    }

    @Override
    void checkIn() { System.out.println("Teacher " + getName() + " checked in."); }

    @Override
    void receiveSalary() { System.out.println("Teacher " + getName() + " received salary " + getSalary()); }
}

class SupportStaff extends Employee {
    public SupportStaff(String employeeId, String name, double salary, String departmentId) {
        super(employeeId, name, salary, departmentId);
    }

    @Override
    void employeeDetails() {
        System.out.println("Support Staff: " + getName() + " | Dept: " + getDepartmentId() + " | Salary: " + getSalary());
    }

    @Override
    void checkIn() { System.out.println("Support Staff " + getName() + " checked in."); }

    @Override
    void receiveSalary() { System.out.println("Support Staff " + getName() + " received salary " + getSalary()); }
}

/* ===========================
   Student hierarchy (Samuel)
   =========================== */

/** Abstract Student */
abstract class Student {
    private final String studentId;
    private final String name;
    private final String classId;
    private final String section;
    private final String busId;

    public Student(String studentId, String name, String classId, String section, String busId) {
        this.studentId = studentId;
        this.name = name;
        this.classId = classId;
        this.section = section;
        this.busId = busId;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getClassId() { return classId; }
    public String getSection() { return section; }
    public String getBusId() { return busId; }

    abstract void studentDetails();
    abstract void payFees();
}

class PrimaryStudent extends Student {
    public PrimaryStudent(String studentId, String name, String classId, String section, String busId) {
        super(studentId, name, classId, section, busId);
    }

    @Override
    void studentDetails() {
        System.out.println("Primary Student: " + getName() + " | Class: " + getClassId() + " | Section: " + getSection());
    }

    @Override
    void payFees() { System.out.println(getName() + " paid primary student fee."); }
}

class HigherSecondaryStudent extends Student {
    public HigherSecondaryStudent(String studentId, String name, String classId, String section, String busId) {
        super(studentId, name, classId, section, busId);
    }

    @Override
    void studentDetails() {
        System.out.println("Higher Secondary Student: " + getName() + " | Class: " + getClassId() + " | Section: " + getSection());
    }

    @Override
    void payFees() { System.out.println(getName() + " paid higher secondary student fee."); }
}

/* ===========================
   Bus (Samuel)
   =========================== */

class Bus {
    private final String busId;
    private final String driverId;
    private final String busNumber;
    private final List<String> areaList = new ArrayList<>();
    private final int capacity;

    public Bus(String busId, String driverId, String busNumber, int capacity) {
        this.busId = busId;
        this.driverId = driverId;
        this.busNumber = busNumber;
        this.capacity = Math.max(0, capacity);
    }

    public void busDetails() {
        System.out.println("Bus ID: " + busId + " | Bus No: " + busNumber + " | Capacity: " + capacity);
    }

    public void showSeats() {
        System.out.println("Bus " + busNumber + " has " + capacity + " seats.");
    }

    public void addArea(String area) {
        if (area != null && !area.isEmpty()) areaList.add(area);
    }
}
