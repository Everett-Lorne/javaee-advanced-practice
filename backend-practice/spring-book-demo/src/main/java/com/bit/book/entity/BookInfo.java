package com.bit.book.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BookInfo {
    private Integer id;
    private String bookName;
    private String bookAuthor;
    private Integer count;
    private BigDecimal price; //long,到分；double和float存在精度问题
    private String publish;
    private Integer status; // 1-可借阅   2-不可借阅  0-删除
    private String statusCN;
}
