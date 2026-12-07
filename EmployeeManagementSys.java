class Employee{
    private int id;
    private String name;
    private final double salary;

    Employee(int id,String name,double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int getE_id(){
        return id;
    }
    public String getE_name(){
        return name;
    }
    public double getE_salary(){
        return salary;
    }
    public void dis_Details(){
        System.out.println("Employee Details:");
        System.out.println("Id : "+getE_id());
        System.out.println("Name : " +getE_name());
        System.out.println("Salary : "+getE_salary());
    }  
}
class Manager extends Employee{
    static String dept;

    public Manager(int id,String name,double salary,String dept) {
        super(id, name, salary);
        this.dept=dept;
        
    }
    public static void main(String[] args) {
        Manager m = new Manager(101, "John", 56500, "It");
        m.dis_Details();
        System.out.println("Dept : "+dept);
    }
}
