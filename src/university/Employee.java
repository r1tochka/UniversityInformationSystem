package university;

public abstract class Employee {
    private final int ssNo;
    private String name;
    private String email;
	private static int counter;

    protected Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        setName(name);
        setEmail(email);
        counter++;
    }

    public int getSsNo() { return ssNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public static int getCounter() { return counter; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Имя не может быть пустым");
        this.name = name;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) throw new IllegalArgumentException("E-mail не может быть пустым");
        this.email = email;
    }

    public abstract String getEmployeeType();

    @Override
    public String toString() {
        return getEmployeeType() + ": " + name + " (ssNo=" + ssNo + ", email=" + email + ")";
    }
}
