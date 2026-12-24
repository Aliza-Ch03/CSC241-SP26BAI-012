pulic class Demo{
public static void main(String[] args){
Student s= new Student();
s.studentId = "CIIT/SP26-BAI-012/LHR";
s.name = "Aliza ";
s.completedCredits = 12;

s.addCredits(3);
s.addCredits(3,1);
System.out.ptintln(s.remianingCredits(130));
}
}