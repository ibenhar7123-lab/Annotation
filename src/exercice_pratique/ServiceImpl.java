package exercice_pratique;

public class ServiceImpl implements Service {

	  @Loggable(prefix = "CALC")
	    @Override
	    public int additionner(int a, int b) {
	        return a + b;
	    }

	    @Loggable(prefix = "LENT")
	    @Override
	    public String traitementLent(String nom) throws InterruptedException {
	        Thread.sleep(300); 
	        return "Bonjour " + nom;
	    }

	    @Override
	    public void methodeSansLog() {
	        System.out.println("methodeSansLog exécutée (non journalisée)");
	    }

	    @Loggable 
	    @Override
	    public void echouer() {
	        throw new IllegalStateException("Erreur volontaire");
	    }
}
