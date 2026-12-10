package singleLevel_Inheritance;

 class Animal {
			void eats() {
				System.out.println("Animal Eats");
			}
			
			void walks() {
				System.out.println("Animal Walks");
			}
			
}
class Duck extends Animal{
	void sound() {
		System.out.println("Duck sounds,Quack-Quack");
	}
}

public class Sgl_inheri {
	public static void main(String args[]) {
		
		Duck obj1=new Duck();
		obj1.eats();
		obj1.walks();
		obj1.sound();
	}
}