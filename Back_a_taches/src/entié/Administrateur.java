package entié;

public class Administrateur {
    private int idAdministrateur;
    private String nomAdministrateur;
    private String emailAdministrateur;
    private String mdpAdministrateur;

    public Administrateur(int idAdministrateur, String nomAdministrateur, String emailAdministrateur, String mdpAdministrateur) {
        this.idAdministrateur = idAdministrateur;
        this.nomAdministrateur = nomAdministrateur;
        this.emailAdministrateur = emailAdministrateur;
        this.mdpAdministrateur = mdpAdministrateur;
    }

    // GETTERS
    public int getIdAdministrateur() { return idAdministrateur; }
    public String getNomAdministrateur() { return nomAdministrateur; }
    public String getEmailAdministrateur() { return emailAdministrateur; }
    public String getMdpAdministrateur() { return mdpAdministrateur; }

    // SETTERS
    public void setIdAdministrateur(int idAdministrateur) { this.idAdministrateur = idAdministrateur; }
    public void setNomAdministrateur(String nomAdministrateur) { this.nomAdministrateur = nomAdministrateur; }
    public void setEmailAdministrateur(String emailAdministrateur) { this.emailAdministrateur = emailAdministrateur; }
    public void setMdpAdministrateur(String mdpAdministrateur) { this.mdpAdministrateur = mdpAdministrateur; }
}