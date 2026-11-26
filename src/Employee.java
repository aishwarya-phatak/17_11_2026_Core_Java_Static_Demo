public class Employee {
    private int empId;
    private String empName;
    private String empCity;
    private static String organizationName = "TCS";

    Employee(){
        this.empId = 12314;
        this.empName = "Omkar";
        this.empCity = "Pune";
    }

    Employee(int empId, String empName, String empCity){
        this.empId = empId;
        this.empName = empName;
        this.empCity = empCity;
    }

    public int getEmpId() {
        return empId;
    }

    //only static methods can access static data members
    public static String getOrganizationName() {
        return organizationName;
    }

    public String getEmpName() {
        return empName;
    }

    public String getEmpCity() {
        return empCity;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public void setEmpCity(String empCity) {
        this.empCity = empCity;
    }

    //only static methods can access static data members
    public static void setOrganizationName(String organizationName) {
        Employee.organizationName = organizationName;
    }

    //non-static methods -- can access static as well as non-static data members
    public void displayEmployeeDetails(){
        IO.println("DisplayEmployeeDetails method is called"
                + "\n emp id : " + empId
                + "\n emp name : " + empName
                + "\n emp city : " + empCity
                + "\n organization name : " + organizationName);
    }

//    public static void display(){
//        IO.println("Display method of Employee called" +
//                " \n organization name : " +
//                organizationName);
//    }
    
}