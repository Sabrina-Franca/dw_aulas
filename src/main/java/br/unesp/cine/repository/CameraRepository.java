package br.unesp.cine.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.unesp.cine.model.Camera;

@Repository
public interface CameraRepository extends CrudRepository<Camera, Long>{

}
