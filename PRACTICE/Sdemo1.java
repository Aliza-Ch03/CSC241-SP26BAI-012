public class Sdemo1{

	public static void main(String args[]){
		Student a=new Student();
		Student b=a;
		a.completedCredits=6;
		System.out.println(a.completedCredits);

		System.out.println(b.completedCredits);
		Student c=new Student();
		
		a.completedCredits=12;
                 c.completedCredits=a.completedCredits;
		System.out.println(a.completedCredits);
		System.out.println(c.completedCredits);






	}

}