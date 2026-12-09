package exercice_pratique;


	import java.lang.reflect.Method;
	import java.util.ArrayList;
	import java.util.List;

	
	public class AnnotationProcessor {

	    public static List<Method> detecter(Class<?> classe) {
	        List<Method> resultat = new ArrayList<>();
	        for (Method m : classe.getDeclaredMethods()) {
	            if (m.isAnnotationPresent(Loggable.class)) {
	                resultat.add(m);
	            }
	        }
	        return resultat;
	    }

	    public static void afficher(Class<?> classe) {
	        System.out.println("Méthodes @Loggable de " + classe.getSimpleName() + " :");
	        for (Method m : detecter(classe)) {
	            Loggable l = m.getAnnotation(Loggable.class);
	            System.out.println("  - " + m.getName() + " (prefix = \"" + l.prefix() + "\")");
	        }
	    }

	  
	    public static <T> T traiter(T objet, Class<T> interfaceCible) {
	        afficher(objet.getClass());
	        return LoggerProxy.creer(objet, interfaceCible);
	    }
}

