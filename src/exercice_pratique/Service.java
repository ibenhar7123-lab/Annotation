package exercice_pratique;

public interface Service {
	 int additionner(int a, int b);

	    String traitementLent(String nom) throws InterruptedException;

	    void methodeSansLog();

	    void echouer();
}
