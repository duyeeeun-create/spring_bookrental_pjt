package com.office.library.book.user;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import lombok.RequiredArgsConstructor;

//@Repository("user.BookDao") //클래스를 만들자!
@Repository
@RequiredArgsConstructor
public class BookDao {
	
	final private JdbcTemplate jdbcTemplate;

}
