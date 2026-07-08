package com.projectweb.repository;

import com.projectweb.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByClientAccount_Idclient(Integer clientId);
    List<Order> findByStatus(String status);
    Optional<Order> findByNamaAndIdpesanan(String nama, Integer idpesanan);
}
