package com.exelynt.ecommerce.repository;

import com.exelynt.ecommerce.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {

    List<Cart> findByUserId(Long userId); // 🔥 MUST HAVE
}
