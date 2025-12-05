package com.kenscorp.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kenscorp.model.Data;
import com.kenscorp.model.Middleware;

@Repository
public interface MiddlewareService extends JpaRepository<Middleware, Long> {

	Middleware findByMiddlewareSerialNumber(String middlewareSerialNumber);
}