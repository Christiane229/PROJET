-- TABLE MANAGER
CREATE TABLE manager (
    id_Manager SERIAL PRIMARY KEY,
    nom_Manager VARCHAR(100),
    email_Manager VARCHAR(100),
    mdp_Manager VARCHAR(100)
);

-- TABLE ADMINISTRATEUR
CREATE TABLE administrateur (
    id_Administrateur SERIAL PRIMARY KEY,
    nom_Administrateur VARCHAR(100),
    email_Administrateur VARCHAR(100),
    mdp_Administrateur VARCHAR(100)
);

-- TABLE COLLABORATEUR
CREATE TABLE collaborateur (
    id_Collaborateur SERIAL PRIMARY KEY,
    nom_Collaborateur VARCHAR(100),
    email_Collaborateur VARCHAR(100),
    mdp_Collaborateur VARCHAR(100),
    id_Manager INT REFERENCES manager(id_Manager)
);

-- TABLE TACHE
CREATE TABLE tache (
    id_Tache SERIAL PRIMARY KEY,
    nom_Tache VARCHAR(100),
    description TEXT,
    id_Collaborateur INT REFERENCES collaborateur(id_Collaborateur),
    id_Manager INT REFERENCES manager(id_Manager)
);
-- Voir si tout tes tables sont la 
SELECT * From manager ;
SELECT * From administrateur ;
SELECT * From collaborateur ;
SELECT * From tache ;
-- AJOUT
INSERT INTO manager(nom_Manager,email_Manager,mdp_Manager)
VALUES ('Paul','paul@gmail.com','1234');
-- AJOUT administration
INSERT INTO administrateur(nom_Administrateur,email_Administrateur,mdp_Administrateur)
VALUES ('Admin','admin@gmail.com','admin123');
-- AJOUT Collaborateur
INSERT INTO collaborateur(nom_Collaborateur,email_Collaborateur,mdp_Collaborateur,id_Manager)
VALUES ('Jean','jean@gmail.com','1234',1);
-- AJOUT Tache 
INSERT INTO tache(nom_Tache,description,id_Collaborateur,id_Manager)
VALUES ('Rapport','Faire le rapport mensuel',1,1);
-- Vérife que les donnees sont bien mis 
SELECT * FROM manager;
SELECT * FROM administrateur;
SELECT * FROM collaborateur;
SELECT * FROM tache;
-- Eviter d'avoie 2 email
ALTER TABLE manager
ADD CONSTRAINT unique_email_manager UNIQUE(email_Manager);

ALTER TABLE administrateur
ADD CONSTRAINT unique_email_admin UNIQUE(email_Administrateur);

ALTER TABLE collaborateur
ADD CONSTRAINT unique_email_collab UNIQUE(email_Collaborateur);
-- Modifier 
UPDATE manager
SET nom_Manager='Pierre'
WHERE id_Manager=1;

UPDATE collaborateur
SET email_Collaborateur='jean_new@gmail.com'
WHERE id_Collaborateur=1;

UPDATE tache
SET nom_Tache='Rapport final'
WHERE id_Tache=1;
-- DELETE 
DELETE FROM tache
WHERE id_Tache=1;

DELETE FROM collaborateur
WHERE id_Collaborateur=1;

DELETE FROM tache WHERE id_Manager = 1;
DELETE FROM collaborateur WHERE id_Manager = 1;
DELETE FROM manager WHERE id_Manager = 1;
SELECT * FROM manager;
SELECT * FROM collabor;
