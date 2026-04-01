package com.ifantastici2.collectors.business.JDBC;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import com.ifantastici2.collectors.business.PersonaNotFoundException;
import com.ifantastici2.collectors.domain.Amministratore;
import com.ifantastici2.collectors.domain.Collezione;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.domain.Disco;
import com.ifantastici2.collectors.domain.EtichettaDiscografica;
import com.ifantastici2.collectors.domain.Formato;
import com.ifantastici2.collectors.domain.Genere;
import com.ifantastici2.collectors.domain.InfoMusicista;
import com.ifantastici2.collectors.domain.Musicista;
import com.ifantastici2.collectors.domain.Persona;
import com.ifantastici2.collectors.domain.Stato;
import com.ifantastici2.collectors.domain.Traccia;
import com.ifantastici2.collectors.domain.Visibilita;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Query_JDBC {
    private Connection connection;

    public Query_JDBC(Connection c) throws ApplicationException {
        connect(c);
    }

    public final void connect(Connection c) throws ApplicationException {
        disconnect();
        this.connection = c;
    }

    public Connection getConnection() {
        return this.connection;
    }

    public void disconnect() throws ApplicationException {
        try {
            if (this.connection != null && !this.connection.isClosed()) {
                System.out.println("\n**** CHIUSURA CONNESSIONE (modulo query) ************");
                this.connection.close();
                this.connection = null;
            }
        } catch (SQLException ex) {
            throw new ApplicationException("Errore di disconnessione", ex);
        }
    }




    /********** IMPLEMENTAZIONE QUERY 1 - 12. **********/

    // Operazione n. 1.
    public void aggiungiCollezione(Collezione collezione) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call aggiungiCollezione(?, ?, ?)}")) {
            s.setString(1, collezione.getNome());
            s.setString(2, String.valueOf(collezione.getVisibilita()));
            s.setInt(3, collezione.getCollezionista().getId());

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 2.1.
    public void aggiungiDiscoCollezione(Collezione collezione, Disco disco, Stato stato) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call aggiungiDiscoCollezione(?, ?, ?)}")) {
            s.setInt(1, collezione.getId());
            s.setInt(2, disco.getId());
            s.setString(3, String.valueOf(stato));

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 2.2.
    public void aggiungiTraccia(Traccia traccia) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call aggiungiTraccia(?,?,?,?,?)}")) {
            s.setString(1, traccia.getISRC());
            s.setString(2, traccia.getTitolo());
            s.setTime(3, Time.valueOf(traccia.getDurata()));
            s.setString(4, traccia.getTesto());
            s.setInt(5, traccia.getDisco().getId());

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 3.1.
    public void modificaCollezione(Collezione collezione) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call modificaVisibilitaCollezione(?, ?)}")) {
            s.setInt(1, collezione.getId());
            s.setString(2, String.valueOf(collezione.getVisibilita()));

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 3.2.
    public void aggiungiCondivisioneCollezione(Collezionista collezionista, Collezione collezione) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call aggiungiCondivisioneCollezione(?,?)}")) {
            s.setInt(1, collezionista.getId());
            s.setInt(2, collezione.getId());

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 4.
    public void cancellaDiscoCollezione(Collezione collezione, Disco disco) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call cancellaDiscoCollezione(?,?)}")) {
            s.setInt(1, collezione.getId());
            s.setInt(2, disco.getId());

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 5.
    public void cancellaCollezione(Collezione collezione) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call cancellaCollezione(?)}")) {
            s.setInt(1, collezione.getId());

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 6.
    public List<Disco> findDischiByCollezione(Collezione collezione) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call elencoDischiByCollezione(?)}")) {
            s.setInt(1, collezione.getId());

            try (ResultSet rs = s.executeQuery()) {
                List<Disco> res = new ArrayList<>();

                while (rs.next()) {
                    Disco disco = new Disco();
                    disco.setId(rs.getInt("id"));
                    disco.setTitolo(rs.getString("titolo"));
                    disco.setFormato(Formato.valueOf(rs.getString("formato")));
                    disco.setAnno(rs.getInt("anno"));
                    disco.setBarcode(rs.getString("barcode"));

                    Genere genere = new Genere();
                    genere.setNome(rs.getString("genere_disco"));
                    disco.setGenere(genere);

                    Musicista musicista = new Musicista();
                    InfoMusicista infoMusicista = new InfoMusicista();
                    infoMusicista.setNomeArte(rs.getString("nome_arte"));
                    musicista.setInfo(infoMusicista);
                    disco.setMusicista(musicista);

                    res.add(disco);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 7.
    public List<Traccia> elencoTracceByDisco(Disco disco) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call elencoTracceByDisco(?)}")) {
            s.setInt(1, disco.getId());
            
            try (ResultSet rs = s.executeQuery()) {
                List<Traccia> res = new ArrayList<>();

                while (rs.next()) {
                    Traccia traccia = new Traccia();
                    traccia.setISRC(rs.getString("ISRC"));
                    traccia.setTitolo(rs.getString("titolo"));
                    traccia.setDurata(rs.getTime("durata").toLocalTime());

                    res.add(traccia);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 8.
    public List<Disco> ricercaDischi(String nomeArte, String titolo, Collezionista collezionista, boolean collezioni_pubbliche, boolean collezioni_private, boolean collezioni_condivise) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call ricercaDischi(?,?,?,?,?,?)}")) {
            s.setString(1, ((nomeArte.length() == 0) ? null : nomeArte));
            s.setString(2, ((titolo.length() == 0) ? null : titolo));
            s.setInt(3, collezionista.getId());
            s.setBoolean(4, collezioni_pubbliche);
            s.setBoolean(5, collezioni_private);
            s.setBoolean(6, collezioni_condivise);
            
            try (ResultSet rs = s.executeQuery()) {
                List<Disco> res = new ArrayList<>();

                while (rs.next()) {
                    Disco disco = new Disco();
                    disco.setId(rs.getInt("id"));
                    disco.setTitolo(rs.getString("titolo"));
                    disco.setFormato(Formato.valueOf(rs.getString("formato")));
                    disco.setAnno(rs.getInt("anno"));

                    Musicista musicista = new Musicista();
                    InfoMusicista infoMusicista = new InfoMusicista();
                    infoMusicista.setNomeArte(rs.getString("nome_arte"));
                    musicista.setInfo(infoMusicista);
                    disco.setMusicista(musicista);

                    res.add(disco);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 10.
    public int numeroBraniByAutoreCollezioniPubbliche(Musicista musicista) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call numeroBraniByAutoreCollezioniPubbliche(?)}")) {
            s.setInt(1, musicista.getId());
            
            try (ResultSet rs = s.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("numero_brani");
                }

                return 0;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 11.
    public LocalTime minutiTotaliBraniByAutoreCollezioniPubbliche(Musicista musicista) throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call minutiTotaliBraniByAutoreCollezioniPubbliche(?)}")) {
            s.setInt(1, musicista.getId());
            
            try (ResultSet rs = s.executeQuery()) {
                if (rs.next()) {
                    if (rs.getTime("minuti_totali") == null) return LocalTime.of(0, 0, 0);
                    else return rs.getTime("minuti_totali").toLocalTime();
                }

                return null;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 12.1.
    public Map<String, Integer> numeroCollezioniByCollezionista() throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call numeroCollezioniByCollezionista()}")) {
            
            try (ResultSet rs = s.executeQuery()) {
                Map<String, Integer> res = new TreeMap<>();

                while (rs.next()) {
                    res.put(rs.getString("nickname"), rs.getInt("numero_collezioni"));
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    // Operazione n. 12.2.
    public Map<String, Integer> numeroDischiByGenere() throws ApplicationException {
        try (CallableStatement s = connection.prepareCall("{call numeroDischiByGenere()}")) {
            
            try (ResultSet rs = s.executeQuery()) {
                Map<String, Integer> res = new TreeMap<>();

                while (rs.next()) {
                    res.put(rs.getString("nome"), rs.getInt("numero_dischi"));
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }




    /********** METODI AGGIUNTIVI. **********/

    public Persona login(String nickname, String email) throws PersonaNotFoundException, ApplicationException {
        try (PreparedStatement s = connection
                .prepareStatement("select * from collezionista where nickname = ? and email = ?");) {
            s.setString(1, nickname);
            s.setString(2, email);

            try (ResultSet rs = s.executeQuery()) {
                if (rs.next()) {
                    if (rs.getString("nickname").equals("admin") && rs.getString("email").equals("admin")) {
                        Persona amministratore = new Amministratore();
                        amministratore.setId(rs.getInt("id"));
                        amministratore.setNickname(rs.getString("nickname"));
                        amministratore.setEmail(rs.getString("email"));
                        return amministratore;
                    } else {
                        Collezionista collezionista = new Collezionista();
                        collezionista.setId(rs.getInt("id"));
                        collezionista.setNickname(rs.getString("nickname"));
                        collezionista.setEmail(rs.getString("email"));
                        return collezionista;
                    }
                }
            }

            throw new PersonaNotFoundException();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public void registrazione(String nickname, String email) throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("insert into collezionista (nickname, email) values (?,?)");) {
            s.setString(1, nickname);
            s.setString(2, email);

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public List<Collezione> findCollezioniByCollezionista(Collezionista collezionista) throws ApplicationException {
        try (PreparedStatement s = connection
                .prepareStatement("select * from collezione where ID_collezionista = ?");) {
            s.setInt(1, collezionista.getId());

            try (ResultSet rs = s.executeQuery()) {
                List<Collezione> res = new ArrayList<>();

                while (rs.next()) {
                    Collezione collezione = new Collezione();
                    collezione.setId(rs.getInt("id"));
                    collezione.setNome(rs.getString("nome"));
                    collezione.setVisibilita(Visibilita.valueOf(rs.getString("visibilita")));
                    collezione.setCollezionista(collezionista);

                    res.add(collezione);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public String findCopertinaByDisco(Disco disco) throws ApplicationException {
        try (PreparedStatement s = connection
                .prepareStatement("select file from immagine where ID_disco = ? and categoria = 'Copertina'");) {
            s.setInt(1, disco.getId());

            try (ResultSet rs = s.executeQuery()) {
                String res = null;

                if (rs.next()) {
                    res = rs.getString("file");
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public String findStatoByDiscoInCollezione(Collezione collezione, Disco disco) throws ApplicationException {
        try (PreparedStatement s = connection
                .prepareStatement("select ID_disco, stato from include where ID_collezione = ?");) {
            s.setInt(1, collezione.getId());

            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    if (rs.getInt("ID_disco") == disco.getId()) {
                        return rs.getString("stato");
                    }
                }
            }

            return null;
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public int findNumeroDoppioniByDiscoInCollezione(Collezione collezione, Disco disco) throws ApplicationException {
        try (PreparedStatement s = connection
                .prepareStatement("select ID_disco, numero_doppioni from include where ID_collezione = ?");) {
            s.setInt(1, collezione.getId());

            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    if (rs.getInt("ID_disco") == disco.getId()) {
                        return rs.getInt("numero_doppioni");
                    }
                }
            }

            return 0;
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public List<Disco> findAllDischi() throws ApplicationException {
        try (PreparedStatement s = connection
        .prepareStatement("select d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte as nome_arte, g.nome as genere_disco\n"
        + "from disco as d inner join genere as g on (d.ID_genere = g.ID) inner join musicista as m on (d.ID_musicista = m.ID) inner join infoMusicista as im on (m.ID_infoMusicista = im.ID)");) {

            try (ResultSet rs = s.executeQuery()) {
                List<Disco> res = new ArrayList<>();

                while (rs.next()) {
                    Disco disco = new Disco();
                    disco.setId(rs.getInt("id"));
                    disco.setTitolo(rs.getString("titolo"));
                    disco.setFormato(Formato.valueOf(rs.getString("formato")));
                    disco.setAnno(rs.getInt("anno"));
                    disco.setBarcode(rs.getString("barcode"));

                    Genere genere = new Genere();
                    genere.setNome(rs.getString("genere_disco"));
                    disco.setGenere(genere);

                    Musicista musicista = new Musicista();
                    InfoMusicista infoMusicista = new InfoMusicista();
                    infoMusicista.setNomeArte(rs.getString("nome_arte"));
                    musicista.setInfo(infoMusicista);
                    disco.setMusicista(musicista);

                    res.add(disco);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public List<Collezione> findCollezioniCondiviseWithCollezionista(Collezionista collezionista) throws ApplicationException {
        try (PreparedStatement s = connection
                .prepareStatement("select *\n"
                + "from condivisa inner join collezione on (condivisa.ID_collezione = collezione.ID)\n"
                + "where condivisa.ID_collezionista = ?");) {
            s.setInt(1, collezionista.getId());

            try (ResultSet rs = s.executeQuery()) {
                List<Collezione> res = new ArrayList<>();

                while (rs.next()) {
                    Collezione collezione = new Collezione();
                    collezione.setId(rs.getInt("id"));
                    collezione.setNome(rs.getString("nome"));
                    collezione.setVisibilita(Visibilita.valueOf(rs.getString("visibilita")));

                    res.add(collezione);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public Musicista findMusicistaByDisco(Disco disco) throws ApplicationException {
        try (PreparedStatement s = connection
                .prepareStatement("select *\n"
                + "from disco as d inner join musicista as m on (d.ID_musicista = m.ID) inner join infoMusicista as im on (m.ID_infoMusicista = im.ID)\n"
                + "where d.ID = ?");) {
            s.setInt(1, disco.getId());

            try (ResultSet rs = s.executeQuery()) {
                if (rs.next()) {
                    Musicista musicista = new Musicista();
                    musicista.setpIVA(rs.getLong("pIVA"));
                    musicista.setNome(rs.getString("nome"));
                    musicista.setCognome(rs.getString("cognome"));
                    musicista.setDataNascita(rs.getDate("data_nascita").toLocalDate());
                    musicista.setLuogoNascita(rs.getString("luogo_nascita"));

                    InfoMusicista info = new InfoMusicista();
                    info.setNomeArte(rs.getString("nomeArte"));
                    musicista.setInfo(info);

                    String[] t = rs.getString("tipo").split(",");
                    Set<String> tipo = new HashSet<>();
                    for (String type : t) {
                        tipo.add(type);
                    }
                    musicista.setTipo(tipo);
                    
                    return musicista;
                }
            }

            return null;
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public void aggiungiMusicista(Musicista musicista) throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("insert into musicista (pIVA, nome, cognome, data_nascita, luogo_nascita, tipo, ID_infoMusicista) values (?,?,?,?,?,?,?)");) {
            s.setLong(1, musicista.getpIVA());
            s.setString(2, musicista.getNome());
            s.setString(3, musicista.getCognome());
            s.setDate(4, Date.valueOf(musicista.getDataNascita()));
            s.setString(5, musicista.getLuogoNascita());
            s.setString(6, musicista.getTipo().toString().substring(1, musicista.getTipo().toString().length() - 1).replace(" ", ""));
            s.setInt(7, aggiungiInfoMusicista(musicista.getInfo()));

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public int aggiungiInfoMusicista(InfoMusicista infoMusicista) throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("insert into infoMusicista (nomeArte, biografia, partiture) values (?,?,?)", Statement.RETURN_GENERATED_KEYS);) {
            s.setString(1, infoMusicista.getNomeArte());
            s.setString(2, infoMusicista.getBiografia());
            s.setInt(3, infoMusicista.getPartiture());

            s.executeUpdate();

            ResultSet rs = s.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

            return 0;
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public List<Musicista> findAllMusicisti() throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("select m.*, im.nomeArte\n"
        + "from musicista as m inner join infoMusicista as im on (m.ID_infoMusicista = im.ID)");) {

            try (ResultSet rs = s.executeQuery()) {
                List<Musicista> res = new ArrayList<>();

                while (rs.next()) {
                    Musicista musicista = new Musicista();
                    musicista.setId(rs.getInt("id"));
                    musicista.setpIVA(rs.getLong("pIVA"));
                    musicista.setNome(rs.getString("nome"));
                    musicista.setCognome(rs.getString("cognome"));
                    musicista.setDataNascita(rs.getDate("data_nascita").toLocalDate());
                    musicista.setLuogoNascita(rs.getString("luogo_nascita"));

                    String[] t = rs.getString("tipo").split(",");
                    Set<String> tipo = new HashSet<>();
                    for (String type : t) {
                        tipo.add(type);
                    }
                    musicista.setTipo(tipo);

                    InfoMusicista infoMusicista = new InfoMusicista();
                    infoMusicista.setId(rs.getInt("ID_infoMusicista"));
                    infoMusicista.setNomeArte(rs.getString("nomeArte"));
                    musicista.setInfo(infoMusicista);

                    res.add(musicista);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public Musicista findMusicistaByID(Musicista musicista) throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("select m.*, im.nomeArte\n"
        + "from musicista as m inner join infoMusicista as im on (m.ID_infoMusicista = im.ID)\n"
        + "where m.ID = ?");) {
            s.setInt(1, musicista.getId());

            try (ResultSet rs = s.executeQuery()) {
                if (rs.next()) {
                    Musicista m = new Musicista();
                    m.setId(rs.getInt("id"));
                    m.setpIVA(rs.getLong("pIVA"));
                    m.setNome(rs.getString("nome"));
                    m.setCognome(rs.getString("cognome"));
                    m.setDataNascita(rs.getDate("data_nascita").toLocalDate());
                    m.setLuogoNascita(rs.getString("luogo_nascita"));

                    String[] t = rs.getString("tipo").split(",");
                    Set<String> tipo = new HashSet<>();
                    for (String type : t) {
                        tipo.add(type);
                    }
                    m.setTipo(tipo);

                    InfoMusicista infoMusicista = new InfoMusicista();
                    infoMusicista.setId(rs.getInt("ID_infoMusicista"));
                    infoMusicista.setNomeArte(rs.getString("nomeArte"));
                    m.setInfo(infoMusicista);

                    return m;
                }
            }

            return null;
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public List<Disco> findDischiByMusicista(Musicista musicista) throws ApplicationException {
        try (PreparedStatement s = connection
        .prepareStatement("select d.ID, d.titolo, d.formato, d.anno, d.barcode, im.nomeArte as nome_arte, g.nome as genere_disco\n"
        + "from disco as d inner join genere as g on (d.ID_genere = g.ID) inner join musicista as m on (d.ID_musicista = m.ID) inner join infoMusicista as im on (m.ID_infoMusicista = im.ID)\n"
        + "where m.ID = ?");) {
            s.setInt(1, musicista.getId());

            try (ResultSet rs = s.executeQuery()) {
                List<Disco> res = new ArrayList<>();

                while (rs.next()) {
                    Disco disco = new Disco();
                    disco.setId(rs.getInt("id"));
                    disco.setTitolo(rs.getString("titolo"));
                    disco.setFormato(Formato.valueOf(rs.getString("formato")));
                    disco.setAnno(rs.getInt("anno"));
                    disco.setBarcode(rs.getString("barcode"));

                    Genere genere = new Genere();
                    genere.setNome(rs.getString("genere_disco"));
                    disco.setGenere(genere);

                    disco.setMusicista(musicista);

                    res.add(disco);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public List<Genere> findAllGeneri() throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("select * from genere");) {
            try (ResultSet rs = s.executeQuery()) {
                List<Genere> res = new ArrayList<>();

                while (rs.next()) {
                    Genere genere = new Genere();
                    genere.setId(rs.getInt("id"));
                    genere.setNome(rs.getString("nome"));

                    res.add(genere);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public List<EtichettaDiscografica> findAllEtichette() throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("select * from etichettaDiscografica");) {
            try (ResultSet rs = s.executeQuery()) {
                List<EtichettaDiscografica> res = new ArrayList<>();

                while (rs.next()) {
                    EtichettaDiscografica etichettaDiscografica = new EtichettaDiscografica();
                    etichettaDiscografica.setId(rs.getInt("id"));
                    etichettaDiscografica.setpIVA(rs.getLong("pIVA"));
                    etichettaDiscografica.setNome(rs.getString("nome"));
                    etichettaDiscografica.setFondatore(rs.getString("fondatore"));
                    etichettaDiscografica.setAnnoFondazione(rs.getInt("anno_fondazione"));
                    etichettaDiscografica.setAnnoChiusura(rs.getInt("anno_chiusura"));

                    res.add(etichettaDiscografica);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public List<Collezionista> findAllCollezionisti() throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("select * from collezionista");) {
            try (ResultSet rs = s.executeQuery()) {
                List<Collezionista> res = new ArrayList<>();

                while (rs.next()) {
                    Collezionista collezionista = new Collezionista();
                    collezionista.setId(rs.getInt("id"));
                    collezionista.setNickname(rs.getString("nickname"));
                    collezionista.setEmail(rs.getString("email"));

                    res.add(collezionista);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public void aggiungiEtichetta(EtichettaDiscografica etichettaDiscografica) throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("insert into etichettaDiscografica (pIVA, nome, fondatore, anno_fondazione, anno_chiusura) values (?,?,?,?,?)");) {
            s.setLong(1, etichettaDiscografica.getpIVA());
            s.setString(2, etichettaDiscografica.getNome());
            s.setString(3, etichettaDiscografica.getFondatore());
            s.setInt(4, etichettaDiscografica.getAnnoFondazione());
            s.setInt(5, etichettaDiscografica.getAnnoChiusura());

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public void aggiungiDiscoEtichettaCopertina(Disco disco, EtichettaDiscografica etichettaDiscografica, String percorso_copertina) throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("insert into distribuito values (?,?)");) {
            s.setInt(1, aggiungiDisco(disco, percorso_copertina));
            s.setInt(2, etichettaDiscografica.getId());

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public int aggiungiDisco(Disco disco, String percorso_copertina) throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("insert into disco (titolo, formato, anno, barcode, ID_musicista, ID_genere) values (?,?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS);) {
            s.setString(1, disco.getTitolo());
            s.setString(2, String.valueOf(disco.getFormato()));
            s.setInt(3, disco.getAnno());
            s.setString(4, (disco.getBarcode().length() == 0) ? null : disco.getBarcode());
            s.setInt(5, disco.getMusicista().getId());
            s.setInt(6, disco.getGenere().getId());

            s.executeUpdate();

            ResultSet rs = s.getGeneratedKeys();
            if (rs.next()) {
                int generatedKey = rs.getInt(1);
                aggiungiCopertinaDisco(generatedKey, percorso_copertina);
                return generatedKey;
            }

            return 0;
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public void aggiungiCopertinaDisco(int ID_disco, String percorso_copertina) throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("insert into immagine (file, categoria, ID_disco) values (?,?,?)");) {
            s.setString(1, percorso_copertina);
            s.setString(2, "Copertina");
            s.setInt(3, ID_disco);

            s.execute();
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }

    public List<Collezionista> findCollezionistiByCollezioneCondivisa(Collezione collezione) throws ApplicationException {
        try (PreparedStatement s = connection.prepareStatement("select c.ID, c.nickname, c.email\n"
        + "from condivisa as cond inner join collezionista as c on (cond.ID_collezionista = c.ID)\n"
        + "where cond.ID_collezione = ?");) {
            s.setInt(1, collezione.getId());

            try (ResultSet rs = s.executeQuery()) {
                List<Collezionista> res = new ArrayList<>();

                while (rs.next()) {
                    Collezionista c = new Collezionista();
                    c.setId(rs.getInt("id"));
                    c.setNickname(rs.getString("nickname"));
                    c.setEmail(rs.getString("email"));

                    res.add(c);
                }

                return res;
            }
        } catch (SQLException e) {
            throw new ApplicationException("Errore di esecuzione della query", e);
        }
    }
}