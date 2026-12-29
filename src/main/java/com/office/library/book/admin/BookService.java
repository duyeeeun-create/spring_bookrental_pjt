package com.office.library.book.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.office.library.book.BookDto;

//@Service("admin.BookService")
@Service()
public class BookService {
	
	final private String  CLASS_NAME = "[BookService]";
	
	final static public int BOOK_ISBN_ALREADY_EXIST = 0; // 이미있는
	final static public int BOOK_REGISTER_SUCCESS = 1; //새 도서 등록 성공
	final static public int BOOK_REGISTER_FAIL = -1; //새 도서 등록 실패
	
	
	final static public int BOOK_MODIFY_SUCCESS = 1; 
	final static public int BOOK_MODIFY_FAIL = 0;
	
	
	final private BookDao bookDao;
	
	@Autowired
	public BookService(BookDao bookDao) {
		this.bookDao = bookDao;
	}

	public int registerBookConfirm(BookDto bookDto) {
		System.out.println(CLASS_NAME.concat("registerBookConfirm()"));
		
		boolean isISBN = bookDao.inISBN(bookDto.getB_isbn());
		
		if (!isISBN) {
			int result =	bookDao.insertNewBook(bookDto);
		
		if(result > 0) {
			System.out.println(CLASS_NAME.concat("New Book register SUCCESS"));
			
			return BOOK_REGISTER_SUCCESS;
			
		}else {
			System.out.println(CLASS_NAME.concat("New Book register FAIL"));
			
			return BOOK_REGISTER_FAIL;
			
		}
		}else {
			System.out.println(CLASS_NAME.concat("New Book register FAIL"));
			
			return BOOK_ISBN_ALREADY_EXIST;
		}
	}

	public List<BookDto> searchBookConfirm(String b_name) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
				
		return bookDao.selectBooksByBName(b_name);
	}

	public BookDto bookDetail(int b_no) {
		System.out.println(CLASS_NAME.concat("bookDetail()"));
		
		return bookDao.selectBookByBNo(b_no);
	}

	public BookDto modifyBookForm(int b_no) {
		System.out.println(CLASS_NAME.concat("modifyBookForm()"));
		
		return bookDao.selectBookByBNo(b_no);
	}

	public int modifyBookConfirm(BookDto bookDto) {
		System.out.println(CLASS_NAME.concat("modifyBookConfirm()"));
		
		
		return bookDao.updateBook(bookDto);
	}

	public int deleteBookConfirm(int b_no) {
		System.out.println(CLASS_NAME.concat("deleteBookConfirm()"));
		
		return bookDao.deleteBookByBNo(b_no);
	}

	public List<BookDto> getAllBooks() {
		System.out.println(CLASS_NAME.concat("getAllBooks()"));		
		
		return bookDao.selectAllBooks();
	}

}
