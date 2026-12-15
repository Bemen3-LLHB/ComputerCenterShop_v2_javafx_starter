package dao.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public final class HibernateUtil {
	private HibernateUtil() {
	}

	public static synchronized SessionFactory getSessionFactory() {
		// TODO RA3-ISSUE-06: construir SessionFactory des de hibernate.cfg.xml.
		throw new UnsupportedOperationException("RA3-ISSUE-06 pendent: implementar SessionFactory Hibernate.");
	}

	public static Session openSession() {
		// TODO RA3-ISSUE-06: obrir sessions centralitzades, no des del controlador JavaFX.
		return getSessionFactory().openSession();
	}

	public static synchronized void shutdown() {
		// TODO RA3-ISSUE-06: tancar SessionFactory si ha estat inicialitzada.
	}
}
