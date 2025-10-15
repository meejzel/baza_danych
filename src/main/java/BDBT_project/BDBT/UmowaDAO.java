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
public class UmowaDAO {
    private JdbcTemplate jdbcTemplate;
    /* Import java.util.List */
    public UmowaDAO(JdbcTemplate jdbcTemplate){
        super();
        this.jdbcTemplate=jdbcTemplate;
    }
    public List<Umowa> list(){

        String sql = "SELECT * FROM UMOWY";

        List<Umowa> listUmowa = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Umowa.class));
        return listUmowa;

    }
    public List<Umowa> list2(int nrklienta){

        String sql = "SELECT * FROM UMOWY WHERE NR_KLIENTA = ?";
        Object[] args = {nrklienta};
        List<Umowa> listUmowa = jdbcTemplate.query(sql, args, BeanPropertyRowMapper.newInstance(Umowa.class));
        //List<Umowa> listUmowa = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Umowa.class));
        return listUmowa;

    }


    @Transactional
    public void save(Umowa umowa) {
        SimpleJdbcInsert insertActor = new SimpleJdbcInsert(jdbcTemplate);
        insertActor.withTableName("UMOWY").usingColumns("DATA_ZAWARCIA","DATA_WYGASNIECIA","KWOTA","RODZAJ_UMOWY","NR_KLIENTA","NR_PRACOWNIKA");
        BeanPropertySqlParameterSource param=new BeanPropertySqlParameterSource(umowa);
        insertActor.execute(param);
    }

    public Umowa get(int idUmowy) {
        String sql = "SELECT * FROM UMOWY WHERE NR_UMOWY = ?";
        Object[] args = {idUmowy};
        Umowa umowa = jdbcTemplate.queryForObject(sql, args, BeanPropertyRowMapper.newInstance(Umowa.class));
        System.out.println(umowa.getDataWygasniecia());
        System.out.println(umowa.getDataZawarcia());
        return umowa;
    }

    @Transactional
    public void update(Umowa umowa) {
        String sql = "UPDATE UMOWY SET DATA_ZAWARCIA=:dataZawarcia, DATA_WYGASNIECIA=:dataWygasniecia,KWOTA=:kwota, RODZAJ_UMOWY=:rodzajUmowy, NR_KLIENTA=:nrKlienta, NR_PRACOWNIKA=:nrPracownika WHERE NR_UMOWY=:nrUmowy" ;
        BeanPropertySqlParameterSource param = new BeanPropertySqlParameterSource(umowa);
        NamedParameterJdbcTemplate template = new NamedParameterJdbcTemplate(jdbcTemplate);
        template.update(sql, param);
    }

    @Transactional
    public void delete(int nrUmowy) {
        String sql = "DELETE FROM UMOWY WHERE NR_UMOWY = ?";
        jdbcTemplate.update(sql, nrUmowy);
    }

    public boolean check(int nrUmowy){
        String sql = "SELECT CASE WHEN EXISTS (SELECT 1 FROM LICZNIKI NATURAL JOIN UMOWY WHERE NR_UMOWY = ?) THEN 1 ELSE 0 END AS wynik FROM dual";
        Object[] args = {nrUmowy};
        int wynik = jdbcTemplate.queryForObject(sql, Integer.class, nrUmowy);
        if(wynik == 1){
            return false;
        }
        return true;
    }
    public Umowa findByNrKlienta(int nrKlienta) {
        String sql = "SELECT * FROM UMOWY WHERE NR_UMOWY = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{nrKlienta}, new BeanPropertyRowMapper<>(Umowa.class));
    }
    public List<Integer> listOfUmowa(){
        String sql = "select NR_UMOWY from UMOWY";

        List<Integer> wynik = jdbcTemplate.queryForList(sql, Integer.class);
        return wynik;
    }
}
