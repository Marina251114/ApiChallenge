package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.Acreditaciones;


@Repository
public interface AcreditacionRepositorio extends JpaRepository<Acreditaciones, Long> {

}
