--liquibase formatted sql

--changeset alfred:001-demande-achat
CREATE SEQUENCE demande_achat_numero_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE demande_achat (
    id                       BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    numero                   VARCHAR(20)   NOT NULL UNIQUE,
    service_demandeur        VARCHAR(100)  NOT NULL,
    justification            VARCHAR(2000) NOT NULL,
    date_livraison_souhaitee DATE          NOT NULL,
    statut                   VARCHAR(30)   NOT NULL DEFAULT 'SOUMISE',
    cree_le                  TIMESTAMPTZ   NOT NULL DEFAULT now()
);

CREATE TABLE ligne_demande (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    demande_id  BIGINT        NOT NULL REFERENCES demande_achat(id) ON DELETE CASCADE,
    designation VARCHAR(200)  NOT NULL,
    quantite    INTEGER       NOT NULL CHECK (quantite > 0),
    prix_estime NUMERIC(14,2) CHECK (prix_estime >= 0)
);

CREATE INDEX idx_ligne_demande_demande_id ON ligne_demande (demande_id);

--rollback DROP TABLE ligne_demande;
--rollback DROP TABLE demande_achat;
--rollback DROP SEQUENCE demande_achat_numero_seq;