package com.kan.kanCake.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import com.kan.kanCake.dao.SQLSelectorWebService;

@Repository
public class MyDao {
//	@Autowired
//	@Qualifier("jdbcTemplate")
//	private JdbcTemplate jdbcTemplate;
	
	@Autowired
    @Qualifier("kanJdbcTemplate")
    private JdbcTemplate kanJdbcTemplate;
	
	@Autowired
    @Qualifier("kanNamedJdbcTemplate")
	private NamedParameterJdbcTemplate kanNamedJdbcTemplate;
	
	public long queryForSave(String query,Object[] param) {
		return kanJdbcTemplate.update(SQLSelectorWebService.getQuery(query),param);
    }
	
	public List findAll(String query, Class returnClassType) {
	    return kanJdbcTemplate.query(SQLSelectorWebService.getQuery(query),new BeanPropertyRowMapper(returnClassType));
	 }
	
	public Object findById(String query,Object[] param, Class returnClassType) {
	    return kanJdbcTemplate.queryForObject(SQLSelectorWebService.getQuery(query),param,new BeanPropertyRowMapper(returnClassType));
	 }
	public Object findByIdValue(String query, Object[] param, Class<?> returnClassType) {
	    return kanJdbcTemplate.queryForObject(SQLSelectorWebService.getQuery(query),param,returnClassType);
	}
	    public List findListById(String query,Object[] param, Class returnClassType) {
        return kanJdbcTemplate.query(SQLSelectorWebService.getQuery(query),param,new BeanPropertyRowMapper(returnClassType));
     }
	
	public void delete(String query,Object[] param) {
	    kanJdbcTemplate.update(SQLSelectorWebService.getQuery(query),param);
	 }
	public long queryForUpdate(String query,Object[] param) {
//		return param;
		return kanJdbcTemplate.update(SQLSelectorWebService.getQuery(query),param[0],param[1]);
    }
	
	public <T extends Object> T queryNameForObject(String queryName, Object[] param, Class<T> requiredType) {
        return kanJdbcTemplate.queryForObject(SQLSelectorWebService.getQuery(queryName),param, requiredType);
    }
	
   public  <T extends Object> List<T> queryNameForObjects(String queryName, Object[] paramValues, Class<T> requiredType) {
        return kanJdbcTemplate.query(SQLSelectorWebService.getQuery(queryName), paramValues, BeanPropertyRowMapper.newInstance(requiredType));
    }
	    
	public List<Map<String, Object>> queryNameForList(String query, Object[] paramValues) {
        return kanJdbcTemplate.queryForList(SQLSelectorWebService.getQuery(query), paramValues);
    }
	
	public void queryNameForUpdate(String query, MapSqlParameterSource transactionParams) {
	    kanJdbcTemplate.update(SQLSelectorWebService.getQuery(query), transactionParams);
    }
	public void queryNameForUpdate(String query, Object[] paramValues) {
	    kanJdbcTemplate.update(SQLSelectorWebService.getQuery(query), paramValues);
    }
			
	public long queryNameForUpdateReturnLong(String query, SqlParameterSource parameters) {
	    KeyHolder holder = new GeneratedKeyHolder();
	    kanNamedJdbcTemplate.update(SQLSelectorWebService.getQuery(query), parameters, holder);
	    return holder.getKey().longValue();   
	}
	
   public <T extends Object> T queryNameForMappedClass(String queryName, Object[] param, Class<T> requiredType) {
        return kanJdbcTemplate.queryForObject(SQLSelectorWebService.getQuery(queryName), param,
                BeanPropertyRowMapper.newInstance(requiredType));
    }

   public Integer findValue(String query, Class<?> returnClassType ) {
	   return (Integer) kanJdbcTemplate.queryForObject(SQLSelectorWebService.getQuery(query),returnClassType);
   }
   

	
	
	

}

