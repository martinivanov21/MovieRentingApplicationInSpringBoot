package be.kdg.programming3.projectspring.repository.JDBC;

import be.kdg.programming3.projectspring.domain.RentalStore;
import be.kdg.programming3.projectspring.exceptions.DataBaseException;
import be.kdg.programming3.projectspring.repository.RentalStoreRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@Profile("JDBCTemplate")
public class RentalStoreJDBCTemplateRepository  implements RentalStoreRepository {

    private Logger logger = LoggerFactory.getLogger(RentalStoreJDBCTemplateRepository.class);
    private JdbcTemplate jdbcTemplate;
    private SimpleJdbcInsert insertRentalStore;

    public RentalStoreJDBCTemplateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.insertRentalStore = new SimpleJdbcInsert(jdbcTemplate).withTableName("RENTAL_STORE").usingGeneratedKeyColumns("STORE_ID");
    }

    //mapping the resultset to a domain object
    private RentalStore mapRowToStore(ResultSet rs, int rowNum) throws SQLException {
        RentalStore rentalStore = new RentalStore();
        rentalStore.setStoreId(rs.getInt("STORE_ID"));
        rentalStore.setStoreName(rs.getString("NAME_OF_STORE"));
        rentalStore.setLocation(rs.getString("LOCATION"));
        rentalStore.setEmail(rs.getString("EMAIL"));
        return rentalStore;
    }


    @Override
    public RentalStore createStore(RentalStore rentalStore) {
        Map<String, Object> params = new HashMap<>();
        params.put("NAME_OF_STORE", rentalStore.getStoreName());
        params.put("LOCATION", rentalStore.getLocation());
        params.put("EMAIL", rentalStore.getEmail());
        rentalStore.setStoreId(insertRentalStore.executeAndReturnKey(params).intValue());
        return rentalStore;
    }

    @Override
    public RentalStore getRentalStore(int storeId) {
        return jdbcTemplate.queryForObject("Select * from RENTAL_STORE where STORE_ID = ?",this::mapRowToStore,storeId);
    }

    @Override
    public List<RentalStore> getAllRentalStores() {
        try {
            return jdbcTemplate.query("select * from RENTAL_STORE",this::mapRowToStore);
        } catch (DataAccessException e){
            logger.error(e.getMessage());
        }
        return null;
    }

    @Override
    public void updateRentalStore(RentalStore store) {
        try{
            jdbcTemplate.update("UPDATE RENTAL_STORE set NAME_OF_STORE=?, LOCATION=?,EMAIL=? where STORE_ID=?",store.getStoreName(),store.getLocation(),store.getEmail(),store.getStoreId());
        }catch (DataAccessException e){
            logger.error(e.getMessage());
            throw new DataBaseException("Problem updating the rental store...", e);
        }

    }

    @Override
    public void deleteRentalStore(RentalStore store) {
        RentalStore r = getRentalStore(store.getStoreId());
        try{
            jdbcTemplate.update("DELETE FROM CUSTOMER where CUSTOMER.CUSTOMER_OF_STORE=?",r);
            jdbcTemplate.update("DELETE FROM RENTAL_STORE where STORE_ID=?",r);
        }catch (DataAccessException e){
            logger.error(e.getMessage());
            throw new DataBaseException("Problem deleting the rental store...", e);
        }

    }
}
