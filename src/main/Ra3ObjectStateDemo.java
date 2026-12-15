package main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import dao.hibernate.HibernateUtil;
import model.Amount;
import model.Product;

public class Ra3ObjectStateDemo {
	public static void main(String[] args) {
		Product transientProduct = new Product("Adaptador USB-C", new Amount(12.50), true, 6);
		System.out.println("Objecte transitori: encara no pertany a cap sessio. Id inicial: " + transientProduct.getId());

		try (Session session = HibernateUtil.openSession()) {
			Transaction tx = null;
			try {
				tx = session.beginTransaction();
				session.save(transientProduct);
				System.out.println("Objecte persistent: la sessio el gestiona? " + session.contains(transientProduct));
				tx.commit();
			} catch (RuntimeException e) {
				try {
					if (tx != null && tx.isActive()) {
						tx.rollback();
					}
				} catch (RuntimeException rollbackError) {
					e.addSuppressed(rollbackError);
				}
				throw e;
			}
		} catch (RuntimeException e) {
			System.out.println("Error en la demo d'estats: " + e.getMessage());
			throw e;
		} finally {
			HibernateUtil.shutdown();
		}

		System.out.println("Objecte desconnectat: conserva l'id, pero ja no hi ha sessio oberta. Id final: " + transientProduct.getId());
	}
}
