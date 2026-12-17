package vo;

public class PersonVO {
	
	private String name, tel;
	private int age;
	
	public PersonVO( String name, String tel, int age ) {
		System.out.println("PersonVO의 파라미터를 받는 생성자");
		this.name = name;
		this.tel = tel;
		this.age = age;
	}
	
	public PersonVO() {
		System.out.println("---PersonVO의 생성자---");
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		System.out.println(name + " : setName()");
		this.name = name;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

}
