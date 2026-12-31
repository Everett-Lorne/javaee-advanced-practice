package com.bit.book.service;

import com.bit.book.dao.BookDao;
import com.bit.book.entity.BookInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookDao bookDao;
    public List<BookInfo> getList() {
        //TODO Mock
//        BookDao bookDao = new BookDao();
//        List<BookInfo> bookInfos = new BookDao().mockData();
        List<BookInfo> bookInfos = bookDao.mockData();
        for (BookInfo bookInfo : bookInfos){
            //此处只考虑1和2两种情况
            if(bookInfo.getStatus() == 1) {
                bookInfo.setStatusCN("可借阅");
            }else {
                bookInfo.setStatusCN("不可借阅");
            }
        }
        return bookInfos;
    }
}
