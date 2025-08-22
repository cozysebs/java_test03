package ch06_test;

public class Phone {
	// 필드에 private 걸면 sc로 입력 어떻게 받음?
	private String name, tel;
	
	public Phone(String name, String tel) {
		this.name = name;
		this.tel = tel;
	}
	public Phone() {}
	
	public String getName() {
		return name;
	}
	public String getTel() {
		return tel;
	}
}
