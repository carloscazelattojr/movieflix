package br.com.carlosjunior.moveflix.repository;

import br.com.carlosjunior.moveflix.entity.Streaming;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StreamingRepository extends JpaRepository<Streaming, Long> {

}
