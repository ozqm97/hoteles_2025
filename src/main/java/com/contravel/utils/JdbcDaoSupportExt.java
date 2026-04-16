package com.contravel.utils;

import java.util.List;
import java.util.concurrent.Semaphore;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.support.JdbcDaoSupport;

import com.contravel.exceptions.DBDataAccessException;

public class JdbcDaoSupportExt extends JdbcDaoSupport {
	
	private static final Object[] NO_PARAMETERS = new Object[0];
	
	private Semaphore m_semaphore;
	
	public JdbcDaoSupportExt(int maxConcurrency) {
		m_semaphore = new Semaphore(maxConcurrency, true);
	}
	
	public List<?> doQuery(String query, RowMapper mapper, boolean repeatWhenUnreachable) throws DBDataAccessException {
		while (true) {
			boolean acquired = false;
			try {
				m_semaphore.acquire();
				acquired = true;
				JdbcTemplate jdbc = getJdbcTemplate();
				jdbc.setQueryTimeout(120);
				return jdbc.query(query, NO_PARAMETERS, mapper);
			}
			catch (DataAccessException exception) {
				throw new DBDataAccessException(exception, query);
			}
			catch (InterruptedException exception) {
				throw new RuntimeException(exception);
			}
			finally {
				if (acquired) {
					m_semaphore.release();
				}
			}
			//BasicFunctions.sleep(1000);
		}
	}
	
	public int doUpdate(String updateCommand, boolean repeatWhenUnreachable) throws DBDataAccessException {
		while (true) {
			boolean acquired = false;
			try {
				m_semaphore.acquire();
				acquired = true;
				int response = getJdbcTemplate().update(updateCommand);
				return response;
			}
			catch (DataAccessException exception) {
				throw new DBDataAccessException(exception, updateCommand);
			}
			catch (InterruptedException exception) {
				throw new RuntimeException(exception);
			}finally {
				if (acquired) {
					m_semaphore.release();
				}
			}
			//BasicFunctions.sleep(1000);
		}
	}
	
	public Object doQuery(String query, ResultSetExtractor extractor, boolean repeatWhenUnreachable) throws DBDataAccessException {
		while (true) {
			boolean acquired = false;
			try {
				m_semaphore.acquire();
				acquired = true;
				return getJdbcTemplate().query(query, extractor);
			}
			catch (DataAccessException exception) {
				throw new DBDataAccessException(exception, query);
			}
			catch (InterruptedException exception) {
				throw new RuntimeException(exception);
			}
			finally {
				if (acquired) {
					m_semaphore.release();
				}
			}
		}
	}
	
	public int doUpdate(PreparedStatementCreator statement, boolean repeatWhenUnreachable) throws DBDataAccessException {
		while (true) {
			boolean acquired = false;
			try {
				m_semaphore.acquire();
				acquired = true;
				return getJdbcTemplate().update(statement);
			}
			catch (DataAccessException exception) {
				throw new DBDataAccessException(exception);
			}
			catch (InterruptedException exception) {
				throw new RuntimeException(exception);
			}
			finally {
				if (acquired) {
					m_semaphore.release();
				}
			}
			//BasicFunctions.sleep(1000);
		}
	}
}