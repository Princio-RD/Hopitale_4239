-- Compte administrateur pour le CRUD patient
-- Telephone : 0000000000 / Mot de passe : admin
INSERT INTO utilisateur (nom, prenom, adresse, genre, telephone, mdp, role)
VALUES ('Admin', 'Hopital', 'Hopital', 'homme', '0000000000', 'admin', 'ADMIN')
ON CONFLICT DO NOTHING;
