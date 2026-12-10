package singleLevel_Inheritance;

//Parent class
class Animal2 {
 void sound() {
     System.out.println("Animal makes a sound");
 }
}

//child class
class Dog2 extends Animal2 {
 void sound() {
     System.out.println("Dog barks");
 }
}

//child class
class Cat extends Animal2 {
 void sound() {
     System.out.println("Cat meows");
 }
}

//child class
class Cow extends Animal2 {
 void sound() {
     System.out.println("Cow moos");
 }
}
public class Multi_lvl_Inheri {

	public static void main(String[] args) {
		Animal2 a=new Animal2();
			a.sound();

		Dog2 dog1=new Dog2();
		dog1.sound();
		
		a=new Dog2();
		a.sound();
	
		a=new Cow();
		a.sound();
	}
}