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
public class AdresDAO {
    private JdbcTemplate jdbcTemplate;
    /* Import java.util.List */
    public AdresDAO(JdbcTemplate jdbcTemplate){
        super();
        this.jdbcTemplate=jdbcTemplate;
    }
    public List<Adres> list(){

        String sql = "SELECT * FROM ADRESY";

        List<Adres> listAdres = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Adres.class));
        return listAdres;

    }


    @Transactional
    public void save(Adres adres) {
        SimpleJdbcInsert insertActor = new SimpleJdbcInsert(jdbcTemplate);
        insertActor.withTableName("ADRESY").usingColumns("NR_ADRESU","MIASTO","ULICA","NR_BUDYNKU","NR_LOKALU","NR_POCZTY"); 
        BeanPropertySqlParameterSource param=new BeanPropertySqlParameterSource(adres);
        insertActor.execute(param);
    }

    public Adres get(int idAdresu) {
        String sql = "SELECT * FROM ADRESY WHERE NR_ADRESU = ?";
        Object[] args = {idAdresu};
        Adres adres = jdbcTemplate.queryForObject(sql, args, BeanPropertyRowMapper.newInstance(Adres.class));
        return adres;
    }

    public Adres get1(int idAdresu){
        Object[] args = {idAdresu};
        String sql = "SELECT * FROM ADRESY WHERE NR_ADRESU =" + args[0];
        Adres adres = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Adres.class));
        return adres;
    }

    @Transactional
    public void update(Adres adres) {
        String sql = "UPDATE ADRESY SET MIASTO=:miasto, ULICA=:ulica, NR_BUDYNKU=:nrBudynku, NR_LOKALU=:nrLokalu, NR_POCZTY=:nrPoczty WHERE NR_ADRESU=:nrAdresu" ;
        BeanPropertySqlParameterSource param = new BeanPropertySqlParameterSource(adres);
        NamedParameterJdbcTemplate template = new NamedParameterJdbcTemplate(jdbcTemplate);
        template.update(sql, param);
    }

    @Transactional
    public void delete(int nrAdresu) {
        String sql = "DELETE FROM ADRESY WHERE NR_ADRESU = ?";
        jdbcTemplate.update(sql, nrAdresu);


    }
}
