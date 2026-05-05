package entié;

public class Tache {
    private int idTache;
    private String nomTache;
    private String description;
    private int idCollaborateur;
    private int idManager;

    public Tache(int idTache, String nomTache, String description, int idCollaborateur, int idManager) {
        this.idTache = idTache;
        this.nomTache = nomTache;
        this.description = description;
        this.idCollaborateur = idCollaborateur;
        this.idManager = idManager;
    }

    // GETTERS
    public int getIdTache() { return idTache; }
    public String getNomTache() { return nomTache; }
    public String getDescription() { return description; }
    public int getIdCollaborateur() { return idCollaborateur; }
    public int getIdManager() { return idManager; }

    // SETTERS
    public void setIdTache(int idTache) { this.idTache = idTache; }
    public void setNomTache(String nomTache) { this.nomTache = nomTache; }
    public void setDescription(String description) { this.description = description; }
    public void setIdCollaborateur(int idCollaborateur) { this.idCollaborateur = idCollaborateur; }
    public void setIdManager(int idManager) { this.idManager = idManager; }
}