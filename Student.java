package Jdbc_Demo;

public class Student 
{
	int id;
	int roll;
	String name;
	float per;
	Student()
	{
		
	}
	public Student(int id, int roll, String name, float per) {
		super();
		this.id = id;
		this.roll = roll;
		this.name = name;
		this.per = per;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPer() {
		return per;
	}
	public void setPer(float per) {
		this.per = per;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", roll=" + roll + ", name=" + name + ", per=" + per + "]";
	}
	
	
}
