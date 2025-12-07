package cl.salfa.SalfaTaller.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.salfa.SalfaTaller.entity.TallerEntity;

public interface TallerRepository extends JpaRepository<TallerEntity, Integer> {
} 