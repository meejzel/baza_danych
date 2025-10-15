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
public class KlientDAO {
    private JdbcTemplate jdbcTemplate;
    /* Import java.util.List */
    public KlientDAO(JdbcTemplate jdbcTemplate){
        super();
        this.jdbcTemplate=jdbcTemplate;
    }
    public List<Klient> list(){

        String sql = "SELECT * FROM KLIENCI";

        List<Klient> listKlient = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Klient.class));
        return listKlient;

    }


    @Transactional
    public void save(Klient klient) {
        SimpleJdbcInsert insertActor = new SimpleJdbcInsert(jdbcTemplate);
        insertActor.withTableName("KLIENCI").usingColumns("EMAIL","TELEFON","TYP_KLIENTA","HASLO");
        BeanPropertySqlParameterSource param=new BeanPropertySqlParameterSource(klient);
        insertActor.execute(param);
    }

    public Klient get(int idKlienta) {
        String sql = "SELECT * FROM KLIENCI WHERE NR_KLIENTA = ?";
        Object[] args = {idKlienta};
        Klient klient = jdbcTemplate.queryForObject(sql, args, BeanPropertyRowMapper.newInstance(Klient.class));
        return klient;
    }

    @Transactional
    public void update(Klient klient) {
        String sql = "UPDATE KLIENCI SET EMAIL=:email, TELEFON=:telefon, TYP_KLIENTA=:typKlienta, HASLO=:haslo WHERE NR_KLIENTA=:nrKlienta" ;
        BeanPropertySqlParameterSource param = new BeanPropertySqlParameterSource(klient);
        NamedParameterJdbcTemplate template = new NamedParameterJdbcTemplate(jdbcTemplate);
        template.update(sql, param);
    }

    @Transactional
    public void delete(int nrKlienta) {
        String sql = "DELETE FROM KLIENCI WHERE NR_KLIENTA = ?";
        jdbcTemplate.update(sql, nrKlienta);


    }
    public boolean check(int nrKlienta){
        String sql = "SELECT CASE WHEN EXISTS (SELECT 1 FROM UMOWY NATURAL JOIN KLIENCI WHERE NR_KLIENTA = ?) THEN 1 ELSE 0 END AS wynik FROM dual";
        Object[] args = {nrKlienta};
        int wynik = jdbcTemplate.queryForObject(sql, Integer.class, nrKlienta);
        if(wynik == 1){
            return false;
        }
        return true;
    }
    public Klient findByEmail(String email) {
        String sql = "SELECT * FROM KLIENCI WHERE EMAIL = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{email}, new BeanPropertyRowMapper<>(Klient.class));
    }
    public List<Integer> listOfKlient(){
        String sql = "select NR_KLIENTA from klienci";

        List<Integer> wynik = jdbcTemplate.queryForList(sql, Integer.class);
        return wynik;
    }
}
