USE collectors;

DROP PROCEDURE IF EXISTS aggiungiCollezione;
DROP PROCEDURE IF EXISTS aggiungiDiscoCollezione;
DROP PROCEDURE IF EXISTS aggiungiTraccia;
DROP PROCEDURE IF EXISTS modificaVisibilitaCollezione;
DROP PROCEDURE IF EXISTS aggiungiCondivisioneCollezione;
DROP PROCEDURE IF EXISTS cancellaDiscoCollezione;
DROP PROCEDURE IF EXISTS cancellaCollezione;
DROP PROCEDURE IF EXISTS elencoDischiByCollezione;
DROP PROCEDURE IF EXISTS elencoTracceByDisco;
DROP PROCEDURE IF EXISTS ricerca;
DROP PROCEDURE IF EXISTS ricercaDischi;
DROP PROCEDURE IF EXISTS ricercaCollezioniPrivate;
DROP PROCEDURE IF EXISTS ricercaCollezioniCondivise;
DROP PROCEDURE IF EXISTS ricercaCollezioniPubbliche;
DROP PROCEDURE IF EXISTS verificaVisibilitaCollezione;
DROP PROCEDURE IF EXISTS numeroBraniByAutoreCollezioniPubbliche;
DROP PROCEDURE IF EXISTS minutiTotaliBraniByAutoreCollezioniPubbliche;
DROP PROCEDURE IF EXISTS numeroCollezioniByCollezionista;
DROP PROCEDURE IF EXISTS numeroDischiByGenere;
DROP PROCEDURE IF EXISTS ricercaSpecifica;
DROP PROCEDURE IF EXISTS ricercaBySomiglianza;


DELIMITER $

-- Operazione 1: Inserimento di una nuova collezione.
CREATE PROCEDURE aggiungiCollezione(collection_name VARCHAR(100), collection_visibility ENUM('Pubblica', 'Privata', 'Condivisa'), collector_id INTEGER UNSIGNED)
BEGIN
	-- Verifichiamo se il collezionista passato in input esiste nel Database.
	DECLARE c INTEGER UNSIGNED;
    SET c = (SELECT ID FROM collezionista WHERE ID = collector_id);
    IF (c IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezionista non trovato!';
	END IF;
    
    -- Se tutto va bene, effettuiamo l'inserimento.
	INSERT INTO `collezione` (nome, visibilita, ID_collezionista)
    VALUES (collection_name, collection_visibility, collector_id);
END$




-- Operazione 2.1: Aggiunta di dischi ad una collezione.
CREATE PROCEDURE aggiungiDiscoCollezione(collection_id INTEGER UNSIGNED, disk_id INTEGER UNSIGNED, disk_status ENUM('Nuovo', 'Usato'))
BEGIN
	DECLARE include_data_available BOOLEAN;
    DECLARE trovato BOOLEAN;
    DECLARE include_collezione INTEGER UNSIGNED;
    DECLARE include_disco INTEGER UNSIGNED;
    DECLARE include_ndoppioni INTEGER UNSIGNED;
    DECLARE include_stato ENUM('Nuovo', 'Usato');

    -- Creiamo il cursore e l'Handler per l'evento di 'fine record'.
    DECLARE cursore CURSOR FOR (SELECT * FROM include);
    DECLARE CONTINUE HANDLER FOR NOT FOUND SET include_data_available = FALSE;
    
    SET include_data_available = TRUE;
    SET trovato = FALSE;
    
    -- Apriamo il cursore.
    OPEN cursore;
    
    -- Cominciamo a scorrere i record.
    WHILE (include_data_available AND NOT trovato) DO
		-- Leggiamo il prossimo record.
        FETCH cursore INTO include_collezione, include_disco, include_ndoppioni, include_stato;
        
        -- Verifichiamo se abbiamo letto qualcosa (cioè se l'Handler non è scattato).
        IF (include_data_available) THEN
			/* Se il collezionista aggiunge lo stesso disco con lo stesso stato all'
               interno della stessa collezione, aggiorniamo il n. di doppioni (*) */
            IF (collection_id = include_collezione AND disk_id = include_disco AND disk_status = include_stato) THEN
                UPDATE `include`
                SET numero_doppioni = include_ndoppioni + 1
                WHERE ID_collezione = include_collezione AND ID_disco = include_disco AND stato = include_stato;
                
                SET trovato = TRUE;
            END IF;
        END IF;
    END WHILE;
    
    -- Chiudiamo il cursore.
    CLOSE cursore;
    
    -- (*) altrimenti, se non fosse così, effettuiamo l'inserimento.
    IF (NOT trovato) THEN
		INSERT INTO `include`
        VALUES (collection_id, disk_id, 0, disk_status);
    END IF;
END$




-- Operazione 2.2: Aggiunta di tracce ad un disco.
CREATE PROCEDURE aggiungiTraccia(ISRC VARCHAR(15), title VARCHAR(100), duration TIME, lyrics VARCHAR(1000), disk_id INTEGER UNSIGNED)
BEGIN
	-- Verifichiamo se il disco passato in input esiste nel Database.
	DECLARE d INTEGER UNSIGNED;
    SET d = (SELECT ID FROM disco WHERE ID = disk_id);
    IF (d IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Disco non trovato!';
	END IF;
    
    -- Se tutto va bene, effettuiamo l'inserimento.
	INSERT INTO `traccia` (ISRC, titolo, durata, testo, ID_disco)
    VALUES (ISRC, title, duration, lyrics, disk_id);
END$




-- Operazione 3.1: Modifica dello stato di pubblicazione di una collezione (da privata a pubblica e viceversa).
CREATE PROCEDURE modificaVisibilitaCollezione(collection_id INTEGER UNSIGNED, collection_visibility ENUM('Privata', 'Pubblica', 'Condivisa'))
BEGIN
	DECLARE c INTEGER UNSIGNED;
    DECLARE v VARCHAR(20);

	-- Verifichiamo se la collezione passata in input esiste nel Database.
    SET c = (SELECT ID FROM collezione WHERE ID = collection_id);
    IF (c IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezione non trovata!';
	END IF;
    
    -- Se la collezione esiste, andiamoci a reperire la sua visibilità.
    SET v = (SELECT visibilita FROM collezione WHERE ID = collection_id);

    -- Una volta reperita la sua visibilità, effettuiamo la modifica.
    IF (v <> collection_visibility) THEN
		-- Se la collezione era 'condivisa' cancelliamo le condivisioni.
		IF (v = 'Condivisa') THEN
			DELETE FROM `condivisa`
			WHERE ID_collezione = collection_id;
        END IF;
    
		-- Effettuiamo la modifica della visibilità.
		UPDATE `collezione`
        SET visibilita = collection_visibility
        WHERE ID = collection_id;
    END IF;
END$




-- Operazione 3.2: Aggiunta di nuove condivisioni a una collezione.
CREATE PROCEDURE aggiungiCondivisioneCollezione(collector_id INTEGER UNSIGNED, collection_id INTEGER UNSIGNED)
BEGIN
	DECLARE c INTEGER UNSIGNED; DECLARE col INTEGER UNSIGNED;
    DECLARE v VARCHAR(20); DECLARE propr INTEGER UNSIGNED;
    
    SET c = (SELECT ID FROM collezione WHERE ID = collection_id);
    SET col = (SELECT ID FROM collezionista WHERE ID = collector_id);
    
    -- Verifichiamo se la collezione e il collezionista (con cui condividiamo la collezione) passati in input esistono nel Database.
    IF (c IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezione non trovata!';
	END IF;
    IF (col IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezionista non trovato!';
	END IF;
    
    SET propr = (SELECT ID_collezionista FROM collezione WHERE ID = collection_id);
    SET v = (SELECT visibilita FROM collezione WHERE ID = collection_id);
    
    -- Verifichiamo se il collezionista stia condividendo la sua collezione con sé stesso.
    IF (propr = collector_id) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Il proprietario della collezione non può condivdere una collezione con sé stesso!';
    END IF;
    
    -- Se la collezione passata in input è privata/pubblica, non è possibile aggiungere condivisioni.
    IF (v = 'Privata' OR v = 'Pubblica') THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Non è possibile condividere una collezione se è pubblica o privata!';
    END IF;
    
    -- Se tutto va bene, effettuiamo l'inserimento.
    INSERT INTO `condivisa`
    VALUES (collector_id, collection_id);
END$




-- Operazione 4: Rimozione di un disco da una collezione.
CREATE PROCEDURE cancellaDiscoCollezione(collection_id INTEGER UNSIGNED, disk_id INTEGER UNSIGNED)
BEGIN
	-- Verifichiamo se la collezione e il disco passati in input esistono nel Database.
	DECLARE c INTEGER UNSIGNED; DECLARE d INTEGER UNSIGNED;
    SET c = (SELECT ID FROM collezione WHERE ID = collection_id);
    SET d = (SELECT ID FROM disco WHERE ID = disk_id);
    IF (c IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezione non trovata!';
	END IF;
    IF (d IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Disco non trovato!';
	END IF;
    
    -- Se tutto va bene, effettuiamo la cancellazione.
    DELETE FROM `include`
    WHERE ID_collezione = collection_id AND ID_disco = disk_id;
END$




-- Operazione 5: Rimozione di una collezione.
CREATE PROCEDURE cancellaCollezione(collection_id INTEGER UNSIGNED)
BEGIN
	-- Verifichiamo se la collezione passata in input esiste nel Database.
	DECLARE c INTEGER UNSIGNED;
    SET c = (SELECT ID FROM collezione WHERE ID = collection_id);
    IF (c IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezione non trovata!';
	END IF;
    
    -- Se tutto va bene, effettuiamo la cancellazione.
    DELETE FROM `collezione`
    WHERE ID = collection_id;
END$




-- Operazione 6: Lista di tutti i dischi in una collezione.
CREATE PROCEDURE elencoDischiByCollezione(collection_id INTEGER UNSIGNED)
BEGIN
	-- Verifichiamo se la collezione passata in input esiste nel Database.
	DECLARE c INTEGER UNSIGNED;
    SET c = (SELECT ID FROM collezione WHERE ID = collection_id);
    IF (c IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezione non trovata!';
	END IF;
    
    -- Listiamo tutti i dischi.
	SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
    FROM include AS i INNER JOIN disco AS d ON (i.ID_disco = d.ID)
    INNER JOIN genere AS g ON (d.ID_genere = g.ID)
    INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
    INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
    WHERE i.ID_collezione = collection_id;
END$




-- Operazione n. 7: Track list di un disco.
CREATE PROCEDURE elencoTracceByDisco(disk_id INTEGER UNSIGNED)
BEGIN
	-- Verifichiamo se il disco passato in input esiste nel Database.
	DECLARE d INTEGER UNSIGNED;
    SET d = (SELECT ID FROM disco WHERE ID = disk_id);
    IF (d IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Disco non trovato!';
	END IF;
    
    -- Se tutto va bene, listiamo le tracce.
    SELECT ISRC, titolo, durata
    FROM traccia
    WHERE ID_disco = disk_id;
END$




/* Operazione n. 8: Ricerca di dischi in base a nomi di autori/compositori/interpreti e/o titoli.
   Si potrà decidere di includere nella ricerca le collezioni di un certo collezionista e/o quelle
   condivise con lo stesso collezionista e/o quelle pubbliche. */
CREATE PROCEDURE ricercaDischi(musician_pseudonym VARCHAR(100), disk_title VARCHAR(100), collector_id INTEGER UNSIGNED,
                                              public_collections BOOLEAN, private_collections BOOLEAN, shared_collections BOOLEAN)
BEGIN
	IF ((NOT public_collections) AND (NOT private_collections) AND (NOT shared_collections)) THEN -- Nessun criterio specificato.
		CALL ricerca(musician_pseudonym, disk_title);
    ELSEIF (public_collections AND (NOT private_collections) AND (NOT shared_collections)) THEN -- Ricerca nelle collezioni pubbliche.
		CALL ricercaCollezioniPubbliche(musician_pseudonym, disk_title);
		SELECT * FROM risultatoPubbliche;
    ELSEIF ((NOT public_collections) AND private_collections AND (NOT shared_collections)) THEN -- Ricerca nelle collezioni private.
		CALL ricercaCollezioniPrivate(musician_pseudonym, disk_title, collector_id);
		SELECT * FROM risultatoPrivate;
    ELSEIF ((NOT public_collections) AND (NOT private_collections) AND shared_collections) THEN -- Ricerca nelle collezioni condivise.
		CALL ricercaCollezioniCondivise(musician_pseudonym, disk_title, collector_id);
		SELECT * FROM risultatoCondivise;
	ELSEIF (public_collections AND private_collections AND (NOT shared_collections)) THEN -- Ricerca nelle collezioni pubbliche e private.
		CALL ricercaCollezioniPubbliche(musician_pseudonym, disk_title);
        CALL ricercaCollezioniPrivate(musician_pseudonym, disk_title, collector_id);
		(SELECT * FROM risultatoPubbliche) UNION (SELECT * FROM risultatoPrivate);
    ELSEIF ((NOT public_collections) AND private_collections AND shared_collections) THEN -- Ricerca nelle collezioni private e condivise.
		CALL ricercaCollezioniPrivate(musician_pseudonym, disk_title, collector_id);
		CALL ricercaCollezioniCondivise(musician_pseudonym, disk_title, collector_id);
		(SELECT * FROM risultatoPrivate) UNION (SELECT * FROM risultatoCondivise);
    ELSEIF (public_collections AND (NOT private_collections) AND shared_collections) THEN -- Ricerca nelle collezioni pubbliche e condivise.
		CALL ricercaCollezioniPubbliche(musician_pseudonym, disk_title);
        CALL ricercaCollezioniCondivise(musician_pseudonym, disk_title, collector_id);
		(SELECT * FROM risultatoPubbliche) UNION (SELECT * FROM risultatoCondivise);
    ELSEIF (public_collections AND private_collections AND shared_collections) THEN -- Ricerca nelle collezioni pubbliche, private e condivise.
		CALL ricercaCollezioniPubbliche(musician_pseudonym, disk_title);
        CALL ricercaCollezioniPrivate(musician_pseudonym, disk_title, collector_id);
		CALL ricercaCollezioniCondivise(musician_pseudonym, disk_title, collector_id);
		(SELECT * FROM risultatoPubbliche) UNION (SELECT * FROM risultatoPrivate) UNION (SELECT * FROM risultatoCondivise);
	END IF;
END$


-- Permette di effettuare una 'semplice' ricerca in base a nomi di autori/compositori/interpreti e/o titoli.
CREATE PROCEDURE ricerca(musician_pseudonym VARCHAR(100), disk_title VARCHAR(100))
BEGIN
	-- Controllo degli errori. 
	IF (musician_pseudonym IS NULL AND disk_title IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Il nome d\'arte e il titolo del disco non possono essere \'entrambi\' nulli!';
    END IF;
    
    -- Effettuiamo la ricerca.
    IF (musician_pseudonym IS NOT NULL AND disk_title IS NOT NULL) THEN
		SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
        FROM disco AS d INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
        INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
        INNER JOIN genere AS g ON (d.ID_genere = g.ID)
        WHERE im.nomeArte = musician_pseudonym AND d.titolo = disk_title;
    ELSEIF (musician_pseudonym IS NOT NULL AND disk_title IS NULL) THEN
		SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
        FROM disco AS d INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
        INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
        INNER JOIN genere AS g ON (d.ID_genere = g.ID)
        WHERE im.nomeArte = musician_pseudonym;
    ELSE
		SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
        FROM disco AS d INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
        INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
        INNER JOIN genere AS g ON (d.ID_genere = g.ID)
        WHERE d.titolo = disk_title;
    END IF;
END$


-- Permette di effettuare la ricerca nelle collezioni private.
CREATE PROCEDURE ricercaCollezioniPrivate(musician_pseudonym VARCHAR(100), disk_title VARCHAR(100), collector_id INTEGER UNSIGNED)
BEGIN
	DECLARE col INTEGER UNSIGNED;
    SET col = (SELECT ID FROM collezionista WHERE ID = collector_id);
    
    -- Verifichiamo se il collezionista passato in input esiste nel Database.
    IF (col IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezionista non trovato!';
	END IF;
    
    -- Controllo degli errori.
	IF (musician_pseudonym IS NULL AND disk_title IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Il nome d\'arte e il titolo del disco non possono essere \'entrambi\' nulli!';
    END IF;
    
    -- Effettuiamo la ricerca.
    DROP TEMPORARY TABLE IF EXISTS risultatoPrivate;
	IF (musician_pseudonym IS NOT NULL AND disk_title IS NOT NULL) THEN
		CREATE TEMPORARY TABLE risultatoPrivate AS (
			SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
			FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
			INNER JOIN disco AS d ON (i.ID_disco = d.ID)
			INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
			INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
			INNER JOIN genere AS g ON (d.ID_genere = g.ID)
			WHERE (im.nomeArte = musician_pseudonym AND d.titolo = disk_title) AND c.visibilita = 'Privata' AND c.ID_collezionista = collector_id
       );
    ELSEIF (musician_pseudonym IS NOT NULL AND disk_title IS NULL) THEN
		CREATE TEMPORARY TABLE risultatoPrivate AS (
			SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
			FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
			INNER JOIN disco AS d ON (i.ID_disco = d.ID)
			INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
			INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
			INNER JOIN genere AS g ON (d.ID_genere = g.ID)
			WHERE im.nomeArte = musician_pseudonym AND c.visibilita = 'Privata' AND c.ID_collezionista = collector_id
       );
    ELSE
		CREATE TEMPORARY TABLE risultatoPrivate AS (
			SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
			FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
			INNER JOIN disco AS d ON (i.ID_disco = d.ID)
			INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
			INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
			INNER JOIN genere AS g ON (d.ID_genere = g.ID)
			WHERE d.titolo = disk_title AND c.visibilita = 'Privata' AND c.ID_collezionista = collector_id
       );
    END IF;
END$


-- Permette di effettuare la ricerca nelle collezioni condivise.
CREATE PROCEDURE ricercaCollezioniCondivise(musician_pseudonym VARCHAR(100), disk_title VARCHAR(100), collector_id INTEGER UNSIGNED)
BEGIN
	DECLARE col INTEGER UNSIGNED;
    SET col = (SELECT ID FROM collezionista WHERE ID = collector_id);
    
    -- Verifichiamo se il collezionista passato in input esiste nel Database.
    IF (col IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezionista non trovato!';
	END IF;
    
    -- Controllo degli errori.
	IF (musician_pseudonym IS NULL AND disk_title IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Il nome d\'arte e il titolo del disco non possono essere \'entrambi\' nulli!';
    END IF;

	-- Effettuiamo la ricerca.
    DROP TEMPORARY TABLE IF EXISTS risultatoCondivise;
	IF (musician_pseudonym IS NOT NULL AND disk_title IS NOT NULL) THEN
		CREATE TEMPORARY TABLE risultatoCondivise AS (
			SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
			FROM condivisa AS cond INNER JOIN collezione AS c ON (cond.ID_collezione = c.ID)
			INNER JOIN include AS i ON (i.ID_collezione = c.ID)
			INNER JOIN disco AS d ON (i.ID_disco = d.ID)
			INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
			INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
			INNER JOIN genere AS g ON (d.ID_genere = g.ID)
			WHERE (im.nomeArte = musician_pseudonym AND d.titolo = disk_title) AND cond.ID_collezionista = collector_id
		);
    ELSEIF (musician_pseudonym IS NOT NULL AND disk_title IS NULL) THEN
		CREATE TEMPORARY TABLE risultatoCondivise AS (
			SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
			FROM condivisa AS cond INNER JOIN collezione AS c ON (cond.ID_collezione = c.ID)
			INNER JOIN include AS i ON (i.ID_collezione = c.ID)
			INNER JOIN disco AS d ON (i.ID_disco = d.ID)
			INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
			INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
			INNER JOIN genere AS g ON (d.ID_genere = g.ID)
			WHERE im.nomeArte = musician_pseudonym AND cond.ID_collezionista = collector_id
		);
    ELSE
		CREATE TEMPORARY TABLE risultatoCondivise AS (
			SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
			FROM condivisa AS cond INNER JOIN collezione AS c ON (cond.ID_collezione = c.ID)
			INNER JOIN include AS i ON (i.ID_collezione = c.ID)
			INNER JOIN disco AS d ON (i.ID_disco = d.ID)
			INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
			INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
			INNER JOIN genere AS g ON (d.ID_genere = g.ID)
			WHERE d.titolo = disk_title AND cond.ID_collezionista = collector_id
		);
    END IF;
END$


-- Permette di effettuare la ricerca nelle collezioni pubbliche.
CREATE PROCEDURE ricercaCollezioniPubbliche(musician_pseudonym VARCHAR(100), disk_title VARCHAR(100))
BEGIN
	-- Controllo degli errori.
	IF (musician_pseudonym IS NULL AND disk_title IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Il nome d\'arte e il titolo del disco non possono essere \'entrambi\' nulli!';
    END IF;

	-- Effettuiamo la ricerca.
    DROP TEMPORARY TABLE IF EXISTS risultatoPubbliche;
	IF (musician_pseudonym IS NOT NULL AND disk_title IS NOT NULL) THEN
		CREATE TEMPORARY TABLE risultatoPubbliche AS (
			SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
			FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
			INNER JOIN disco AS d ON (i.ID_disco = d.ID)
			INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
			INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
			INNER JOIN genere AS g ON (d.ID_genere = g.ID)
			WHERE (im.nomeArte = musician_pseudonym AND d.titolo = disk_title) AND c.visibilita = 'Pubblica'
		);
    ELSEIF (musician_pseudonym IS NOT NULL AND disk_title IS NULL) THEN
		CREATE TEMPORARY TABLE risultatoPubbliche AS (
			SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
			FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
			INNER JOIN disco AS d ON (i.ID_disco = d.ID)
			INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
			INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
			INNER JOIN genere AS g ON (d.ID_genere = g.ID)
			WHERE im.nomeArte = musician_pseudonym AND c.visibilita = 'Pubblica'
		);
    ELSE
		CREATE TEMPORARY TABLE risultatoPubbliche AS (
			SELECT d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte AS nome_arte, g.nome AS genere_disco
			FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
			INNER JOIN disco AS d ON (i.ID_disco = d.ID)
			INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
			INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
			INNER JOIN genere AS g ON (d.ID_genere = g.ID)
			WHERE d.titolo = disk_title AND c.visibilita = 'Pubblica'
		);
    END IF;
END$




-- Operazione n. 9: Verifica della visibilità di una collezione da parte di un collezionista.
CREATE PROCEDURE verificaVisibilitaCollezione(collection_id INTEGER UNSIGNED)
BEGIN
	-- Verifichiamo se la collezione passata in input esiste nel Database.
	DECLARE c INTEGER UNSIGNED;
    SET c = (SELECT ID FROM collezione WHERE ID = collection_id);
    IF (c IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Collezione non trovata!';
	END IF;
    
    -- Se tutto va bene, verifichiamo la visibilità.
    SELECT nome, visibilita
    FROM collezione
    WHERE ID = collection_id;
END$




-- Operazione n. 10: Numero dei brani distinti di un certo autore presenti nelle collezioni pubbliche.
CREATE PROCEDURE numeroBraniByAutoreCollezioniPubbliche(musician_id INTEGER UNSIGNED)
BEGIN
	-- Verifichiamo se il musicista passato in input esiste nel Database.
	DECLARE m INTEGER UNSIGNED;
    SET m = (SELECT ID FROM musicista WHERE ID = musician_id);
    IF (m IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Musicista non trovato!';
	END IF;
    
    -- Se tutto va bene, ricaviamo il numero dei brani.
	SELECT COUNT(DISTINCT t.ID) AS numero_brani
    FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
    INNER JOIN disco AS d ON (i.ID_disco = d.ID)
    INNER JOIN traccia AS t ON (t.ID_disco = d.ID)
    INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
    WHERE c.visibilita = 'Pubblica' AND m.ID = musician_id;
END$




-- Operazione n. 11: Minuti totali di musica riferibili a un certo autore memorizzati nelle collezioni pubbliche.
CREATE PROCEDURE minutiTotaliBraniByAutoreCollezioniPubbliche(musician_id INTEGER UNSIGNED)
BEGIN
	-- Verifichiamo se il musicista passato in input esiste nel Database.
	DECLARE m INTEGER UNSIGNED;
    SET m = (SELECT ID FROM musicista WHERE ID = musician_id);
    IF (m IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Musicista non trovato!';
	END IF;
    
    -- Se tutto va bene, ricaviamo il numero dei brani.
    SELECT SEC_TO_TIME(SUM(TIME_TO_SEC(durata))) AS minuti_totali
    FROM (SELECT DISTINCT t.ID, t.durata
		  FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
          INNER JOIN disco AS d ON (i.ID_disco = d.ID)
		  INNER JOIN traccia AS t ON (t.ID_disco = d.ID)
          INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
          WHERE c.visibilita = 'Pubblica' AND m.ID = musician_id) AS sotto_query;
END$




-- Operazione n. 12.1: Numero di collezioni di ciascun collezionista.
CREATE PROCEDURE numeroCollezioniByCollezionista()
BEGIN
	SELECT nickname, COUNT(*) AS numero_collezioni
    FROM collezione INNER JOIN collezionista ON (collezione.ID_collezionista = collezionista.ID)
    GROUP BY nickname;
END$




-- Operazione n. 12.2: Numero di dischi per genere nel sistema.
CREATE PROCEDURE numeroDischiByGenere()
BEGIN
	SELECT nome, COUNT(*) AS numero_dischi
    FROM disco INNER JOIN genere ON (disco.ID_genere = genere.ID)
    GROUP BY nome;
END$




/* Operazione n. 13.1: Dati un numero di barcode, un titolo e il nome di un autore, individuare
   tutti i dischi presenti nelle collezioni che sono più coerenti con questi dati. */
CREATE PROCEDURE ricercaSpecifica(disk_barcode VARCHAR(20), disk_title VARCHAR(100), musician_pseudonym VARCHAR(100))
BEGIN
	-- Controllo degli errori.
	IF (disk_barcode IS NULL AND disk_title IS NULL AND musician_pseudonym IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Il barcode, il titolo e il nome d\'arte non possono essere nulli!';
    END IF;

	-- Effettuiamo la ricerca.
	(SELECT c.nome AS nome_collezione, d.titolo, d.formato, d.anno
    FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
    INNER JOIN disco AS d ON (i.ID_disco = d.ID)
    WHERE d.barcode = disk_barcode)
    UNION
    (SELECT c.nome AS nome_collezione, d.titolo, d.formato, d.anno
    FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
    INNER JOIN disco AS d ON (i.ID_disco = d.ID)
    WHERE d.titolo = disk_title)
    UNION
    (SELECT c.nome AS nome_collezione, d.titolo, d.formato, d.anno
    FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
    INNER JOIN disco AS d ON (i.ID_disco = d.ID)
    INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
    INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
    WHERE im.nomeArte = musician_pseudonym);
END$




/* Operazione n. 13.2: Cercare dischi con titolo simile e/o con l'autore dato, assegnando
   maggior punteggio di somiglianza a quelli che hanno più corrispondenze. */
CREATE PROCEDURE ricercaBySomiglianza(disk_title VARCHAR(100), musician_pseudonym VARCHAR(100))
BEGIN
	-- Controllo degli errori.
	IF (disk_title IS NULL AND musician_pseudonym IS NULL) THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Il titolo e il nome d\'arte non possono essere entrambi nulli!';
    END IF;

	-- Effettuiamo la ricerca.
	(SELECT c.nome AS nome_collezione, d.titolo, d.formato, d.anno
    FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
    INNER JOIN disco AS d ON (i.ID_disco = d.ID)
    WHERE d.titolo LIKE CONCAT("%", disk_title,"%"))
    UNION
    (SELECT c.nome AS nome_collezione, d.titolo, d.formato, d.anno
    FROM include AS i INNER JOIN collezione AS c ON (i.ID_collezione = c.ID)
    INNER JOIN disco AS d ON (i.ID_disco = d.ID)
    INNER JOIN musicista AS m ON (d.ID_musicista = m.ID)
    INNER JOIN infoMusicista AS im ON (m.ID_infoMusicista = im.ID)
    WHERE im.nomeArte LIKE CONCAT("%", musician_pseudonym,"%"));
END$

DELIMITER ;