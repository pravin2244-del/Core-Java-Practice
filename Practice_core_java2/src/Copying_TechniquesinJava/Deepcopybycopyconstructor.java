package Copying_TechniquesinJava;

public class Deepcopybycopyconstructor {
	
	public static void main(String[] args)
	{
		Project project = new Project("***Student Management System***");
		
		Company com = new Company("vipro",300,"Java_developer",project);
		
		System.out.println("Company1:"+com.name);
		
		Company com2 = new Company(com);
		
		System.out.println("Company2:"+com2.name);
		
		System.out.println("=========================================");
		System.out.println("changing the name of companytwo.......");
		
		com2.name = "Infoysis";
		
		System.out.println("Compoany1:"+com.name);
		
		System.out.println("Company2:"+com2.name);
		
		System.out.println("========================================");
		
		System.out.println("Company1_project:"+com.project.projectname);
		
		System.out.println("Company2_project:"+com2.project.projectname);
		
		System.out.println("============================================");
		
		System.out.println("changing the project of company2......");
		
		com2.project.projectname = "***Employee Management System***";
		
        System.out.println("Company1_project:"+com.project.projectname);
		
		System.out.println("Company2_project:"+com2.project.projectname);
		
		
	}

}

class Company
{
   String name;
   int employee;
   String highiring;
   Project project;
   
    public Company(String name, int employee, String highiring,Project project)
    {
   
	this.name = name;
	this.employee = employee;
	this.highiring = highiring;
	this.project = project;
    }
	
	public Company(Company company)
	{
		this.name = company.name;
		this.employee = company.employee;
		this.highiring = company.highiring;
		
		this.project = new Project(company.project);
		
	}

}

class Project
{
	String projectname;

	public Project(String projectname) {
		
		this.projectname = projectname;
	}
	
	public Project(Project project)
	{
		this.projectname = project.projectname;
	}
	
}




