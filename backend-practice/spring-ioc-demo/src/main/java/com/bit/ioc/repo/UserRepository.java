package com.bit.ioc.repo;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    public void doRepository() {
        System.out.println("do Repository...");
    }
}
