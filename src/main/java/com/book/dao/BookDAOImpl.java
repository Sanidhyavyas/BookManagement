package com.book.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.book.entity.Book;
import com.book.util.HibernateUtil;

public class BookDAOImpl implements BookDAO {

	@Override
	public void addBook(Book book) {

		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		session.save(book);

		tx.commit();
		session.close();
	}

	@Override
	public List<Book> getAllBooks() {

		Session session = HibernateUtil.getSessionFactory().openSession();

		List<Book> books = session.createQuery("from Book", Book.class).list();

		session.close();

		return books;
	}

	@Override
	public Book getBookById(int id) {

		Session session = HibernateUtil.getSessionFactory().openSession();

		Book book = session.get(Book.class, id);

		session.close();

		return book;
	}

	@Override
	public void updateBook(Book book) {

		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		session.update(book);

		tx.commit();
		session.close();
	}

	@Override
	public void deleteBook(int id) {

		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		Book book = session.get(Book.class, id);

		if (book != null) {
			session.delete(book);
		}

		tx.commit();
		session.close();
	}
}