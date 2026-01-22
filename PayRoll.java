import java.util.*;

class PayRoll {
    
    private List<Employee> emplist;

    public PayRoll(){
        emplist = new ArrayList<>();
    }

    public void addEmp(Employee emp){
        emplist.add(emp);
    }

    public void removeEmp(int id){
        Employee empToRem = null;
        for(Employee emp : emplist){
            if(emp.getId() == id){
                empToRem = emp;
                break;
            }
        }

        emplist.remove(empToRem);
    }

    public void display(Employee emp){
        System.out.println(emp);
    }
}