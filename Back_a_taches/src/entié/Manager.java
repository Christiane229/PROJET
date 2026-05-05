package entié;

public class Manager {
    private int idManager;
    private String nomManager;
    private String emailManager;
    private String mdpManager;

    public Manager(int idManager, String nomManager, String emailManager, String mdpManager) {
        this.idManager = idManager;
        this.nomManager = nomManager;
        this.emailManager = emailManager;
        this.mdpManager = mdpManager;
    }

    // GETTERS
    public int getIdManager() { return idManager; }
    public String getNomManager() { return nomManager; }
    public String getEmailManager() { return emailManager; }
    public String getMdpManager() { return mdpManager; }

    // SETTERS
    public void setIdManager(int idManager) { this.idManager = idManager; }
    public void setNomManager(String nomManager) { this.nomManager = nomManager; }
    public void setEmailManager(String emailManager) { this.emailManager = emailManager; }
    public void setMdpManager(String mdpManager) { this.mdpManager = mdpManager; }
}