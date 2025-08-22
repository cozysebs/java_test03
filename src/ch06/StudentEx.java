package ch06;

public class StudentEx {

	public static void main(String[] args) {
		System.out.println(Student.sno);
		
		Student s1 = new Student();
		s1.display();
		s1.setName("홍길동");
		s1.setMajor("컴공");
		s1.display();
		s1.changeMajor("인공지능 개발");
		
		Student s2 = new Student("김철수", "수학");
		s2.display();
		Student s3 = new Student("이길동", "IT융합");
		s3.display();
		Student s4 = new Student("이길동", "IT융합");
		s4.display();
		
		System.out.println(s1.getName()+"의 전공이 "+s1.getMajor()+"로 변경되었습니다.");
		System.out.println(s2.getName()+"의 학번은 "+s2.getSno()+"이고, 전공은 "+s2.getMajor()+"입니다.");
	}
	

}
