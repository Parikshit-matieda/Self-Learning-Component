class Employee
{
      private String id;
      private String name;
      private String department;
      private int salary;
      private boolean emp;
      static private int cnt=0;
    Employee(){}
      Employee(String Id,String name)
      {
        this.id=Id;
        this.name=name;
       
      }
      
      Employee(String Id,String name,String department,int Salary,boolean employee)
      {
                 this(Id,name);
                 this.department=department;
                 this.salary=salary;
                 emp=employee;
                 cnt++;
                 if(this.emp==true)
                 {
                    System.err.println("IS CONTRACT");
                 }
                 else{
                      System.err.println("IS NOT CONTRACT");    
                 }

      }
     public void Displayemployee()
      {
        System.out.println("id"+id);
         System.out.println("name"+name);
          System.out.println("department"+department);
           System.out.println("salary"+salary);

      }
     public void calulatetax()
     {
        if(this.salary<=2000)
        {
        System.out.println("tax is"+salary/10);
        }

     }
     public String getid()
     {
      return id;
     }
     public void putid(String ID)
     {
           this.id=ID;
     }
     public String getname()
     {
      return name;
     }
     public void putname(String naame)
     {
        this.name=naame;
     }
   

}
  