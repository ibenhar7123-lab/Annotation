package com.example.annotations.validation;

public class Utilisateur {
	 @NotNull
	    @Length(min = 3, max = 50)
	    private String nom;
	    
	    @NotNull
	    private String email;
	    
	    @Length(min = 8)
	    private String motDePasse;
	    
	    // Constructeurs, getters et setters
	    public Utilisateur(String nom, String email, String motDePasse) {
	        this.nom = nom;
	        this.email = email;
	        this.motDePasse = motDePasse;
	    }
	    
	    // Getters et Setters
	    public String getNom() { return nom; }
	    public void setNom(String nom) { this.nom = nom; }
	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }
	    public String getMotDePasse() { return motDePasse; }
	    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
}
