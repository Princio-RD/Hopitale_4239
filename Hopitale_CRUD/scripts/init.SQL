CREATE DATABASE hopitale;

\c hopitale;

CREATE TABLE IF NOT EXISTS utilisateur (
    id_personne SERIAL PRIMARY KEY,
    nom VARCHAR(20) NOT NULL,
    prenom VARCHAR(20),
    adresse VARCHAR(15),
    genre VARCHAR(15) CHECK (genre IN ('homme','femme')),
    telephone VARCHAR(15) NOT NULL UNIQUE,
    mdp VARCHAR(30) NOT NULL UNIQUE,
    role VARCHAR(10) NOT NULL DEFAULT 'PATIENT'
);

CREATE TABLE IF NOT EXISTS patients (
    id_patient SERIAL PRIMARY KEY,
    id_personne INTEGER NOT NULL UNIQUE,
    CONSTRAINT fk_patients_personne
        FOREIGN KEY (id_personne) REFERENCES utilisateur(id_personne) ON DELETE CASCADE
);




