DROP TABLE IF EXISTS essai_ligne_demande;
DROP TABLE IF EXISTS essai_demande_achat;


-- en 1er lieu création des tables
CREATE TABLE essai_demande_achat (
    id                       BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    numero                   VARCHAR(20)  NOT NULL UNIQUE,
    service_demandeur        VARCHAR(100) NOT NULL,
    justification            TEXT         NOT NULL,
    date_livraison_souhaitee DATE         NOT NULL,
    statut                   VARCHAR(30)  NOT NULL DEFAULT 'SOUMISE',
    cree_le                  TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE essai_ligne_demande (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    demande_id  BIGINT        NOT NULL REFERENCES essai_demande_achat(id) ON DELETE CASCADE,
    designation VARCHAR(200)  NOT NULL,
    quantite    INTEGER       NOT NULL CHECK (quantite > 0),
    prix_estime NUMERIC(14,2)
);

-- insertion des data valides
INSERT INTO essai_demande_achat (numero, service_demandeur, justification, date_livraison_souhaitee)
VALUES ('DA-2026-0001', 'Scolarite', 'Rentrée académique : fournitures de bureau', '2027-01-15');

INSERT INTO essai_ligne_demande (demande_id, designation, quantite, prix_estime)
VALUES (1, 'Ramette de papier A4', 50, 3500.00),
       (1, 'Cartouche d''encre HP', 8, 25000.00);

-- lecture acvec jointure
SELECT d.numero, d.service_demandeur, l.designation, l.quantite, l.prix_estime
FROM essai_demande_achat d
JOIN essai_ligne_demande l ON l.demande_id = d.id;

-- tests (les trois commandes la ne doivent pas work)
INSERT INTO essai_ligne_demande (demande_id, designation, quantite) VALUES (1, 'Stylo', -5);
INSERT INTO essai_ligne_demande (demande_id, designation, quantite) VALUES (999, 'Stylo', 5);
INSERT INTO essai_demande_achat (numero, service_demandeur, justification, date_livraison_souhaitee)
VALUES ('DA-2026-0001', 'Comptabilité', 'Doublon', '2027-02-01');