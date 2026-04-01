DROP DATABASE IF EXISTS collectors;


CREATE DATABASE collectors;
USE collectors;


DROP USER IF EXISTS 'collectorsUser'@'localhost';
CREATE USER 'collectorsUser'@'localhost' IDENTIFIED BY 'collectorsPwd';
GRANT SELECT,INSERT,UPDATE,DELETE,EXECUTE ON collectors.* TO 'collectorsUser'@'localhost';


CREATE TABLE collezionista (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    nickname VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE
);


CREATE TABLE collezione (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL UNIQUE,
    visibilita ENUM('Pubblica', 'Privata', 'Condivisa') NOT NULL,
    ID_collezionista INTEGER UNSIGNED NOT NULL,
    CONSTRAINT collezione_collezionista FOREIGN KEY (ID_collezionista)
        REFERENCES collezionista (ID)
        ON DELETE CASCADE ON UPDATE CASCADE
);


CREATE TABLE condivisa (
    ID_collezionista INTEGER UNSIGNED NOT NULL,
    ID_collezione INTEGER UNSIGNED NOT NULL,
    CONSTRAINT condivisa_collezionista FOREIGN KEY (ID_collezionista)
        REFERENCES collezionista (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT condivisa_collezione FOREIGN KEY (ID_collezione)
        REFERENCES collezione (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    PRIMARY KEY (ID_collezionista , ID_collezione)
);


CREATE TABLE genere (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(50) NOT NULL UNIQUE
);


CREATE TABLE infoMusicista (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    nomeArte VARCHAR(100) NOT NULL UNIQUE,
    biografia VARCHAR(1000) NOT NULL,
    partiture INTEGER UNSIGNED
);


CREATE TABLE musicista (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    pIVA BIGINT UNSIGNED NOT NULL UNIQUE,
    nome VARCHAR(100) NOT NULL,
    cognome VARCHAR(100) NOT NULL,
    data_nascita DATE NOT NULL,
    luogo_nascita VARCHAR(100) NOT NULL,
    tipo SET('Cantante', 'Strumentista', 'Compositore') NOT NULL,
    ID_infoMusicista INTEGER UNSIGNED NOT NULL,
    CONSTRAINT musicista_infoMusicista FOREIGN KEY (ID_infoMusicista)
        REFERENCES infoMusicista (ID)
        ON DELETE CASCADE ON UPDATE CASCADE
);


CREATE TABLE disco (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    titolo VARCHAR(100) NOT NULL,
    formato ENUM('Digitale', 'Vinile', 'CD') NOT NULL,
    anno INTEGER UNSIGNED NOT NULL,
    barcode VARCHAR(20),
    ID_musicista INTEGER UNSIGNED NOT NULL,
    ID_genere INTEGER UNSIGNED NOT NULL,
    CONSTRAINT disco_musicista FOREIGN KEY (ID_musicista)
        REFERENCES musicista (ID)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT disco_genere FOREIGN KEY (ID_genere)
        REFERENCES genere (ID)
        ON DELETE RESTRICT ON UPDATE CASCADE
);


CREATE TABLE include (
    ID_collezione INTEGER UNSIGNED NOT NULL,
    ID_disco INTEGER UNSIGNED NOT NULL,
    numero_doppioni INTEGER UNSIGNED NOT NULL,
    stato ENUM('Nuovo', 'Usato') NOT NULL,
    CONSTRAINT include_collezione FOREIGN KEY (ID_collezione)
        REFERENCES collezione (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT include_disco FOREIGN KEY (ID_disco)
        REFERENCES disco (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    PRIMARY KEY (ID_collezione , ID_disco , stato)
);


CREATE TABLE immagine (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    `file` VARCHAR(500) NOT NULL,
    categoria ENUM('Copertina', 'Retro', 'Interno') NOT NULL,
    annotazione VARCHAR(400),
    ID_disco INTEGER UNSIGNED NOT NULL,
    CONSTRAINT immagine_disco FOREIGN KEY (ID_disco)
        REFERENCES disco (ID)
        ON DELETE CASCADE ON UPDATE CASCADE
);


CREATE TABLE etichettaDiscografica (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    pIVA BIGINT UNSIGNED NOT NULL UNIQUE,
    nome VARCHAR(100) NOT NULL,
    fondatore VARCHAR(100) NOT NULL,
    anno_fondazione INTEGER UNSIGNED NOT NULL,
    anno_chiusura INTEGER UNSIGNED
);


CREATE TABLE distribuito (
    ID_disco INTEGER UNSIGNED NOT NULL,
    ID_etichetta INTEGER UNSIGNED NOT NULL,
    CONSTRAINT distribuito_disco FOREIGN KEY (ID_disco)
        REFERENCES disco (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT distribuito_etichetta FOREIGN KEY (ID_etichetta)
        REFERENCES etichettaDiscografica (ID)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    PRIMARY KEY (ID_disco , ID_etichetta)
);


CREATE TABLE traccia (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    ISRC VARCHAR(15) NOT NULL,
    titolo VARCHAR(100) NOT NULL,
    durata TIME NOT NULL,
    testo VARCHAR(1000),
    ID_disco INTEGER UNSIGNED NOT NULL,
    CONSTRAINT traccia_disco FOREIGN KEY (ID_disco)
        REFERENCES disco (ID)
        ON DELETE CASCADE ON UPDATE CASCADE
);


CREATE TABLE realizza (
    ID_musicista INTEGER UNSIGNED NOT NULL,
    ID_traccia INTEGER UNSIGNED NOT NULL,
    CONSTRAINT realizza_musicista FOREIGN KEY (ID_musicista)
        REFERENCES musicista (ID)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT realizza_traccia FOREIGN KEY (ID_traccia)
        REFERENCES traccia (ID)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    PRIMARY KEY (ID_musicista , ID_traccia)
);


CREATE TABLE strumento (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(50) NOT NULL,
    estensione_vocale VARCHAR(50)
);


CREATE TABLE suona (
    ID_musicista INTEGER UNSIGNED NOT NULL,
    ID_strumento INTEGER UNSIGNED NOT NULL,
    CONSTRAINT suona_musicista FOREIGN KEY (ID_musicista)
        REFERENCES musicista (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT suona_strumento FOREIGN KEY (ID_strumento)
        REFERENCES strumento (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    PRIMARY KEY (ID_musicista , ID_strumento)
);