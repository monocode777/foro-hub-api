package com.forohub.foro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.forohub.foro.domain.Topico;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
}
