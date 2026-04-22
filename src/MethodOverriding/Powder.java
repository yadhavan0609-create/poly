package MethodOverriding;

public class Powder extends Private{
	public void gun() {
		System.out.println("bk");	
	}
	public static void main(String[] args) {
		Private o = new Private();
		o.gun();
	
	}
	}

