package BDBT_project.BDBT;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Repository
public class LicznikDAO {
    private JdbcTemplate jdbcTemplate;
    /* Import java.util.List */
    public LicznikDAO(JdbcTemplate jdbcTemplate){
        super();
        this.jdbcTemplate=jdbcTemplate;
    }
    public List<Licznik> list(){

        String sql = "SELECT * FROM LICZNIKI";

        List<Licznik> listLicznik = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Licznik.class));
        return listLicznik;

    }
    public List<Licznik> list2(int nrklienta){

        String sql = "SELECT * FROM LICZNIKI NATURAL JOIN UMOWY Where umowy.nr_klienta = ?";
        Object[] args = {nrklienta};
        List<Licznik> listLicznik = jdbcTemplate.query(sql, args, BeanPropertyRowMapper.newInstance(Licznik.class));
        //List<Umowa> listUmowa = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Umowa.class));
        return listLicznik;

    }

    @Transactional
    public void save(Licznik licznik) {
        SimpleJdbcInsert insertActor = new SimpleJdbcInsert(jdbcTemplate);
        insertActor.withTableName("LICZNIKI").usingColumns("DATA_KONTROLI","DATA_ZALOZENIA","TERMIN_SERWISU","STAN","NR_UMOWY");
        BeanPropertySqlParameterSource param=new BeanPropertySqlParameterSource(licznik);
        insertActor.execute(param);
    }

    public Licznik get(int idLicznika) {
        String sql = "SELECT * FROM LICZNIKI WHERE NR_LICZNIKA = ?";
        Object[] args = {idLicznika};
        Licznik licznik = jdbcTemplate.queryForObject(sql, args, BeanPropertyRowMapper.newInstance(Licznik.class));
        return licznik;
    }

    @Transactional
    public void update(Licznik licznik) {
        String sql = "UPDATE LICZNIKI SET DATA_KONTROLI=:dataKontroli, DATA_ZALOZENIA=:dataZalozenia, TERMIN_SERWISU=:terminSerwisu, STAN=:stan, NR_UMOWY=:nrUmowy WHERE NR_LICZNIKA=:nrLicznika" ;
        BeanPropertySqlParameterSource param = new BeanPropertySqlParameterSource(licznik);
        NamedParameterJdbcTemplate template = new NamedParameterJdbcTemplate(jdbcTemplate);
        template.update(sql, param);
    }

    @Transactional
    public void delete(int nrLicznika) {
        String sql = "DELETE FROM LICZNIKI WHERE NR_LICZNIKA = ?";
        jdbcTemplate.update(sql, nrLicznika);


    }
    public Licznik findByNrUmowy(int nrUmowy) {
        String sql = "SELECT * FROM LICZNIKI WHERE NR_UMOWY = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{nrUmowy}, new BeanPropertyRowMapper<>(Licznik.class));
    }
}
