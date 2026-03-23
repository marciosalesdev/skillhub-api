package com.marciodev.skillhub_api.repository;

import com.marciodev.skillhub_api.entity.ServicoOferecido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoOferecidoRepository extends JpaRepository<ServicoOferecido, Long> {
}
