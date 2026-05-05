package entié;

public class Collaborateur {
    private int idCollaborateur;
    private String nomCollaborateur;
    private String emailCollaborateur;
    private String mdpCollaborateur;
    private int idManager;

    public Collaborateur(int idCollaborateur, String nomCollaborateur, String emailCollaborateur, String mdpCollaborateur, int idManager) {
        this.idCollaborateur = idCollaborateur;
        this.nomCollaborateur = nomCollaborateur;
        this.emailCollaborateur = emailCollaborateur;
        this.mdpCollaborateur = mdpCollaborateur;
        this.idManager = idManager;
    }

    // GETTERS
    public int getIdCollaborateur() { return idCollaborateur; }
    public String getNomCollaborateur() { return nomCollaborateur; }
    public String getEmailCollaborateur() { return emailCollaborateur; }
    public String getMdpCollaborateur() { return mdpCollaborateur; }
    public int getIdManager() { return idManager; }

    // SETTERS
    public void setIdCollaborateur(int idCollaborateur) { this.idCollaborateur = idCollaborateur; }
    public void setNomCollaborateur(String nomCollaborateur) { this.nomCollaborateur = nomCollaborateur; }
    public void setEmailCollaborateur(String emailCollaborateur) { this.emailCollaborateur = emailCollaborateur; }
    public void setMdpCollaborateur(String mdpCollaborateur) { this.mdpCollaborateur = mdpCollaborateur; }
    public void setIdManager(int idManager) { this.idManager = idManager; }
}