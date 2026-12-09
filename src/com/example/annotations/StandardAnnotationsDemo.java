package com.example.annotations;

public class StandardAnnotationsDemo {
	 @Deprecated
	    public void ancienneMethode() {
	        System.out.println("Méthode obsolète");
	    }
	    
	    @Override
	    public String toString() {
	        return "StandardAnnotationsDemo";
	    }
	    
	    public static void main(String[] args) {
	        StandardAnnotationsDemo demo = new StandardAnnotationsDemo();
	        demo.ancienneMethode(); // Avertissement dans l'IDE
	        System.out.println(demo);
	    }
}
