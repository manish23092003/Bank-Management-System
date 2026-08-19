class employ{
    String empname;
    int empid;
    String empdep;
    int empsal;
    void empdisplay(String name,int empid,String empdep,int empsal)
    {
        System.out.println("Employee name: "+name);
        System.out.println("Employee id: "+empid);
        System.out.println("Employee Department: "+empdep);
        System.out.println("Employee Salary: "+empsal);

    }
}
class employee {
    public static void main(String[] args) {
        employ ee = new employ();
        ee.empdisplay("Rakesh", 123, "sales",20000);
        System.out.println("new branch");
        System.out.println("new branch");
    }
}