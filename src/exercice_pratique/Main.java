package exercice_pratique;

public class Main {
	  public static void main(String[] args) throws Exception {
	        Service service = AnnotationProcessor.traiter(new ServiceImpl(), Service.class);
	        System.out.println();

	        System.out.println("Résultat : " + service.additionner(5, 3));
	        System.out.println();

	        System.out.println("Résultat : " + service.traitementLent("Claude"));
	        System.out.println();

	        service.methodeSansLog();
	        System.out.println();

	        try {
	            service.echouer();
	        } catch (IllegalStateException e) {
	            System.out.println("Exception récupérée : " + e.getMessage());
	        }
	    }
}
