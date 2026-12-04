package utility;

public class Person {
	private String name;
	private int age;
	public Person() {
	}
	public Person(String name, int age) throws Exception{
		char ch = name.charAt(0);
		if(ch >= 'A' && ch <= 'Z') {
			for(int i = 1 ;i<name.length();i++) {
				ch = name.charAt(i);
				if(!(ch >= 'a' && ch <='z')) {
					throw new Exception();
				}
			}
			this.name = name;
			
		}else {
			throw new Exception();
		}
		this.age = age;
	}
	
	
}
