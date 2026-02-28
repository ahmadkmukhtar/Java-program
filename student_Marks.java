package Ass;
import java.util.Scanner;

interface Result{
	void display();
}
class student{
	int total_sub;
	public student(int total_sub) {
		this.total_sub= total_sub;
	}
}
public class student_Marks extends student implements Result {
	int total=0;
	int[] Marks;
	public student_Marks(int total_sub){
		super(total_sub);
		Marks=new int [total_sub];
	}
	public void inputMarks(Scanner sc) {
		for (int i =0;i<Marks.length;i++) {
			if (i<0 || i>100) {
				System.out.println("Invalid Input Marks must Between 0 to 100");
				break;
			}
			else {
				System.out.print("Enter Marks for Subject"+(i+1)+": ");
				Marks[i]=sc.nextInt();
			}
		}
		for (int m:Marks)
			total+=m;
	}
	public void display() {
		System.out.println("Total marks of the student is: "+total);
		System.out.println("Average  marks of the student is: "+(float)total/Marks.length);
	}
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Total Subjects:");
	int total_sub = sc.nextInt();
	student_Marks std1 = new student_Marks(total_sub);
	std1.inputMarks(sc);
	std1.display();
	sc.close();
	}
}