package dao.hibernate;

import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.ArrayList;

import dao.ProductDao;
import model.Product;

public class ProductDaoImplHibernate implements ProductDao {
	private boolean connected;

	@Override
	public void connect() throws SQLException {
		// TODO RA3-ISSUE-06: substituir aquesta marca per la inicialitzacio real de HibernateUtil.
		connected = true;
	}

	@Override
	public void disconnect() throws SQLException {
		connected = false;
		HibernateUtil.shutdown();
	}

	@Override
	public void initSchema() throws SQLException {
		requireConnection();
		// TODO RA3-ISSUE-06/07: inicialitzar Hibernate i preparar dades amb la insercio de la issue 07.
		throw pending("RA3-ISSUE-06/07 pendents: inicialitzar Hibernate i preparar dades inicials.");
	}

	@Override
	public ArrayList<Product> getInventory() throws SQLException {
		requireConnection();
		// TODO RA3-ISSUE-11: implementar consulta SQL nativa gestionada per Hibernate.
		throw pending("RA3-ISSUE-11 pendent: implementar consulta nativa d'inventari.");
	}

	@Override
	public Product findProductByName(String name) throws SQLException {
		requireConnection();
		// TODO RA3-ISSUE-10: implementar consulta HQL parametritzada.
		throw pending("RA3-ISSUE-10 pendent: implementar consulta HQL per nom.");
	}

	@Override
	public int insertProduct(Product product) throws SQLException {
		requireConnection();
		// TODO RA3-ISSUE-07: obrir sessio, iniciar transaccio, persistir i confirmar.
		throw pending("RA3-ISSUE-07 pendent: implementar insercio ORM amb transaccio.");
	}

	@Override
	public int updateStock(String name, int newStock) throws SQLException {
		requireConnection();
		// TODO RA3-ISSUE-08: actualitzar Product i registrar ProductHistory dins la mateixa transaccio.
		throw pending("RA3-ISSUE-08 pendent: implementar actualitzacio d'estoc amb historial.");
	}

	@Override
	public int deleteProduct(String name) throws SQLException {
		requireConnection();
		// TODO RA3-ISSUE-09: impedir l'eliminacio si existeixen historial o vendes associades.
		throw pending("RA3-ISSUE-09 pendent: implementar eliminacio controlada.");
	}

	@Override
	public void registerStockChange(String name, int unitsToAdd) throws SQLException {
		requireConnection();
		// TODO RA3-ISSUE-08: registrar canvi incremental d'estoc i historial.
		throw pending("RA3-ISSUE-08 pendent: registrar canvi d'estoc amb historial.");
	}

	@Override
	public boolean evaluateStockAlertWithProcedure(int stock) throws SQLException {
		requireConnection();
		// TODO RA3-ISSUE-08: implementar alerta d'estoc inferior a 5.
		throw pending("RA3-ISSUE-08 pendent: implementar alerta d'estoc.");
	}

	private void requireConnection() throws SQLException {
		if (!connected) {
			throw new SQLException("Cal cridar connect() abans d'usar el DAO Hibernate.");
		}
	}

	private SQLFeatureNotSupportedException pending(String message) {
		return new SQLFeatureNotSupportedException(message);
	}
}
