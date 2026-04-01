USE collectors;

DELETE FROM collezionista;
DELETE FROM collezione;
DELETE FROM condivisa;
DELETE FROM genere;
DELETE FROM infoMusicista;
DELETE FROM musicista;
DELETE FROM disco;
DELETE FROM include;
DELETE FROM immagine;
DELETE FROM etichettaDiscografica;
DELETE FROM distribuito;
DELETE FROM traccia;
DELETE FROM realizza;
DELETE FROM strumento;
DELETE FROM suona;


-- Collezionisti.
INSERT INTO `collezionista`
VALUES (1, 'mario_rossi', 'mario_rossi@gmail.com');

INSERT INTO `collezionista`
VALUES (2, 'giuseppe_mori1', 'mori_giuseppe@icloud.com');

INSERT INTO `collezionista`
VALUES (3, 'beatricedicarlo1991', 'labea1991@icloud.com');

INSERT INTO `collezionista`
VALUES (4, 'admin', 'admin');


-- Collezioni.
INSERT INTO `collezione`
VALUES (1, 'Collezione estate 2023', 'Pubblica', 1);

INSERT INTO `collezione`
VALUES (2, 'Collezione inverno 2023', 'Pubblica', 3);

INSERT INTO `collezione`
VALUES (3, 'Collezione autunno 2023', 'Privata', 2);

INSERT INTO `collezione`
VALUES (4, 'Collezione primavera 2024', 'Condivisa', 2);


-- Collezioni condivise.
INSERT INTO `condivisa`
VALUES (1, 4);


-- Generi.
INSERT INTO `genere`
VALUES (1, 'Pop');

INSERT INTO `genere`
VALUES (2, 'Jazz');

INSERT INTO `genere`
VALUES (3, 'Classica');

INSERT INTO `genere`
VALUES (4, 'Rock');


-- Altre informazioni sui musicisti.
INSERT INTO `infoMusicista`
VALUES (1, "Giovanni Allevi", "Giovanni Allevi è un pianista, compositore, scrittore e direttore d'orchestra italiano. Si è formato presso il conservatorio Francesco Morlacchi di Perugia e il conservatorio Giuseppe Verdi a Milano.", 20);

INSERT INTO `infoMusicista`
VALUES (2, "Lady Gaga", "Lady Gaga, pseudonimo di Stefani Joanne Angelina Germanotta, è una cantautrice, compositrice, attrice e attivista statunitense. Artista camaleontica, conosciuta per i modi eccentrici, trae il proprio nome d'arte dal brano Radio Ga Ga dei Queen.", 50);

INSERT INTO `infoMusicista`
VALUES (3, "Annalisa", "Annalisa Scarrone, nota semplicemente come Annalisa, è una cantautrice italiana. Dopo alcune esperienze nell'ambito musicale con due gruppi, è divenuta nota come cantante solista nel 2011.", 30);

INSERT INTO `infoMusicista`
VALUES (4, "Hilary Hahn", "Hilary Hahn è una violinista statunitense. Universalmente ritenuta una virtuosa di questo strumento, ha vinto tre Premi Grammy e numerosi altri premi. Parla inglese, tedesco, francese e giapponese.", NULL);

INSERT INTO `infoMusicista`
VALUES (5, "Bach", "Johann Sebastian Bach è stato un compositore tedesco del periodo barocco, 17° Thomaskantor di Lipsia dal 1723 alla morte.", 100);


-- Musicisti.
INSERT INTO `musicista`
VALUES (1, 00367934510, 'Stefani Joanne Angelina', 'Germanotta', '1986-03-28', 'New York', 'Cantante,Compositore', 2);

INSERT INTO `musicista`
VALUES (2, 02958499017, 'Annalisa', 'Scarrone', '1985-08-05', 'Savona', 'Cantante,Compositore', 3);

INSERT INTO `musicista`
VALUES (3, 08801039299, 'Giovanni', 'Allevi', '1969-04-09', 'Ascoli Piceno', 'Compositore', 1);

INSERT INTO `musicista`
VALUES (4, 07677123103, 'Hilary', 'Hahn', '1979-11-27', 'Lexington', 'Strumentista', 4);

INSERT INTO `musicista`
VALUES (5, 05849392291, 'Johann Sebastian', 'Bach', '1685-03-31', 'Eisenach', 'Compositore', 5);


-- Dischi.
INSERT INTO `disco`
VALUES (1, 'ARTPOP', 'CD', 2013, '4988005794604', 1, 1);

INSERT INTO `disco`
VALUES (2, 'Composizioni', 'CD', 2003, '4029758522929', 3, 2);

INSERT INTO `disco`
VALUES(3, '6 Violin Sonatas and Partitas (No. 2)', 'Vinile', 1720, NULL, 5, 3);

INSERT INTO `disco`
VALUES(4, '6 Violin Sonatas and Partitas (No. 2)', 'CD', 1720, NULL, 5, 3);


-- Include.
INSERT INTO `include`
VALUES (2, 1, 0, 'Nuovo');

INSERT INTO `include`
VALUES (2, 3, 0, 'Nuovo');

INSERT INTO `include`
VALUES (3, 1, 0, 'Usato');


-- Immagini.
INSERT INTO `immagine`
VALUES (1, 'file:src/main/resources/immagini/copertine_dischi/artpop.jpg', 'Copertina', 'ARTPOP', 1);

INSERT INTO `immagine`
VALUES (2, 'file:src/main/resources/immagini/copertine_dischi/composizioni.jpg', 'Copertina', 'Composizioni', 2);

INSERT INTO `immagine`
VALUES (3, 'file:src/main/resources/immagini/copertine_dischi/6_violin_sonatas_and_partitas_no2.png', 'Copertina', NULL, 3);

INSERT INTO `immagine`
VALUES (4, 'file:src/main/resources/immagini/copertine_dischi/6_violin_sonatas_and_partitas_no2.png', 'Copertina', NULL, 4);


-- Etichette discografiche.
INSERT INTO `etichettaDiscografica`
VALUES (1, 02569795021, 'Interscope Records', 'Jimmy Iovine', 1990, NULL);

INSERT INTO `etichettaDiscografica`
VALUES (2, 04839209118, 'Virgin Records', 'Richard Branson', 1972, NULL);

INSERT INTO `etichettaDiscografica`
VALUES (3, 01928129392, 'Jive Records', 'Clive Calder', 1981, 2011);


-- Distribuito.
INSERT INTO `distribuito`
VALUES (1, 1);

INSERT INTO `distribuito`
VALUES (2, 3);

INSERT INTO `distribuito`
VALUES (3, 3);

INSERT INTO `distribuito`
VALUES (4, 3);


-- Tracce.
INSERT INTO `traccia`
VALUES (1, 'US-Z10-13-00491', 'Applause', '00:03:32', 'I stand here waiting for you to bang the gong\nTo crash the critic saying, Is it right or is it wrong?\nIf only fame had an I.V, baby could I bear?\nBeing away from you, I found the vein, put it in here', 1);

INSERT INTO `traccia`
VALUES (2, 'IT-Z04-03-05941', 'Luna', '00:03:14', NULL, 2);

INSERT INTO `traccia`
VALUES (3, 'US-Z11-18-84930', 'Partita for Violin Solo No. 1 in B Minor, BWV 1002', '00:03:33', NULL, 3);

INSERT INTO `traccia`
VALUES (4, 'US-Z11-18-84930', 'Partita for Violin Solo No. 1 in B Minor, BWV 1002', '00:03:33', NULL, 4);


-- Realizza.
INSERT INTO `realizza`
VALUES (1, 1);

INSERT INTO `realizza`
VALUES (3, 2);

INSERT INTO `realizza`
VALUES (4, 3);

INSERT INTO `realizza`
VALUES (4, 4);


-- Strumenti.
INSERT INTO `strumento`
VALUES (1, 'Voce', 'Soprano');

INSERT INTO `strumento`
VALUES (2, 'Voce', 'Mezzo soprano');

INSERT INTO `strumento`
VALUES (3, 'Violino', NULL);


-- Suona.
INSERT INTO `suona`
VALUES (1, 1);

INSERT INTO `suona`
VALUES (2, 2);

INSERT INTO `suona`
VALUES (4, 3);