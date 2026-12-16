class Institution {
    String name;
    String location;
    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution object is created");
    }

    // Cleanup method
    protected void finalize() {
        System.out.println("Institution object is destroyed");
    }
}

class College extends Institution {
    String affiliatedUniversity;
    int departments;

    College(String name, String location,
            String affiliatedUniversity, int departments) {

        super(name, location);

        this.affiliatedUniversity = affiliatedUniversity;
        this.departments = departments;

        System.out.println("College object is created");
    }

    protected void finalize() {
        System.out.println("College object is destroyed");

        try {
            super.finalize();
        } catch (Throwable e) {
            System.out.println(e);
        }
    }
}

class Department extends College {
    String deptName;
    String hod;

    // Constructor of Department
    Department(String name, String location,
               String university, int departments,
               String deptName, String hod) {

        super(name, location, university, departments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department object is created");
    }

    protected void finalize() {
        System.out.println("Department object is destroyed");

        try {
            super.finalize();
        } catch (Throwable e) {
            System.out.println(e);
        }
    }
}

public class UniversityHierarchy {
    public static void main(String[] args) {

        Department d = new Department(
            "ABC Institution",
            "Chennai",
            "Anna University",
            10,
            "Computer Science",
            "Dr. Kumar"
        );

        System.out.println("\nDepartment Details:");
        System.out.println("Institution: " + d.name);
        System.out.println("Location: " + d.location);
        System.out.println("University: " + d.affiliatedUniversity);
        System.out.println("Departments: " + d.departments);
        System.out.println("Department: " + d.deptName);
        System.out.println("HOD: " + d.hod);

        d = null;
        System.gc();
    }
}
