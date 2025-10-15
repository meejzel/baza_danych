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
public class PracownikDAO {
    private JdbcTemplate jdbcTemplate;
    /* Import java.util.List */
    public PracownikDAO(JdbcTemplate jdbcTemplate){
        super();
        this.jdbcTemplate=jdbcTemplate;
    }
    public List<Pracownik> list(){

        String sql = "SELECT * FROM PRACOWNICY";

        List<Pracownik> listPracownik = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Pracownik.class));
        return listPracownik;

    }


    @Transactional
    public void save(Pracownik pracownik) {
        SimpleJdbcInsert insertActor = new SimpleJdbcInsert(jdbcTemplate);
        insertActor.withTableName("PRACOWNICY").usingColumns("IMIE","NAZWISKO","DATA_URODZENIA","PESEL","UWAGI");
        BeanPropertySqlParameterSource param=new BeanPropertySqlParameterSource(pracownik);
        insertActor.execute(param);
    }

    public Pracownik get(int idPracownika) {
        String sql = "SELECT * FROM PRACOWNICY WHERE NR_PRACOWNIKA = ?";
        Object[] args = {idPracownika};
        Pracownik pracownik = jdbcTemplate.queryForObject(sql, args, BeanPropertyRowMapper.newInstance(Pracownik.class));
        return pracownik;
    }

    @Transactional
    public void update(Pracownik pracownik) {
        String sql = "UPDATE PRACOWNICY SET IMIE=:imie, NAZWISKO=:nazwisko, DATA_URODZENIA=:dataUrodzenia, PESEL=:pesel, UWAGI=:uwagi WHERE NR_PRACOWNIKA=:nrPracownika" ;
        BeanPropertySqlParameterSource param = new BeanPropertySqlParameterSource(pracownik);
        NamedParameterJdbcTemplate template = new NamedParameterJdbcTemplate(jdbcTemplate);
        template.update(sql, param);
    }

    @Transactional
    public void delete(int nrPracownika) {
        String sql = "DELETE FROM PRACOWNICY WHERE NR_PRACOWNIKA = ?";
        jdbcTemplate.update(sql, nrPracownika);


    }
    public boolean check(int nrPracownika){
        String sql = "SELECT CASE WHEN EXISTS (SELECT 1 FROM UMOWY NATURAL JOIN PRACOWNICY WHERE NR_PRACOWNIKA = ?) THEN 1 ELSE 0 END AS wynik FROM dual";
        Object[] args = {nrPracownika};
        int wynik = jdbcTemplate.queryForObject(sql, Integer.class, nrPracownika);
        if(wynik == 1){
            return false;
        }
        return true;
    }
    public Pracownik findByPesel(int pesel) {
        String sql = "SELECT * FROM PRACOWNICY WHERE NR_UMOWY = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{pesel}, new BeanPropertyRowMapper<>(Pracownik.class));
    }
    public List<Integer> listOfPracownik(){
        String sql = "select NR_PRACOWNIKA from PRACOWNICY";

        List<Integer> wynik = jdbcTemplate.queryForList(sql, Integer.class);
        return wynik;
    }
}
