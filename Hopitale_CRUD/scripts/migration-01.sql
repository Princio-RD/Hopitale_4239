CREATE TABLE IF NOT EXISTS medecin (
    id_medecin SERIAL PRIMARY KEY,
    id_personne INTEGER NOT NULL UNIQUE,
    CONSTRAINT fk_medecin_personne 
        FOREIGN KEY (id_personne) REFERENCES utilisateur(id_personne) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS profession(
    id_profession SERIAL PRIMARY KEY,
    id_medecin INTEGER NOT NULL,
    CONSTRAINT fk_medecin_profession
        FOREIGN KEY (id_medecin) REFERENCES medecin (id_medecin) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS consultation(
    id_consultation SERIAL PRIMARY KEY,
    id_patient INTEGER NOT NULL,
    id_medecin INTEGER NOT NULL,
    maladie VARCHAR(200)
);

ALTER TABLE consultation
    ADD CONSTRAINT fk_consultation_patient
        FOREIGN KEY (id_patient) REFERENCES patients(id_patient) ON DELETE CASCADE;

ALTER TABLE consultation 
ADD CONSTRAINT fk_consultation_medecin 
FOREIGN KEY (id_medecin) REFERENCES medecin(id_medecin) ON DELETE CASCADE;