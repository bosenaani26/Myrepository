package newmavenprojectpackage;

public class Singleinheritance {

	public void calsalary() {
		int wages= 2500;
        System.out.println("salary:"+wages);
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Singleinheritance SH = new Singleinheritance();
        SH.calsalary(); 

        Fulltime FT = new Fulltime();
        FT.calsalary();  
 
	}

}
class Fulltime extends Singleinheritance {
    public void calsalary() {
    	int wage =500;
        System.out.println("salary: "+wage *30);
    }
}
